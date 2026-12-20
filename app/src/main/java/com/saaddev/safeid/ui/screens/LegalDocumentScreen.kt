package com.saaddev.safeid.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saaddev.safeid.ui.theme.SafeIdTheme

/**
 * Single base URL for hosted GitHub Pages legal documents.
 * Update this constant if your repository name or custom domain changes.
 */
const val LEGAL_BASE_URL = "https://chsaad-dev.github.io/SafeID"

private const val LEGAL_EFFECTIVE_DATE = "Effective Date: December 2026"
private const val LEGAL_SUPPORT_EMAIL = "saaddevlabs@gmail.com"

enum class LegalDocumentType(
    val routeArg: String,
    val title: String,
    val fileName: String
) {
    PRIVACY_POLICY("privacy", "Privacy Policy", "privacy-policy.html"),
    TERMS("terms", "Terms of Service", "terms.html"),
    DISCLAIMER("disclaimer", "Disclaimer", "disclaimer.html");

    val onlineUrl: String get() = "$LEGAL_BASE_URL/$fileName"

    companion object {
        fun fromRouteArg(arg: String?): LegalDocumentType {
            return entries.firstOrNull { it.routeArg == arg } ?: PRIVACY_POLICY
        }
    }
}

private data class LegalSection(
    val heading: String,
    val body: String,
    val bullets: List<String> = emptyList(),
    val footer: String? = null
)

