package app.morphe.patches.citysports

import app.morphe.patcher.patch.resourcePatch
import org.w3c.dom.Element

val gymQrLauncherPatch = resourcePatch(
    name = "City Sports gym QR launcher",
    description = "Adds a 'Gym QR' launcher icon that opens the check-in screen directly.",
    use = true,
) {
    compatibleWith("com.citysportsfitness.android")

    execute {
        document("AndroidManifest.xml").use { doc ->
            val app = doc.getElementsByTagName("application").item(0) as Element

            val alias = doc.createElement("activity-alias")
            alias.setAttribute("android:name", "com.citysportsfitness.android.GymQRLauncher")
            alias.setAttribute("android:targetActivity",
                "com.lafitness.lafitness.widgets.LAFCheckinWidgetPopupActivity")
            alias.setAttribute("android:exported", "true")
            alias.setAttribute("android:enabled", "true")
            alias.setAttribute("android:icon", "@drawable/ic_launcher")
            alias.setAttribute("android:label", "Gym QR")

            val filter = doc.createElement("intent-filter")
            val action = doc.createElement("action").apply {
                setAttribute("android:name", "android.intent.action.MAIN")
            }
            val category = doc.createElement("category").apply {
                setAttribute("android:name", "android.intent.category.LAUNCHER")
            }
            filter.appendChild(action)
            filter.appendChild(category)
            alias.appendChild(filter)

            app.appendChild(alias)
        }
    }
}
