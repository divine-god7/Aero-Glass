package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.telephony.TelephonyManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class km6 {
    public static int a(double d, int i) {
        if (i < 2) {
            i = 2;
        }
        int i2 = (((int) d) / i) * i;
        return i2 < i ? i : i2;
    }

    public static c23 b(Context context) {
        Context applicationContext = context.getApplicationContext();
        AudioManager audioManager = (AudioManager) applicationContext.getSystemService(AudioManager.class);
        if (audioManager == null) {
            return null;
        }
        return new c23(audioManager, (TelephonyManager) applicationContext.getSystemService(TelephonyManager.class), (byte) 3);
    }

    public static n75 c(int i, int i2, int i3, int i4) {
        int V = b33.V(i * i2 * i3 * 0.08d);
        if (V <= i4) {
            i4 = V;
        }
        return new n75(i, i2, i3, i4);
    }
}
