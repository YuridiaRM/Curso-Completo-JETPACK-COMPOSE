package com.example.reply.data

object LocalEmailsDataProvider {
    val defaultEmail = Email(
        id = -1,
        sender = "Sistema",
        subject = "Bienvenida",
        body = "Bienvenida a la app de Reply, Yuri."
    )

    val allEmails = listOf(
        Email(
            id = 1L,
            sender = "El Profe",
            subject = "Proyecto TICs",
            body = "No olvides subir el reporte de la práctica a la plataforma.",
            mailbox = MailboxType.Inbox
        ),
        Email(
            id = 2L,
            sender = "Amazon",
            subject = "Tu pedido ha llegado",
            body = "Tu paquete para la Asus Zenbook ha sido entregado.",
            mailbox = MailboxType.Inbox
        )
    )
}