private fun sectionsFor(type: LegalDocumentType): Pair<String?, List<LegalSection>> {
    return when (type) {
        LegalDocumentType.PRIVACY_POLICY -> {
            "All document processing runs 100% on your device. SafeID never uploads your images or PDFs to SaadDev Labs servers." to listOf(
                LegalSection(
                    heading = "1. On-Device Document Processing",
                    body = "SafeID is designed to help you protect sensitive documents before sharing them. Every document operation is performed strictly inside your device memory and local storage, including:",
                    bullets = listOf(
                        "Manual 4-corner perspective cropping and rotation.",
                        "Document enhancement filters (Original, Clean Scan, Color Boost).",
                        "Diagonal text watermarking and localized blur/pixelation masking.",
                        "On-device OCR detection for sensitive numbers using bundled Google ML Kit models (no image or text leaves your device).",
                        "PDF, JPG, and PNG generation, multi-page PDF bundling, and passport photo print grid layout."
                    ),
                    footer = "SaadDev Labs does not operate servers that receive, view, process, or store your documents."
                ),
                LegalSection(
                    heading = "2. EXIF & GPS Metadata Stripping",
                    body = "When you open or capture an image, SafeID inspects and strips embedded EXIF metadata (such as GPS coordinates, camera make/model, capture timestamps, and software tags) before producing your exported file, helping reduce unintended location or device exposure when you share the result."
                ),
                LegalSection(
                    heading = "3. Temporary Cache & Auto-Delete",
                    body = "While editing, SafeID places temporary working files inside the app's private cache directory (safeid_exports). An Auto-delete temporary file toggle is enabled by default on the Export & Share screen so temporary working copies are automatically deleted when you tap Done or leave the session.",
                    footer = "Files you explicitly save via Save to Downloads are written to Downloads/SafeID/ under your control. Custom watermark presets and theme preferences are stored locally using Android SharedPreferences."
                ),
                LegalSection(
                    heading = "4. No Account or Login Required",
                    body = "SafeID does not require account registration, sign-in, email addresses, phone numbers, or cloud backups. We do not collect your name, postal address, government ID numbers, or contact list."
                ),
                LegalSection(
                    heading = "5. Permissions Used",
                    body = "SafeID requests only the permissions needed for its features:",
                    bullets = listOf(
                        "Camera: Used solely when you tap Take Photo to capture a document or portrait image. Photos are processed locally.",
                        "Internet & Network State: Used solely by the Google AdMob SDK to load and display advertisements. Your documents are never transmitted over the network by SafeID."
                    ),
                    footer = "Photo selection uses the Android system Photo Picker so broad gallery/storage permissions are not required."
                ),
                LegalSection(
                    heading = "6. Google AdMob Advertising Disclosure",
                    body = "SafeID is supported by advertisements served through Google AdMob (Google Mobile Ads SDK). When your device is online, AdMob may collect and process certain information in accordance with Google's privacy policies, which may include:",
                    bullets = listOf(
                        "Device Advertising ID and app set identifiers.",
                        "IP address (which may be used to estimate general geographic location).",
                        "Basic device information, ad interactions, and diagnostic/crash data."
                    ),
                    footer = "You can manage or reset your Advertising ID and ad personalization settings in your Android device settings. SafeID does not pass document content, file names, or OCR text to AdMob."
                ),
                LegalSection(
                    heading = "7. Children's Privacy",
                    body = "SafeID is a general-purpose document utility not directed to children under the age of 13. SaadDev Labs does not knowingly collect personal information from children."
                ),
                LegalSection(
                    heading = "8. Changes to This Policy",
                    body = "We may update this Privacy Policy from time to time to reflect app updates or legal requirements. Updated versions will be published online and bundled offline inside the app with a revised effective date."
                ),
                LegalSection(
                    heading = "9. Contact",
                    body = "If you have any questions about this Privacy Policy, please contact SaadDev Labs at: $LEGAL_SUPPORT_EMAIL"
                )
            )
        }

        LegalDocumentType.TERMS -> {
            null to listOf(
                LegalSection(
                    heading = "1. Acceptance of Terms",
                    body = "By downloading, installing, or using SafeID (the \"App\"), developed by SaadDev Labs, you agree to be bound by these Terms of Service. If you do not agree with these terms, please do not use the App."
                ),
                LegalSection(
                    heading = "2. Free Utility License",
                    body = "SafeID is provided as a free, ad-supported utility application. SaadDev Labs grants you a limited, non-exclusive, non-transferable, revocable license to use the App on compatible Android devices for lawful personal or business document preparation."
                ),
                LegalSection(
                    heading = "3. User Responsibility for Documents",
                    body = "You retain full ownership and responsibility for all images, identification cards, certificates, receipts, and other documents you select, capture, edit, watermark, redact, save, or share using SafeID. You agree that you will:",
                    bullets = listOf(
                        "Only process documents you own or are legally authorized to handle.",
                        "Not use the App for fraud, forgery, identity theft, misrepresentation, or any unlawful purpose.",
                        "Carefully inspect every exported PDF, JPG, or PNG before sharing it, especially after automatic number masking or manual blurring, to confirm sensitive information is adequately covered and required details remain legible."
                    )
                ),
                LegalSection(
                    heading = "4. Intellectual Property",
                    body = "The SafeID app name, logo, interface design, source code, and original visual elements are the intellectual property of SaadDev Labs and are protected by applicable copyright and intellectual property laws. You may not copy, modify, reverse engineer, redistribute, or resell the App except as permitted by law."
                ),
                LegalSection(
                    heading = "5. Third-Party Services",
                    body = "The App displays advertisements through Google AdMob and includes Google ML Kit for on-device text recognition. Your use of the App may be subject to applicable third-party terms and policies governing those SDKs."
                ),
                LegalSection(
                    heading = "6. Disclaimer of Warranties",
                    body = "SafeID is provided on an \"as is\" and \"as available\" basis without warranties of any kind, whether express or implied. SaadDev Labs does not guarantee that exported documents will meet the specific formatting, legibility, or acceptance rules of any bank, telecom operator, employer, embassy, or government agency, or that on-device OCR will detect every sensitive number."
                ),
                LegalSection(
                    heading = "7. Limitation of Liability",
                    body = "To the fullest extent permitted by applicable law, SaadDev Labs shall not be liable for any indirect, incidental, special, consequential, or punitive damages, or any loss of data, documents, or opportunities arising from your use of or inability to use SafeID."
                ),
                LegalSection(
                    heading = "8. Updates & Contact",
                    body = "We may update these Terms of Service as SafeID evolves. Continued use of the App after changes take effect constitutes acceptance of the revised terms. Questions may be sent to: $LEGAL_SUPPORT_EMAIL"
                )
            )
        }

        LegalDocumentType.DISCLAIMER -> {
            "SafeID is an independent document utility app developed by SaadDev Labs. It is NOT affiliated with, endorsed by, sponsored by, or an official app of any government, ministry, or ID-issuing authority." to listOf(
                LegalSection(
                    heading = "1. No Government Affiliation",
                    body = "SafeID does not represent any government entity and cannot issue, verify, renew, validate, or submit official identification documents, passports, visas, national ID cards, or driver's licenses. Any reference to document types (such as ID card, passport photo, KYC, or visa) describes general image-formatting and watermarking utilities only."
                ),
                LegalSection(
                    heading = "2. No Guarantee of Acceptance",
                    body = "Organizations such as banks, telecom providers, employers, embassies, and government portals set their own rules for acceptable photocopies, watermarks, image compression, and passport photo dimensions. Always review official submission guidelines before sending a document prepared with SafeID."
                ),
                LegalSection(
                    heading = "3. Manual Verification of Redactions",
                    body = "While SafeID provides EXIF/GPS metadata stripping, manual blur brushing, and optional on-device OCR number detection, automated detection may miss certain numbers, fonts, or rotated text. You are responsible for inspecting the final exported file before sharing it."
                ),
                LegalSection(
                    heading = "4. Not Legal or Security Advice",
                    body = "Information and watermark templates provided within SafeID are for convenience only and do not constitute legal, regulatory, compliance, or cybersecurity advice. Adding a watermark does not make a document impossible to misuse or alter."
                ),
                LegalSection(
                    heading = "5. Contact",
                    body = "For questions about this Disclaimer, contact SaadDev Labs at: $LEGAL_SUPPORT_EMAIL"
                )
            )
        }
    }
}

