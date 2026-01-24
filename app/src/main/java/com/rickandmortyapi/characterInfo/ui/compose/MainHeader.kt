package com.rickandmortyapi.characterInfo.ui.compose

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person2
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.rickandmortyapi.R
import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.ui.theme.Black
import com.rickandmortyapi.ui.theme.PinkA400

@SuppressLint("ComposableNaming")
@Composable
fun mainHeader(characterInfo: CharacterInfoEntity?) {
    ConstraintLayout {
        val (avatarIcon, characterImage) = createRefs()
        SubcomposeAsyncImage(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .graphicsLayer {
                    clip = true
                    shape = BottomRoundedArcShape()
                }
                .constrainAs(characterImage) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
            model = ImageRequest.Builder(LocalContext.current)
                .data(characterInfo?.image)
                .crossfade(true)
                .build(),
            contentDescription = "Character Image",
            contentScale = ContentScale.Crop,
            loading = {
                Image(
                    painter = painterResource(R.drawable.item_place_holder),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
            },
            error = {
                Image(
                    painter = painterResource(R.drawable.item_place_holder_error),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
        avatarIcon(
            modifier = Modifier.constrainAs(avatarIcon) {
                bottom.linkTo(parent.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            },
        )
    }
    characterInfo?.let {
        Text(
            modifier = Modifier.padding(start = 16.dp, top = 30.dp, end = 16.dp),
            text = it.name,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = Black,
        )
    }
}

@SuppressLint("ComposableNaming")
@Composable
fun avatarIcon(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .offset(0.dp, 25.dp),
    ) {
        Icon(
            modifier = Modifier.size(48.dp),
            imageVector = Icons.Filled.Person2,
            contentDescription = "Avatar Icon",
            tint = PinkA400,
        )
    }
}
