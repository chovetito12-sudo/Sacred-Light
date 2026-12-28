package com.example.util

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.Uri
import android.widget.Toast
import com.example.BuildConfig
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged

/**
 * Google Play–compliant online update helper and creator support utilities.
 *
 * Detects online status via [ConnectivityManager] (using existing ACCESS_NETWORK_STATE)
 * and routes users to the official Google Play Store listing for safe app updates
 * without requesting prohibited install permissions or dynamic code loading.
 */
object AppUpdateAndSupportHelper {
    const val DEVELOPER_CONTACT_EMAIL: String = "chovetito12@gmail.com"
    const val DEVELOPER_FACEBOOK_URL: String = "https://www.facebook.com/profile.php?id=61585885597790"
    const val OFFICIAL_WEB_APP_URL: String = "https://sacred-light.ai.studio/"
    const val OFFICIAL_GITHUB_REPO_URL: String = "https://github.com/chovetito12-sudo/Sacred-Light"
    const val OFFICIAL_PRIVACY_POLICY_URL: String = "https://chovetito12-sudo.github.io/Sacred-Light/privacy-policy.html"

    /**
     * Observes whether the device currently has an active internet-capable network.
     */
    fun observeOnlineStatus(context: Context): Flow<Boolean> = callbackFlow {
        val cm = context.getSystemService(ConnectivityManager::class.java)
        if (cm == null) {
            trySend(false)
            close()
            return@callbackFlow
        }

        fun checkCurrentlyOnline(): Boolean {
            val activeNetwork = cm.activeNetwork ?: return false
            val caps = cm.getNetworkCapabilities(activeNetwork) ?: return false
            return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                (caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) ||
                    caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                    caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                    caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET))
        }

        trySend(checkCurrentlyOnline())

        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                trySend(true)
            }

            override fun onLost(network: Network) {
                trySend(checkCurrentlyOnline())
            }

            override fun onCapabilitiesChanged(
                network: Network,
                networkCapabilities: NetworkCapabilities
            ) {
                trySend(
                    networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                )
            }
        }

        val registered = try {
            cm.registerDefaultNetworkCallback(callback)
            true
        } catch (_: Throwable) {
            false
        }

        awaitClose {
            if (registered) {
                try {
                    cm.unregisterNetworkCallback(callback)
                } catch (_: Throwable) {
                    // Already unregistered or unavailable.
                }
            }
        }
    }.distinctUntilChanged()

    /**
     * Returns user-friendly bilingual guidance explaining how Google Play handles automatic updates
     * securely without requiring prohibited app-install permissions.
     */
    fun getPlayAutoUpdateGuidance(isEs: Boolean): String = if (isEs) {
        "Cuando está activado, Luz Sagrada te avisa al conectarte y abre Google Play donde puedes marcar 'Actualizar automáticamente' en el menú (⋮) para recibir cada actualización de forma segura."
    } else {
        "When enabled, Sacred Light prompts you when online and opens Google Play where you can check 'Enable auto-update' in the (⋮) menu to receive every update automatically and securely."
    }

    /**
     * Opens the official Google Play Store listing for Sacred Light so users can
     * immediately check for and install updates when online.
     */
    fun openPlayStoreUpdatePage(context: Context, isEs: Boolean = false) {
        val packageName = context.packageName
        val marketIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("market://details?id=$packageName")
        ).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        val webIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
        ).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        try {
            context.startActivity(marketIntent)
        } catch (_: ActivityNotFoundException) {
            try {
                context.startActivity(webIntent)
            } catch (_: Throwable) {
                Toast.makeText(
                    context,
                    if (isEs) {
                        "No se pudo abrir Google Play en este dispositivo."
                    } else {
                        "Could not open Google Play on this device."
                    },
                    Toast.LENGTH_SHORT
                ).show()
            }
        } catch (_: Throwable) {
            try {
                context.startActivity(webIntent)
            } catch (_: Throwable) {
                Toast.makeText(
                    context,
                    if (isEs) {
                        "No se pudo abrir Google Play en este dispositivo."
                    } else {
                        "Could not open Google Play on this device."
                    },
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    /**
     * Launches the user's email client pre-addressed to the app creator.
     */
    fun emailDeveloperSupport(context: Context, isEs: Boolean = false) {
        val subject = if (isEs) {
            "Sacred Light v${BuildConfig.VERSION_NAME} — Comentarios y Soporte"
        } else {
            "Sacred Light v${BuildConfig.VERSION_NAME} — Feedback & Support"
        }
        val uri = Uri.parse(
            "mailto:$DEVELOPER_CONTACT_EMAIL?subject=${Uri.encode(subject)}"
        )
        val intent = Intent(Intent.ACTION_SENDTO, uri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: Throwable) {
            copyDeveloperEmail(context, isEs)
            Toast.makeText(
                context,
                if (isEs) {
                    "No se encontró app de correo. Correo copiado: $DEVELOPER_CONTACT_EMAIL"
                } else {
                    "No email app found. Email copied: $DEVELOPER_CONTACT_EMAIL"
                },
                Toast.LENGTH_LONG
            ).show()
        }
    }

    /**
     * Copies the creator's contact email address to the clipboard.
     */
    fun copyDeveloperEmail(context: Context, isEs: Boolean = false) {
        try {
            val clipboard = context.getSystemService(ClipboardManager::class.java)
            clipboard?.setPrimaryClip(
                ClipData.newPlainText("Sacred Light Contact Email", DEVELOPER_CONTACT_EMAIL)
            )
            Toast.makeText(
                context,
                if (isEs) {
                    "Correo copiado: $DEVELOPER_CONTACT_EMAIL"
                } else {
                    "Email copied: $DEVELOPER_CONTACT_EMAIL"
                },
                Toast.LENGTH_SHORT
            ).show()
        } catch (_: Throwable) {
            // Clipboard unavailable.
        }
    }

    /**
     * Builds a standards-compliant mailto: URI notifying the creator (chovetito12@gmail.com)
     * whenever a community member posts a new app suggestion or feature petition.
     */
    fun buildSuggestionNotificationUri(
        title: String,
        body: String,
        categoryLabel: String,
        isEs: Boolean = false
    ): String {
        val subject = if (isEs) {
            "[Luz Sagrada] Nueva Sugerencia: ${title.trim()}"
        } else {
            "[Sacred Light] New Suggestion Posted: ${title.trim()}"
        }
        val emailBody = buildString {
            appendLine(if (isEs) "Nueva sugerencia publicada en el Tablón de Luz Sagrada:" else "A new suggestion was posted on the Sacred Light Message Board:")
            appendLine()
            appendLine("${if (isEs) "Categoría" else "Category"}: $categoryLabel")
            appendLine("${if (isEs) "Título" else "Title"}: ${title.trim()}")
            appendLine()
            appendLine(if (isEs) "Detalles:" else "Details:")
            appendLine(body.trim())
            appendLine()
            appendLine("App Version: v${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
        }
        return "mailto:$DEVELOPER_CONTACT_EMAIL?subject=${Uri.encode(subject)}&body=${Uri.encode(emailBody)}"
    }

    /**
     * Opens the device's email app pre-filled to chovetito12@gmail.com with the posted suggestion.
     */
    fun notifyDeveloperOfSuggestion(
        context: Context,
        title: String,
        body: String,
        categoryLabel: String,
        isEs: Boolean = false
    ) {
        val uri = Uri.parse(buildSuggestionNotificationUri(title, body, categoryLabel, isEs))
        val intent = Intent(Intent.ACTION_SENDTO, uri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: Throwable) {
            copyDeveloperEmail(context, isEs)
            Toast.makeText(
                context,
                if (isEs) {
                    "Sugerencia publicada. Correo del creador copiado: $DEVELOPER_CONTACT_EMAIL"
                } else {
                    "Suggestion posted! Creator email copied: $DEVELOPER_CONTACT_EMAIL"
                },
                Toast.LENGTH_LONG
            ).show()
        }
    }

    /**
     * Opens the creator's official Facebook profile in the Facebook app or web browser.
     */
    fun openDeveloperFacebook(context: Context, isEs: Boolean = false) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(DEVELOPER_FACEBOOK_URL)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: Throwable) {
            Toast.makeText(
                context,
                if (isEs) {
                    "No se pudo abrir Facebook en este dispositivo."
                } else {
                    "Could not open Facebook on this device."
                },
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    /**
     * Opens the official Sacred Light Web App (https://sacred-light.ai.studio/).
     */
    fun openOfficialWebApp(context: Context, isEs: Boolean = false) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(OFFICIAL_WEB_APP_URL)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: Throwable) {
            copyOfficialWebAppUrl(context, isEs)
        }
    }

    /**
     * Copies https://sacred-light.ai.studio/ to the clipboard.
     */
    fun copyOfficialWebAppUrl(context: Context, isEs: Boolean = false) {
        try {
            val clipboard = context.getSystemService(ClipboardManager::class.java)
            clipboard?.setPrimaryClip(
                ClipData.newPlainText("Sacred Light Web App URL", OFFICIAL_WEB_APP_URL)
            )
            Toast.makeText(
                context,
                if (isEs) "Enlace web copiado: $OFFICIAL_WEB_APP_URL" else "Web App link copied: $OFFICIAL_WEB_APP_URL",
                Toast.LENGTH_SHORT
            ).show()
        } catch (_: Throwable) {
            // Clipboard unavailable.
        }
    }

    /**
     * Opens the live hosted GitHub Pages Privacy Policy URL.
     */
    fun openOnlinePrivacyPolicy(context: Context, isEs: Boolean = false) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(OFFICIAL_PRIVACY_POLICY_URL)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: Throwable) {
            Toast.makeText(
                context,
                if (isEs) "Política en línea: $OFFICIAL_PRIVACY_POLICY_URL" else "Online policy: $OFFICIAL_PRIVACY_POLICY_URL",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
