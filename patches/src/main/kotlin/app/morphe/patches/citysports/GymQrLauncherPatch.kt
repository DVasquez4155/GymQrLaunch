package app.morphe.patches.citysports


import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.resourcePatch
import org.w3c.dom.Element

@Suppress("unused")
val gymQrLauncherPatch = resourcePatch(
    name = "City Sports gym QR launcher",
    description = "Adds a 'Gym QR' launcher icon that opens the check-in screen directly.",
) {
    compatibleWith(Compatibility("com.citysportsfitness.android", "City Sports"))

    execute {
        document("AndroidManifest.xml").use { document ->
            val application = document.getElementsByTagName("application").item(0) as Element

            val alias = document.createElement("activity-alias")
            alias.setAttribute("android:name", "com.citysportsfitness.android.GymQRLauncher")
            alias.setAttribute(
                "android:targetActivity",
                "com.lafitness.lafitness.widgets.LAFCheckinWidgetPopupActivity"
            )
            alias.setAttribute("android:exported", "true")
            alias.setAttribute("android:enabled", "true")
            alias.setAttribute("android:icon", "@drawable/ic_launcher")
            alias.setAttribute("android:label", "Gym QR")

            val filter = document.createElement("intent-filter")
            filter.appendChild(document.createElement("action").apply {
                setAttribute("android:name", "android.intent.action.MAIN")
            })
            filter.appendChild(document.createElement("category").apply {
                setAttribute("android:name", "android.intent.category.LAUNCHER")
            })
            alias.appendChild(filter)

            application.appendChild(alias)
        }
    }
}
