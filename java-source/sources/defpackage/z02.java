package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z02 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final ArrayList d;

    public z02(boolean z, boolean z2, String str, ArrayList arrayList) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z02)) {
            return false;
        }
        z02 z02Var = (z02) obj;
        return this.a == z02Var.a && this.b == z02Var.b && x92.j(this.c, z02Var.c) && this.d.equals(z02Var.d);
    }

    public final int hashCode() {
        int c = yk2.c(Boolean.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return this.d.hashCode() + ((c + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "HomeResume(overlayAllowed=" + this.a + ", keepRunningNeeded=" + this.b + ", homeApp=" + this.c + ", permissions=" + this.d + ")";
    }
}
