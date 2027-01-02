package com.example.ui.components

import android.text.method.LinkMovementMethod
import android.widget.TextView
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.text.HtmlCompat
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.R
import com.example.data.AuthorProfile
import com.example.data.WorkItem
import com.example.ui.theme.BorderMuted
import com.example.ui.theme.DestructiveOnError
import com.example.ui.theme.DestructiveRed
import com.example.ui.theme.DialogSurface
import com.example.ui.theme.DocsBlue
import com.example.ui.theme.DocsOnPrimary
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun WaveWeaverLogo(
    size: Dp = 24.dp,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(R.drawable.ic_docs_logo),
        contentDescription = stringResource(R.string.cd_waveweaver_logo),
        modifier = modifier.size(size)
    )
}

@Composable
fun WorkCover(
    work: WorkItem,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(8.dp)
    val gradient = remember(work.paletteStart, work.paletteEnd) {
        Brush.linearGradient(listOf(work.paletteStart, work.paletteEnd))
    }

    Box(
        modifier = modifier
            .clip(shape)
            .background(gradient)
            .border(1.dp, Color.White.copy(alpha = 0.1f), shape)
    ) {
        if (work.coverUrl.isNotBlank()) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(work.coverUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = work.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .width(32.dp)
                        .height(1.dp)
                        .background(Color.White.copy(alpha = 0.4f))
                )
                Column {
                    Text(
                        text = work.title,
                        fontFamily = PlayfairDisplayFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp,
                        lineHeight = 19.sp,
                        color = Color.White,
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = work.author.uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            letterSpacing = 1.2.sp
                        ),
                        color = Color.White.copy(alpha = 0.65f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun AuthorAvatar(
    profile: AuthorProfile,
    modifier: Modifier = Modifier
) {
    val label = profile.displayName.ifBlank { profile.email }.ifBlank { "?" }
    Box(
        modifier = modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(DocsBlue),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label.first().uppercaseChar().toString(),
            color = DocsOnPrimary,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun AccountDialog(
    profile: AuthorProfile,
    onDismiss: () -> Unit,
    onSignIn: (name: String, email: String) -> Unit,
    onSignOut: () -> Unit
) {
    var name by remember(profile.displayName) { mutableStateOf(profile.displayName) }
    var email by remember(profile.email) { mutableStateOf(profile.email) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DialogSurface,
        titleContentColor = TextPrimary,
        textContentColor = TextSecondary,
        title = {
            Text(
                text = if (profile.signedIn) "Author profile" else stringResource(R.string.action_sign_in),
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = stringResource(R.string.account_local_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Author display name") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = DocsBlue,
                        unfocusedBorderColor = BorderMuted,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedLabelColor = DocsBlue,
                        unfocusedLabelColor = TextMuted,
                        cursorColor = DocsBlue,
                        focusedContainerColor = SurfaceElevated,
                        unfocusedContainerColor = SurfaceElevated
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("author_name_input")
                )
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email (optional)") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = DocsBlue,
                        unfocusedBorderColor = BorderMuted,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedLabelColor = DocsBlue,
                        unfocusedLabelColor = TextMuted,
                        cursorColor = DocsBlue,
                        focusedContainerColor = SurfaceElevated,
                        unfocusedContainerColor = SurfaceElevated
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("author_email_input")
                )
            }
        },
        dismissButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                if (profile.signedIn) {
                    TextButton(
                        onClick = {
                            onSignOut()
                            onDismiss()
                        },
                        modifier = Modifier.testTag("sign_out_button")
                    ) {
                        Text(stringResource(R.string.action_sign_out), color = DestructiveRed)
                    }
                }
                TextButton(onClick = onDismiss) {
                    Text(stringResource(R.string.action_cancel), color = TextSecondary)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSignIn(name, email)
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = DocsBlue,
                    contentColor = DocsOnPrimary
                ),
                modifier = Modifier.testTag("save_profile_button")
            ) {
                Text(if (profile.signedIn) stringResource(R.string.action_save) else stringResource(R.string.action_sign_in))
            }
        }
    )
}

@Composable
fun ConfirmDeleteDialog(
    title: String,
    description: String,
    confirmLabel: String = stringResource(R.string.action_delete),
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DialogSurface,
        titleContentColor = TextPrimary,
        textContentColor = TextMuted,
        title = { Text(title, style = MaterialTheme.typography.titleMedium) },
        text = { Text(description, style = MaterialTheme.typography.bodyMedium) },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel), color = TextSecondary)
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = DestructiveRed,
                    contentColor = DestructiveOnError
                ),
                modifier = Modifier.testTag("confirm_delete_button")
            ) {
                Text(confirmLabel)
            }
        }
    )
}

@Composable
fun RichHtmlReader(
    html: String,
    modifier: Modifier = Modifier
) {
    val textColor = TextPrimary.toArgb()
    val linkColor = DocsBlue.toArgb()
    AndroidView(
        modifier = modifier.fillMaxWidth(),
        factory = { ctx ->
            TextView(ctx).apply {
                setTextColor(textColor)
                setLinkTextColor(linkColor)
                textSize = 16.5f
                setLineSpacing(0f, 1.55f)
                movementMethod = LinkMovementMethod.getInstance()
                setTextIsSelectable(true)
            }
        },
        update = { tv ->
            tv.text = HtmlCompat.fromHtml(html, HtmlCompat.FROM_HTML_MODE_COMPACT)
        }
    )
}
