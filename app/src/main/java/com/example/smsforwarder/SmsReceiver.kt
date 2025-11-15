package com.example.smsforwarder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {

        val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

        if (!prefs.getBoolean("enabled", false)) return

        val emailTo = prefs.getString("email", null) ?: return
        val subjectBase = prefs.getString("subject", "Forwarded SMS")

        if (Telephony.Sms.Intents.SMS_RECEIVED_ACTION == intent.action) {
            for (sms in Telephony.Sms.Intents.getMessagesFromIntent(intent)) {

                val sender = sms.originatingAddress ?: "Unknown"
                val body = sms.messageBody

                val subject = "$subjectBase - from $sender"
                val text = "From: $sender\n\nMessage:\n$body"

                CoroutineScope(Dispatchers.IO).launch {
                    EmailSender.sendEmail(
                        to = emailTo,
                        subject = subject,
                        body = text
                    )
                }
            }
        }
    }
}
