package com.example.reply.data

data class Email(
    val id: Long,
    val sender: String,
    val subject: String,
    val body: String,
    val mailbox: MailboxType = MailboxType.Inbox,
    val createdAt: String = ""
)

enum class MailboxType {
    Inbox, Sent, Drafts, Spam
}