@file:OptIn(ExperimentalMaterial3Api::class)

package com.perkedel.htwidgets.ui.bars

import android.content.Context
import android.view.SoundEffectConstants
import android.view.View
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.perkedel.htwidgets.R

@Composable
@Preview
fun HTWidgetsAppBar(
    context: Context = LocalContext.current,
    textTitle:String = context.applicationInfo.name,
    textDescription:String? = "",
    iconModel: Any? = null,
    icon: (@Composable () -> Unit)? = {
        iconModel?.let {
            AsyncImage(
                modifier = Modifier.padding(8.dp),
                model = it,
                contentDescription = "",
                placeholder = painterResource(R.drawable.placeholder),
                error = painterResource(R.drawable.mavrickle),
            )
        }
    },
    title: @Composable () -> Unit = {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            icon?.let {
                it()
            }
            if(!textDescription.isNullOrEmpty()){
                Column {
                    Text(
                        modifier = Modifier.basicMarquee(

                        ),
                        text = textTitle
                    )
                    Text(
                        modifier = Modifier.basicMarquee(

                        ),
                        lineHeight = 8.sp,
                        text = textDescription,
                        maxLines = 1,
                        fontSize = 12.sp,
                    )
                }
            } else {
                Text(
                    modifier = Modifier.basicMarquee(

                    ),
                    text = textTitle
                )
            }
        }
    },
    canNavigateBack: Boolean = false,
    navigateUp: () -> Unit = {},
    hideIt: Boolean = false,
    hideMenuButton: Boolean = true,
    modifier: Modifier = Modifier,
    actions: @Composable() (RowScope.() -> Unit) = {},
    onMoreMenu: (() -> Unit)? = null,
    moreMenuIcon: @Composable () -> Unit = {
        Icon(
            imageVector = Icons.Filled.MoreVert,
            contentDescription = "Menu"
        )
    },
    windowInsets: WindowInsets = TopAppBarDefaults.windowInsets,
    scrollBehavior: TopAppBarScrollBehavior? = null,
    colors: TopAppBarColors = topAppBarColors(
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        titleContentColor = MaterialTheme.colorScheme.primary,
    ),
    expandedHeight: Dp = TopAppBarDefaults.TopAppBarExpandedHeight,
    view: View = LocalView.current,
){
    TopAppBar(
        title = title,
        colors = colors,
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(
                    onClick = {
                        view.playSoundEffect(SoundEffectConstants.CLICK)
                        navigateUp()
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
//                        contentDescription = stringResource(R.string.back_button)
                        contentDescription = "Back"
                    )
                }
            }
        },
        actions = {
            actions() // https://youtu.be/laL2lAts_Rc
            if (onMoreMenu != null && !hideMenuButton) {
                IconButton(
                    onClick = {
                        view.playSoundEffect(SoundEffectConstants.CLICK)
                        onMoreMenu()
                    },
                ) {
                    moreMenuIcon()
                }
            }
        },
        windowInsets = windowInsets,
        scrollBehavior = scrollBehavior,
        expandedHeight = expandedHeight,
    )
}