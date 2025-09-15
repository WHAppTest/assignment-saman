package at.willhaben.applicants_test_project.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DetailModel(val parse: Parse?) : Parcelable

@Parcelize
data class Parse(val title: String, val text: String) : Parcelable