package br.com.eduardojads.ludoon.ui.components


import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.eduardojads.ludoon.R
import br.com.eduardojads.ludoon.models.Feed
import br.com.eduardojads.ludoon.models.Story
import br.com.eduardojads.ludoon.ui.theme.StoryCircleColor
import br.com.eduardojads.ludoon.ui.theme.spacingLarge
import br.com.eduardojads.ludoon.ui.theme.spacingMedium

import coil.compose.AsyncImage

@Composable
fun FeedTopBar(feed: Feed) {
    Row(
        modifier = Modifier
            .padding(spacingMedium)
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {

        AsyncImage(
            model = feed.userAvatar,
            contentDescription = stringResource(
                R.string.feed_content,
                feed.userNickName
            ),
            placeholder = painterResource(R.drawable.ic_launcher_background),
            error = painterResource(R.drawable.broken),
            modifier = Modifier
                .size(64.dp)
                .align(Alignment.CenterVertically)
                .fillMaxSize()
                .clip(CircleShape)
                .border(2.dp, StoryCircleColor, CircleShape),
            contentScale = ContentScale.Fit
            //placeholder = painterResource(R.drawable.placeholder), // opcional
            //error = painterResource(R.drawable.error) // opcional
        )

        Column (modifier = Modifier
            .padding(spacingLarge)
            .background(MaterialTheme.colorScheme.background))
        {
            Text(
                feed.userNickName, modifier = Modifier
                    .width(72.dp)
                    .height(24.dp),
                style = MaterialTheme.typography.labelSmall,
                color = Color.Black,
                maxLines = 1,
            )

            Spacer(Modifier.height(2.dp))

            Text(
                feed.localName, modifier = Modifier
                    .width(64.dp)
                    .height(24.dp),
                style = MaterialTheme.typography.labelSmall,
                color = Color.Black,
                maxLines = 1,
            )
        }


    }
}

@Preview
@Composable
fun FeedItemPreview(modifier: Modifier = Modifier) {
    FeedTopBar(Feed("abcde","São Paulo - SP","http","http","aaaaaa","bbbbb"))
}