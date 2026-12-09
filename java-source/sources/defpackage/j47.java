package defpackage;

import android.app.KeyguardManager;
import android.hardware.display.DisplayManager;
import android.os.PowerManager;
import android.view.Display;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class j47 {
    public static final String a(la0 la0Var) {
        Display display;
        KeyguardManager keyguardManager = (KeyguardManager) la0Var.getSystemService(KeyguardManager.class);
        boolean z = false;
        boolean z2 = keyguardManager != null && keyguardManager.isKeyguardLocked();
        DisplayManager displayManager = (DisplayManager) la0Var.getSystemService(DisplayManager.class);
        Integer valueOf = (displayManager == null || (display = displayManager.getDisplay(0)) == null) ? null : Integer.valueOf(display.getState());
        PowerManager powerManager = (PowerManager) la0Var.getSystemService(PowerManager.class);
        if (powerManager != null && !powerManager.isInteractive()) {
            z = true;
        }
        String str = z2 ? "up" : "down";
        String str2 = (valueOf != null && valueOf.intValue() == 1) ? "off" : (valueOf != null && valueOf.intValue() == 2) ? "on" : (valueOf != null && valueOf.intValue() == 3) ? "dozing" : (valueOf != null && valueOf.intValue() == 4) ? "dozing, suspended" : (valueOf != null && valueOf.intValue() == 6) ? "on, suspended" : "unknown";
        String str3 = !z ? "interactive" : "not interactive";
        StringBuilder t = ru3.t("Android's lock ", str, ", display ", str2, ", ");
        t.append(str3);
        return t.toString();
    }
}
