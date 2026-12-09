package defpackage;

import android.content.ComponentName;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p30 {
    public final ComponentName a;
    public final boolean b;

    public p30(ComponentName componentName, boolean z) {
        this.a = componentName;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p30)) {
            return false;
        }
        p30 p30Var = (p30) obj;
        return this.a.equals(p30Var.a) && this.b == p30Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CameraApp(component=" + this.a + ", system=" + this.b + ")";
    }
}
