package defpackage;

import android.os.Build;
import android.view.DisplayCutout;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xw0 {
    public final DisplayCutout a;

    public xw0(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final v72 a() {
        return Build.VERSION.SDK_INT >= 30 ? v72.c(ww0.b(this.a)) : v72.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xw0.class != obj.getClass()) {
            return false;
        }
        return y33.a(this.a, ((xw0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
