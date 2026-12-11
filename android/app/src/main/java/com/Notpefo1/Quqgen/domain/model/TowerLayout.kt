package com.Notpefo1.Quqgen.domain.model

data class TowerLayout(
    val floors: List<TowerFloor>,
    val seed: Long,
    val fromFallback: Boolean
)
