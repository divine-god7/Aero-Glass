package defpackage;

import android.os.Build;
import android.view.KeyEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class jw6 {
    public static boolean a(int i, KeyEvent keyEvent) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 31 || i2 > 32) {
            return false;
        }
        if (i != 5) {
            return (i == 27 || i == 84) && keyEvent.getRepeatCount() > 0;
        }
        return true;
    }
}
