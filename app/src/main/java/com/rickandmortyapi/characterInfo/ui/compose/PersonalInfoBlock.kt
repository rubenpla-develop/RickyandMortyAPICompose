package com.rickandmortyapi.characterInfo.ui.compose

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cabin
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material.icons.filled.StarRate
import androidx.compose.material.icons.filled.Update
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.rickandmortyapi.R
import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.ui.theme.Black
import com.rickandmortyapi.ui.theme.PinkA400

@SuppressLint("ComposableNaming")
@Composable
fun personalInfoBlock(characterDetail: CharacterInfoEntity?) {
    val context = LocalContext.current
    ConstraintLayout(modifier = Modifier.fillMaxWidth()) {
        val (
            typeLabel, typeValue, genderLabel, genderValue,
            statusLabel, statusValue, speciesLabel, speciesValue,
        ) = createRefs()

        val startGuideLine = createGuidelineFromStart(0.09f)
        val endGuideline = createGuidelineFromEnd(0.48f)
        Row(
            modifier = Modifier
                .wrapContentSize()
                .constrainAs(typeLabel) {
                    top.linkTo(parent.top, margin = 16.dp)
                    start.linkTo(startGuideLine, margin = 16.dp)
                },
        ) {
            Icon(
                modifier = Modifier.padding(start = 8.dp),
                imageVector = Icons.Filled.Update,
                contentDescription = context.getString(R.string.content_description_personal_info_block_type_label),
                tint = PinkA400,
            )
            Text(
                modifier = Modifier.padding(start = 2.dp),
                text = context.getString(R.string.character_info_screen_type_label),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Black,
            )
        }
        Text(
            modifier = Modifier.semantics {
                contentDescription = context.getString(R.string.content_description_personal_info_block_type_value)
            }
                .constrainAs(typeValue) {
                    top.linkTo(typeLabel.bottom, margin = 8.dp)
                    start.linkTo(typeLabel.start)
                    end.linkTo(typeLabel.end)
                },
            text = characterDetail?.type.toString(),
            textAlign = TextAlign.Center,
            color = Black,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
        )
        Row(
            modifier = Modifier
                .wrapContentSize()
                .constrainAs(genderLabel) {
                    top.linkTo(parent.top, margin = 16.dp)
                    start.linkTo(endGuideline, margin = 16.dp)
                },
        ) {
            Icon(
                modifier = Modifier.padding(start = 8.dp),
                imageVector = Icons.Filled.StarRate,
                contentDescription = context.getString(R.string.content_description_personal_info_block_gender_label),
                tint = PinkA400,
            )
            Text(
                modifier = Modifier.padding(start = 2.dp),
                text = context.getString(R.string.character_info_screen_gender_label),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Black,
            )
        }
        Text(
            modifier = Modifier.semantics {
                contentDescription = context.getString(R.string.content_description_personal_info_block_gender_value)
            }.constrainAs(genderValue) {
                top.linkTo(genderLabel.bottom, margin = 8.dp)
                start.linkTo(genderLabel.start)
                end.linkTo(genderLabel.end)
            },
            text = characterDetail?.gender ?: "",
            textAlign = TextAlign.Center,
            color = Black,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
        )

        Row(
            modifier = Modifier
                .wrapContentSize()
                .constrainAs(statusLabel) {
                    top.linkTo(typeValue.bottom, margin = 16.dp)
                    start.linkTo(startGuideLine, margin = 16.dp)
                },
        ) {
            Icon(
                modifier = Modifier.padding(start = 8.dp),
                imageVector = Icons.Filled.Cabin,
                contentDescription = context.getString(R.string.content_description_personal_info_block_status_label),
                tint = PinkA400,
            )
            Text(
                modifier = Modifier.padding(start = 2.dp),
                text = context.getString(R.string.character_info_screen_status_label),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Black,
            )
        }
        Text(
            modifier = Modifier.semantics {
                contentDescription = context.getString(R.string.content_description_personal_info_block_status_value)
            }.constrainAs(statusValue) {
                top.linkTo(statusLabel.bottom, margin = 8.dp)
                start.linkTo(statusLabel.start)
                end.linkTo(statusLabel.end)
            },
            text = characterDetail?.status.toString(),
            textAlign = TextAlign.Center,
            color = Black,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
        )
        Row(
            modifier = Modifier
                .wrapContentSize()
                .constrainAs(speciesLabel) {
                    top.linkTo(genderValue.bottom, margin = 16.dp)
                    start.linkTo(endGuideline, margin = 16.dp)
                },
        ) {
            Icon(
                modifier = Modifier.padding(start = 8.dp),
                imageVector = Icons.Filled.Cookie,
                contentDescription = context.getString(R.string.content_description_personal_info_block_type_label),
                tint = PinkA400,
            )
            Text(
                modifier = Modifier.padding(start = 2.dp),
                text = context.getString(R.string.character_info_screen_species_label),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Black,
            )
        }
        Text(
            modifier = Modifier.semantics {
                contentDescription = context.getString(R.string.content_description_personal_info_block_species_value)
            }.constrainAs(speciesValue) {
                top.linkTo(speciesLabel.bottom, margin = 8.dp)
                start.linkTo(speciesLabel.start)
                end.linkTo(genderLabel.end)
            },
            text = characterDetail?.species.toString(),
            textAlign = TextAlign.Center,
            color = Black,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
        )
    }
}
