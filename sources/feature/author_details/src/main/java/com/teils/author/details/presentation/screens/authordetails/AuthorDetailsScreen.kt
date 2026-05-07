package com.teils.author.details.presentation.screens.authordetails

import androidx.compose.runtime.Composable

@Composable
fun AuthorDetailsScreen(authorId: String, navigateBack: () -> Unit) {
    AuthorDetailsScreenView(authorId, navigateBack)
}