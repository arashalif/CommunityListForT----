package arash.aghelifar.tandem.community.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import arash.aghelifar.tandem.community.R
import arash.aghelifar.tandem.community.ui.theme.AccentAqua
import arash.aghelifar.tandem.community.ui.theme.DividerColor
import arash.aghelifar.tandem.community.ui.theme.HeaderBackground
import arash.aghelifar.tandem.community.ui.theme.ScreenBackground
import arash.aghelifar.tandem.community.ui.theme.TextPrimary

@Composable
fun CommunityRoute(
    viewModel: CommunityViewModel
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    CommunityScreen(
        state = state,
        onIntent = viewModel::onIntent,
        modifier = Modifier
            .fillMaxSize()
    )
}

@Composable
fun CommunityScreen(
    state: CommunityState,
    onIntent: (CommunityIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = ScreenBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            CommunityHeader()

            Box(modifier = Modifier.weight(1f)) {
                when {
                    state.isInitialLoading -> {
                        CenteredContent(modifier = Modifier.fillMaxSize()) {
                            CircularProgressIndicator(color = AccentAqua)
                        }
                    }

                    state.errorMessage != null && state.members.isEmpty() -> {
                        CenteredContent(modifier = Modifier.fillMaxSize()) {
                            Text(
                                text = state.errorMessage,
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyLarge,
                                color = TextPrimary
                            )
                            Button(
                                onClick = { onIntent(CommunityIntent.RetryInitialLoad) }
                            ) {
                                Text(text = stringResource(R.string.community_action_retry))
                            }
                        }
                    }

                    state.members.isEmpty() -> {
                        CenteredContent(modifier = Modifier.fillMaxSize()) {
                            Text(
                                text = stringResource(R.string.community_empty_message),
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyLarge,
                                color = TextPrimary
                            )
                        }
                    }

                    else -> {
                        CommunityContent(
                            state = state,
                            onIntent = onIntent,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CommunityContent(
    state: CommunityState,
    onIntent: (CommunityIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val shouldLoadNextPage by remember(
        state.members.size,
        state.isInitialLoading,
        state.isNextPageLoading,
        state.isEndReached,
        state.nextPageErrorMessage
    ) {
        derivedStateOf {
            val lastVisibleIndex = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1
            val lastMemberIndex = state.members.lastIndex

            lastMemberIndex >= 0 &&
                    lastVisibleIndex >= lastMemberIndex - PAGINATION_THRESHOLD &&
                    !state.isInitialLoading &&
                    !state.isNextPageLoading &&
                    !state.isEndReached &&
                    state.nextPageErrorMessage == null
        }
    }

    LaunchedEffect(shouldLoadNextPage) {
        if (shouldLoadNextPage) {
            onIntent(CommunityIntent.LoadNextPage)
        }
    }

    LazyColumn(
        modifier = modifier,
        state = listState,
        contentPadding = PaddingValues(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        itemsIndexed(
            items = state.members,
            key = { _, member -> member.id.value }
        ) { _, member ->
            CommunityMemberCard(
                member = member,
                onClick = { onIntent(CommunityIntent.ToggleLike(member.id)) }
            )
            HorizontalDivider(
                thickness = 1.dp,
                color = DividerColor
            )
        }

        if (state.isNextPageLoading) {
            item(key = "pagination-loading") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = AccentAqua)
                }
            }
        }

        state.nextPageErrorMessage?.let { message ->
            item(key = "pagination-error") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = message,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Button(
                        onClick = { onIntent(CommunityIntent.RetryNextPage) }
                    ) {
                        Text(text = stringResource(R.string.community_action_try_again))
                    }
                }
            }
        }
    }
}

@Composable
private fun CommunityHeader() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = HeaderBackground,
        shadowElevation = 4.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 64.dp)
                .padding(horizontal = 18.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = stringResource(R.string.community_title),
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun CenteredContent(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier.padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

private const val PAGINATION_THRESHOLD = 4

