package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class k47 {
    public static final boolean a(Context context) {
        context.getClass();
        AudioManager audioManager = (AudioManager) context.getSystemService(AudioManager.class);
        if (audioManager == null) {
            return false;
        }
        int mode = audioManager.getMode();
        hd4 hd4Var = new hd4();
        hd4Var.add(1);
        hd4Var.add(2);
        hd4Var.add(3);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            hd4Var.add(4);
        }
        if (i >= 33) {
            hd4Var.add(5);
            hd4Var.add(6);
        }
        hd4 f = ux5.f(hd4Var);
        return f.o.containsKey(Integer.valueOf(mode));
    }

    public static final boolean b(Context context) {
        context.getClass();
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        boolean z = activityManager != null && activityManager.isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        aj3 aj3Var = OverlayService.R;
        boolean z2 = OverlayService.S != null;
        if (z) {
            return i < 31 && !z2;
        }
        return true;
    }
}
