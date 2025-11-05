package com.sample.androidpemula

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Philosopher(
    val name: String,
    val era: String,
    val overview: String,
    val description: String,
    val photoUrl: String,
    val birthYear: String,
    val nationality: String,
    val knownFor: String
) : Parcelable
