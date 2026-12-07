package com.example.ui.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.example.data.StudioContentCatalog
import com.example.model.AppLanguage
import com.example.model.ContactFormState
import com.example.ui.components.CopyrightFooter
import com.example.ui.components.StudioCard
import com.example.ui.components.studioTextFieldColors
import com.example.ui.theme.DeepCyanContainer
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.IceWhite
import com.example.ui.theme.LuminousViolet
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.TonalGlass
import com.example.ui.theme.mixedScriptAnnotatedString

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ContactScreen(
    language: AppLanguage,
    formState: ContactFormState,
    onNameChange: (String) -> Unit,
    onContactInfoChange: (String) -> Unit,
    onServiceSelect: (String) -> Unit,
    onBriefChange: (String) -> Unit,
    onValidateInquiry: () -> Pair<String, String>?,
    onShowSnackbar: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = mixedScriptAnnotatedString(StudioContentCatalog.contactHeading.get(language)),
                        style = MaterialTheme.typography.headlineMedium,
                        color = IceWhite
                    )
                    Text(
                        text = mixedScriptAnnotatedString(StudioContentCatalog.contactSubtitle.get(language)),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                StudioCard(accentColor = HairlineBorder) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = if (language == AppLanguage.HI) "सेवा चुनें:" else "Select a service:",
                            style = MaterialTheme.typography.labelLarge,
                            color = ElectricCyan
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            StudioContentCatalog.services.forEach { service ->
                                FilterChip(
                                    selected = service.id == formState.selectedServiceId,
                                    onClick = { onServiceSelect(service.id) },
                                    label = {
                                        Text(
                                            text = mixedScriptAnnotatedString(service.title.get(language)),
                                            style = MaterialTheme.typography.labelMedium
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = DeepCyanContainer,
                                        selectedLabelColor = ElectricCyan,
                                        containerColor = TonalGlass,
                                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag("contact_service_chip_${service.id}")
                                )
                            }
                        }

                        OutlinedTextField(
                            value = formState.name,
                            onValueChange = onNameChange,
                            label = { Text(if (language == AppLanguage.HI) "आपका नाम" else "Your Name") },
                            isError = formState.nameError != null,
                            supportingText = formState.nameError?.let { err -> { Text(err) } },
                            singleLine = true,
                            colors = studioTextFieldColors(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_name_input")
                        )

                        OutlinedTextField(
                            value = formState.contactInfo,
                            onValueChange = onContactInfoChange,
                            label = {
                                Text(
                                    if (language == AppLanguage.HI) "ईमेल या फोन नंबर" else "Email or Phone"
                                )
                            },
                            isError = formState.contactError != null,
                            supportingText = formState.contactError?.let { err -> { Text(err) } },
                            singleLine = true,
                            colors = studioTextFieldColors(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_info_input")
                        )

                        OutlinedTextField(
                            value = formState.projectBrief,
                            onValueChange = onBriefChange,
                            label = {
                                Text(
                                    if (language == AppLanguage.HI) "प्रोजेक्ट या डबिंग विवरण" else "Project or Dubbing Brief"
                                )
                            },
                            placeholder = {
                                Text(
                                    if (language == AppLanguage.HI) "अपनी आवश्यकता, समय और भाषा लिखें..."
                                    else "Tell Vivek about your goal, timeline, or language needs..."
                                )
                            },
                            isError = formState.briefError != null,
                            supportingText = formState.briefError?.let { err -> { Text(err) } },
                            minLines = 3,
                            maxLines = 5,
                            colors = studioTextFieldColors(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_brief_input")
                        )

                        Button(
                            onClick = {
                                val inquiry = onValidateInquiry() ?: return@Button
                                val (subject, body) = inquiry
                                val mailIntent = Intent(Intent.ACTION_SENDTO).apply {
                                    data = Uri.parse("mailto:")
                                    putExtra(Intent.EXTRA_EMAIL, arrayOf(StudioContentCatalog.creatorEmail))
                                    putExtra(Intent.EXTRA_SUBJECT, subject)
                                    putExtra(Intent.EXTRA_TEXT, body)
                                }
                                try {
                                    context.startActivity(mailIntent)
                                } catch (_: ActivityNotFoundException) {
                                    clipboard.setText(AnnotatedString("$subject\n\n$body"))
                                    onShowSnackbar(
                                        if (language == AppLanguage.HI) {
                                            "कोई ईमेल ऐप नहीं मिला — संदेश क्लिपबोर्ड पर कॉपी हो गया!"
                                        } else {
                                            "No email app found — inquiry copied to clipboard!"
                                        }
                                    )
                                }
                            },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ElectricCyan,
                                contentColor = ObsidianBg
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("contact_send_email_button")
                        ) {
                            Icon(Icons.Filled.MailOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (language == AppLanguage.HI) "ईमेल से भेजें" else "Send via Email",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    val inquiry = onValidateInquiry() ?: return@OutlinedButton
                                    val (subject, body) = inquiry
                                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_SUBJECT, subject)
                                        putExtra(Intent.EXTRA_TEXT, "$subject\n\n$body")
                                    }
                                    context.startActivity(Intent.createChooser(shareIntent, "Share inquiry"))
                                },
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, LuminousViolet.copy(alpha = 0.6f)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = IceWhite),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("contact_share_button")
                            ) {
                                Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (language == AppLanguage.HI) "शेयर करें" else "Share Brief",
                                    maxLines = 1
                                )
                            }

                            OutlinedButton(
                                onClick = {
                                    val inquiry = onValidateInquiry() ?: return@OutlinedButton
                                    val (subject, body) = inquiry
                                    clipboard.setText(AnnotatedString("$subject\n\n$body"))
                                    onShowSnackbar(
                                        if (language == AppLanguage.HI) "संदेश कॉपी हो गया!" else "Inquiry copied to clipboard!"
                                    )
                                },
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, HairlineBorder),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = ElectricCyan),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("contact_copy_button")
                            ) {
                                Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (language == AppLanguage.HI) "कॉपी करें" else "Copy Brief",
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            item {
                StudioCard(accentColor = ElectricCyan.copy(alpha = 0.35f)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (language == AppLanguage.HI) "सीधा ईमेल पता" else "Direct Studio Email",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = StudioContentCatalog.creatorEmail,
                                style = MaterialTheme.typography.titleMedium,
                                color = ElectricCyan
                            )
                        }
                        IconButton(
                            onClick = {
                                clipboard.setText(AnnotatedString(StudioContentCatalog.creatorEmail))
                                onShowSnackbar(
                                    if (language == AppLanguage.HI) "ईमेल कॉपी हो गया" else "Email copied"
                                )
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ContentCopy,
                                contentDescription = if (language == AppLanguage.HI) "ईमेल कॉपी करें" else "Copy email",
                                tint = ElectricCyan
                            )
                        }
                    }
                }
            }

            item {
                CopyrightFooter(language = language)
            }
        }
    }
}
