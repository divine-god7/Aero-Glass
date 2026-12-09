package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class oo3 implements po3 {
    public final Uri a;
    public final o95 b;

    public oo3(Uri uri, o95 o95Var) {
        this.a = uri;
        this.b = o95Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo3)) {
            return false;
        }
        oo3 oo3Var = (oo3) obj;
        return this.a.equals(oo3Var.a) && this.b.equals(oo3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Photo(uri=" + this.a + ", edit=" + this.b + ")";
    }
}
