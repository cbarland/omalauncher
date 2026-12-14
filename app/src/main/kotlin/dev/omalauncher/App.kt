package dev.omalauncher

import android.app.Application
import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import dev.omalauncher.system.AppLanguage
import dev.omalauncher.widgets.lang.MeshKernels
import dev.omalauncher.widgets.render.NativeMeshKernel

class App : Application() {
    val runtime by lazy { Runtime(this) }
    // Discovery and consent never initialize the Linux runtime.
    val desktopAccess by lazy { dev.omalauncher.desktop.DesktopAccess(this) }

    override fun onCreate() {
        super.onCreate()
        MeshKernels.kernel = NativeMeshKernel
    }

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
        AppLanguage.load(this, base)
    }

    override fun getResources(): Resources = AppLanguage.resources(baseContext, super.getResources())

    override fun onConfigurationChanged(newConfig: Configuration) {
        // Android has set the default Locale back to the phone's.
        AppLanguage.applyDefault()
        super.onConfigurationChanged(newConfig)
    }
}
