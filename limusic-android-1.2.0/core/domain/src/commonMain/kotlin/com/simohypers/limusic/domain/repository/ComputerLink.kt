package com.simohypers.limusic.domain.repository

/** A saved desktop pairing. Only one profile is active because the current protocol client owns one socket. */
data class ComputerLink(
    val id: String,
    val name: String,
    val active: Boolean,
)
