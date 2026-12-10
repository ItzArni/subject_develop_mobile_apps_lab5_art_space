package ru.kemsu.mobile.lab5.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.kemsu.mobile.lab5.artspace.data.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MaterialTheme { ArtSpaceApp() } }
    }
}

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {
    var current by rememberSaveable { mutableIntStateOf(0) }
    val artwork = artworkAt(current)
    Surface(modifier = modifier.fillMaxSize()) {
        BoxWithConstraints(Modifier.safeDrawingPadding().padding(24.dp)) {
            val wide = maxWidth > maxHeight
            val detailsMaxHeight = maxHeight * 0.55f
            val previous = { current = (current - 1 + ARTWORK_COUNT) % ARTWORK_COUNT }
            val next = { current = (current + 1) % ARTWORK_COUNT }
            if (wide) {
                Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    ArtworkImage(artwork, Modifier.weight(1f).fillMaxHeight())
                    ArtworkDetails(artwork, current, previous, next,
                        Modifier.weight(1f).fillMaxHeight().verticalScroll(rememberScrollState()))
                }
            } else {
                Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(24.dp)) {
                    ArtworkImage(artwork, Modifier.weight(1f).fillMaxWidth())
                    // Ограниченная прокрутка сохраняет доступ к кнопкам при большом шрифте.
                    ArtworkDetails(artwork, current, previous, next,
                        Modifier.fillMaxWidth().heightIn(max = detailsMaxHeight)
                            .verticalScroll(rememberScrollState()))
                }
            }
        }
    }
}

@Composable
fun ArtworkImage(artwork: Artwork, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, shadowElevation = 6.dp, color = MaterialTheme.colorScheme.surface) {
        Image(
            painter = painterResource(artwork.image),
            contentDescription = stringResource(artwork.title),
            contentScale = ContentScale.Fit,
            modifier = Modifier.padding(24.dp).testTag("artwork")
        )
    }
}

@Composable
fun ArtworkDetails(
    artwork: Artwork, index: Int, onPrevious: () -> Unit, onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text(stringResource(artwork.title), style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.testTag("title"))
                Text(stringResource(R.string.artist), fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp))
                Text(stringResource(R.string.date_unknown), style = MaterialTheme.typography.bodyMedium)
            }
        }
        Text(stringResource(R.string.position, index + 1, ARTWORK_COUNT),
            modifier = Modifier.padding(vertical = 12.dp).testTag("position"))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = onPrevious, modifier = Modifier.weight(1f).testTag("previous")) {
                Text(stringResource(R.string.previous))
            }
            Button(onClick = onNext, modifier = Modifier.weight(1f).testTag("next")) {
                Text(stringResource(R.string.next))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ArtSpacePreview() { MaterialTheme { ArtSpaceApp() } }

@Preview(showBackground = true, widthDp = 800, heightDp = 400)
@Composable
private fun ArtSpaceWidePreview() { MaterialTheme { ArtSpaceApp() } }