@Composable
fun LegalDocumentScreen(
    documentType: LegalDocumentType,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val colors = SafeIdTheme.colors
    val (highlightText, sections) = sectionsFor(documentType)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.bgPrimary)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Minimal Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onNavigateBack,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = colors.textPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = documentType.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // Scrollable Offline Legal Content
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "SafeID • SaadDev Labs • $LEGAL_EFFECTIVE_DATE",
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal,
                color = colors.textSecondary,
                modifier = Modifier.padding(horizontal = 2.dp)
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = colors.bgElevated,
                border = BorderStroke(1.dp, colors.borderHairline),
                shadowElevation = 0.dp
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    if (highlightText != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(colors.bgSubtle)
                                .border(1.dp, colors.borderHairline, RoundedCornerShape(12.dp))
                                .padding(horizontal = 14.dp, vertical = 12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                if (documentType == LegalDocumentType.PRIVACY_POLICY) {
                                    Box(
                                        modifier = Modifier
                                            .padding(top = 6.dp)
                                            .size(7.dp)
                                            .clip(CircleShape)
                                            .background(colors.statusSafeDot)
                                    )
                                }
                                Text(
                                    text = highlightText,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = colors.textPrimary,
                                    lineHeight = 20.sp
                                )
                            }
                        }
                    }

                    sections.forEach { section ->
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = section.heading,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = colors.textPrimary
                            )
                            Text(
                                text = section.body,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Normal,
                                color = colors.textSecondary,
                                lineHeight = 21.sp
                            )
                            if (section.bullets.isNotEmpty()) {
                                Column(
                                    modifier = Modifier.padding(top = 2.dp, start = 6.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    section.bullets.forEach { item ->
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Text(
                                                text = "•",
                                                fontSize = 14.sp,
                                                color = colors.textTertiary
                                            )
                                            Text(
                                                text = item,
                                                fontSize = 14.sp,
                                                color = colors.textSecondary,
                                                lineHeight = 20.sp,
                                                modifier = Modifier.weight(1f)
                                            )
                                        }
                                    }
                                }
                            }
                            if (section.footer != null) {
                                Text(
                                    text = section.footer,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Normal,
                                    color = colors.textSecondary,
                                    lineHeight = 21.sp,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))
        }

        // Subtle Bottom Button: View Online Version
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .height(46.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable {
                    try {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(documentType.onlineUrl))
                        context.startActivity(intent)
                    } catch (_: Exception) {
                        Toast.makeText(context, "Unable to open browser", Toast.LENGTH_SHORT).show()
                    }
                },
            shape = RoundedCornerShape(12.dp),
            color = colors.bgSubtle,
            border = BorderStroke(1.dp, colors.borderHairline),
            shadowElevation = 0.dp
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "View Online Version",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = colors.textPrimary
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                    contentDescription = null,
                    tint = colors.textSecondary,
                    modifier = Modifier.size(15.dp)
                )
            }
        }
    }
}
