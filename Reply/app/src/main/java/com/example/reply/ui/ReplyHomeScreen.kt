package com.example.reply.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.reply.data.Email
import com.example.reply.data.MailboxType
import com.example.reply.data.ReplyUiState
import com.example.reply.ui.utils.ReplyNavigationType

@Composable
fun ReplyHomeScreen(
    navigationType: ReplyNavigationType,
    replyUiState: ReplyUiState,
    onTabPressed: (MailboxType) -> Unit,
    onEmailCardPressed: (Email) -> Unit,
    onDetailScreenBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (navigationType == ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER && replyUiState.isShowingHomepage) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet(Modifier.width(240.dp)) {
                    NavigationDrawerContent(
                        selectedDestination = replyUiState.currentMailbox,
                        onTabPressed = onTabPressed
                    )
                }
            }
        ) {
            ReplyAppContent(navigationType, replyUiState, onTabPressed, onEmailCardPressed, modifier)
        }
    } else {
        if (replyUiState.isShowingHomepage) {
            ReplyAppContent(navigationType, replyUiState, onTabPressed, onEmailCardPressed, modifier)
        } else {
            ReplyDetailsScreen(replyUiState, onDetailScreenBackPressed, modifier)
        }
    }
}

@Composable
private fun ReplyAppContent(
    navigationType: ReplyNavigationType,
    replyUiState: ReplyUiState,
    onTabPressed: (MailboxType) -> Unit,
    onEmailCardPressed: (Email) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier.fillMaxSize()) {
        AnimatedVisibility(visible = navigationType == ReplyNavigationType.NAVIGATION_RAIL) {
            ReplyNavigationRail(replyUiState.currentMailbox, onTabPressed)
        }

        Column(modifier = Modifier.fillMaxSize().weight(1f)) {
            val emails = replyUiState.mailboxes[replyUiState.currentMailbox] ?: emptyList()

            LazyColumn(modifier = Modifier.weight(1f).padding(horizontal = 16.dp)) {
                items(emails) { email ->
                    EmailListItem(email = email, onCardClick = { onEmailCardPressed(email) })
                }
            }

            AnimatedVisibility(visible = navigationType == ReplyNavigationType.BOTTOM_NAVIGATION) {
                ReplyBottomNavigationBar(replyUiState.currentMailbox, onTabPressed)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmailListItem(email: Email, onCardClick: () -> Unit) {
    Card(onClick = onCardClick, modifier = Modifier.padding(vertical = 4.dp).fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = email.sender, style = MaterialTheme.typography.labelMedium)
            Text(text = email.subject, style = MaterialTheme.typography.titleLarge)
            Text(text = email.body, maxLines = 2, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun ReplyDetailsScreen(replyUiState: ReplyUiState, onBackPressed: () -> Unit, modifier: Modifier) {
    BackHandler { onBackPressed() }
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        IconButton(onClick = onBackPressed) { Text("< Atrás") }
        Text(text = replyUiState.currentSelectedEmail.subject, style = MaterialTheme.typography.headlineMedium)
        Text(text = "De: ${replyUiState.currentSelectedEmail.sender}")
        Spacer(Modifier.height(16.dp))
        Text(text = replyUiState.currentSelectedEmail.body)
    }
}

@Composable
fun ReplyNavigationRail(currentTab: MailboxType, onTabPressed: (MailboxType) -> Unit) {
    NavigationRail(modifier = Modifier.fillMaxHeight()) {
        MailboxType.values().forEach { mailbox ->
            NavigationRailItem(
                selected = currentTab == mailbox,
                onClick = { onTabPressed(mailbox) },
                icon = { Text(mailbox.name.take(1)) },
                label = { Text(mailbox.name) }
            )
        }
    }
}

@Composable
fun ReplyBottomNavigationBar(currentTab: MailboxType, onTabPressed: (MailboxType) -> Unit) {
    NavigationBar(modifier = Modifier.fillMaxWidth()) {
        MailboxType.values().forEach { mailbox ->
            NavigationBarItem(
                selected = currentTab == mailbox,
                onClick = { onTabPressed(mailbox) },
                icon = { Text(mailbox.name.take(1)) },
                label = { Text(mailbox.name) }
            )
        }
    }
}

@Composable
fun NavigationDrawerContent(selectedDestination: MailboxType, onTabPressed: (MailboxType) -> Unit) {
    Column(modifier = Modifier.fillMaxHeight().padding(16.dp)) {
        Text("REPLY", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(24.dp))
        MailboxType.values().forEach { mailbox ->
            NavigationDrawerItem(
                label = { Text(mailbox.name) },
                selected = selectedDestination == mailbox,
                onClick = { onTabPressed(mailbox) }
            )
        }
    }
}