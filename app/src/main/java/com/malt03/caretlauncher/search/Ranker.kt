package com.malt03.caretlauncher.search

import com.android.launcher3.util.LabelComparator

/** Something that can be searched: the app label plus the user's search strings. */
data class SearchCandidate<T>(
    val item: T,
    val key: String,
    val label: String,
    val targets: List<SearchText>,
)

/** Ranks candidates for a query (docs/spec.md 2.3). */
object Ranker {
    enum class Group { EXACT, LEARNED, PREFIX, PARTIAL }

    /**
     * The app name order of the prefix and partial groups: the all apps list's (AppInfoComparator,
     * docs/spec.md 6.4), Launcher3's LabelComparator, which puts the names that start with a letter
     * or digit first and orders them with the current locale's Collator.
     */
    private val labelComparator: Comparator<String> = LabelComparator()

    /**
     * @param query the query
     * @param scoreOf the learning score for (the query, candidate key); 0 when none
     */
    fun <T> rank(
        query: SearchText,
        candidates: List<SearchCandidate<T>>,
        scoreOf: (String) -> Double,
    ): List<SearchCandidate<T>> {
        if (query.isEmpty) return emptyList()
        data class Scored<T>(val candidate: SearchCandidate<T>, val group: Group, val score: Double)

        val scored = candidates.mapNotNull { candidate ->
            val matchGroup = when (candidate.targets.mapNotNull { it.match(query) }.minOrNull()) {
                SearchText.Match.EXACT -> Group.EXACT
                SearchText.Match.PREFIX -> Group.PREFIX
                SearchText.Match.PARTIAL -> Group.PARTIAL
                null -> null
            }
            val score = scoreOf(candidate.key)
            val group = when {
                matchGroup == Group.EXACT -> Group.EXACT
                score > 0.0 -> Group.LEARNED
                else -> matchGroup
            } ?: return@mapNotNull null
            Scored(candidate, group, score)
        }

        return scored.sortedWith(
            compareBy<Scored<T>> { it.group.ordinal }
                .thenByDescending { if (it.group == Group.EXACT || it.group == Group.LEARNED) it.score else 0.0 }
                .thenBy(labelComparator) { it.candidate.label }
        ).map { it.candidate }
    }
}
