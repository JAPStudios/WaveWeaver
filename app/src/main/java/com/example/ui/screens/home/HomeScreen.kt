package com.example.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.R
import com.example.data.WorkItem
import com.example.data.WorkShelf
import com.example.ui.components.AccountDialog
import com.example.ui.components.AuthorAvatar
import com.example.ui.components.WaveWeaverLogo
import com.example.ui.components.WorkCover
import com.example.ui.theme.DestructiveRed
import com.example.ui.theme.DocsBlue
import com.example.ui.theme.DocsOnPrimary
import com.example.ui.theme.HomeBackground
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.google.firebase.auth.FirebaseUser

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    currentUser: FirebaseUser?,
    onOpenWork: (String) -> Unit,
    onStartStory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var showAccountDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(HomeBackground)
    ) {
        HomeTopHeader(
            user = currentUser,
            onAccountClick = { showAccountDialog = true }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(26.dp)
        ) {
            item(key = "hero") {
                HeroBillboard(
                    work = state.featured,
                    onRead = { onOpenWork(state.featured.id) },
                    onPublishStory = onStartStory
                )
            }

            if (!state.publishedError.isNullOrBlank()) {
                item(key = "published_error") {
                    Text(
                        text = state.publishedError ?: "",
                        style = MaterialTheme.typography.bodySmall,
                        color = DestructiveRed,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                }
            }

            items(items = state.shelves, key = { it.id }) { shelf ->
                WorkRowSection(
                    shelf = shelf,
                    onWorkClick = { onOpenWork(it.id) }
                )
            }
        }
    }

    if (showAccountDialog) {
        AccountDialog(
            user = currentUser,
            onDismiss = { showAccountDialog = false }
        )
    }
}

@Composable
private fun HomeTopHeader(
    user: FirebaseUser?,
    onAccountClick: () -> Unit
) {
    Surface(
        color = HomeBackground.copy(alpha = 0.94f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .height(56.dp)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                WaveWeaverLogo(size = 24.dp)
                Spacer(Modifier.width(10.dp))
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = (-0.2).sp
                    ),
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )

                if (user != null) {
                    IconButton(
                        onClick = onAccountClick,
                        modifier = Modifier.testTag("account_button")
                    ) {
                        AuthorAvatar(user = user)
                    }
                } else {
                    Button(
                        onClick = onAccountClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DocsBlue,
                            contentColor = DocsOnPrimary
                        ),
                        shape = RoundedCornerShape(50),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("sign_in_button")
                    ) {
                        Text(
                            text = stringResource(R.string.action_sign_in),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
            HorizontalDivider(color = Color.White.copy(alpha = 0.08f))
        }
    }
}

@Composable
private fun HeroBillboard(
    work: WorkItem,
    onRead: () -> Unit,
    onPublishStory: () -> Unit
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_hero_dracula)
    } else null

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(340.dp)
            .background(
                Brush.linearGradient(
                    listOf(work.paletteStart, work.paletteEnd, HomeBackground)
                )
            )
    ) {
        AsyncImage(
            model = R.drawable.img_hero_dracula,
            contentDescription = stringResource(R.string.cd_hero_art),
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Moody scrim blending seamlessly into HomeBackground
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        0f to work.paletteEnd.copy(alpha = 0.88f),
                        0.55f to work.paletteEnd.copy(alpha = 0.50f),
                        1f to Color.Transparent
                    )
                )
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0f to Color.Transparent,
                        0.5f to HomeBackground.copy(alpha = 0.35f),
                        1f to HomeBackground
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .widthIn(max = 560.dp)
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.featured_label),
                style = MaterialTheme.typography.labelSmall.copy(
                    letterSpacing = 2.2.sp
                ),
                color = Color.White.copy(alpha = 0.78f)
            )
            Text(
                text = work.title,
                fontFamily = PlayfairDisplayFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 38.sp,
                lineHeight = 42.sp,
                color = Color.White
            )
            Text(
                text = buildString {
                    append(work.author)
                    if (work.year != null) append(" · ${work.year}")
                    if (work.genres.isNotEmpty()) append(" · ${work.genres.joinToString(", ")}")
                },
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.78f)
            )
            Text(
                text = work.blurb,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.88f),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(4.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onRead,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color(0xFF111111)
                    ),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                    modifier = Modifier.testTag("hero_read_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoStories,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.action_read),
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Button(
                    onClick = onPublishStory,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White.copy(alpha = 0.16f),
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                    modifier = Modifier.testTag("hero_publish_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(text = stringResource(R.string.action_publish_story))
                }
            }
        }
    }
}

@Composable
private fun WorkRowSection(
    shelf: WorkShelf,
    onWorkClick: (WorkItem) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = shelf.label,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
            color = TextPrimary,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items = shelf.works, key = { "${shelf.id}_${it.id}" }) { work ->
                Column(
                    modifier = Modifier
                        .width(132.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onWorkClick(work) }
                        .testTag("work_card_${work.id}")
                ) {
                    WorkCover(
                        work = work,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(2f / 3f)
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = work.title,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = work.author,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
