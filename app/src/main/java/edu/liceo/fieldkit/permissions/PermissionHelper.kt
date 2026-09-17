package edu.liceo.fieldkit.permissions

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LifecycleResumeEffect

enum class PermStatus { Granted, NeedsRationale, Denied, NotAsked }

class PermissionState(val status: PermStatus, val request: () -> Unit)

fun Context.openAppSettings() = startActivity(
    Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", packageName, null))
        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
)

// TODO 2
fun Activity.permStatus(p: String, asked: Boolean): PermStatus {
    return when {
        ContextCompat.checkSelfPermission(this, p) == PackageManager.PERMISSION_GRANTED -> PermStatus.Granted
        ActivityCompat.shouldShowRequestPermissionRationale(this, p) -> PermStatus.NeedsRationale
        asked -> PermStatus.Denied
        else -> PermStatus.NotAsked
    }
}

// TODO 3
@Composable
fun rememberPermission(permission: String): PermissionState {
    val context = LocalContext.current
    val activity = context as? Activity ?: error("No Activity found")
    var asked by rememberSaveable { mutableStateOf(false) }
    var status by remember { mutableStateOf(activity.permStatus(permission, asked)) }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { _ ->
        asked = true
        status = activity.permStatus(permission, true)
    }

    LifecycleResumeEffect(permission) {
        status = activity.permStatus(permission, asked)
        onPauseOrDispose { }
    }

    return PermissionState(status) { launcher.launch(permission) }
}