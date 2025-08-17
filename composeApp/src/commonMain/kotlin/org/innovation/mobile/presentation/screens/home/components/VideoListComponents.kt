package org.innovation.mobile.presentation.screens.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.innovation.mobile.domain.entities.Video

@Composable
fun VideoListComponents(
    videos: List<Video>,
    modifier: Modifier = Modifier,
    scrollState: LazyListState = rememberLazyListState(),
    onVideoClick: (Video) -> Unit
) {
    LazyColumn(
        modifier = modifier,
        state = scrollState,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(videos) { video ->
            VideoItem(
                video = video,
                modifier = Modifier.fillMaxWidth(),
                onClick = { onVideoClick(video) }
            )
        }
    }

}