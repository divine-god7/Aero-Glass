package defpackage;

import android.graphics.Insets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v72 {
    public static final v72 e = new v72(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public v72(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static v72 a(v72 v72Var, v72 v72Var2) {
        return b(Math.max(v72Var.a, v72Var2.a), Math.max(v72Var.b, v72Var2.b), Math.max(v72Var.c, v72Var2.c), Math.max(v72Var.d, v72Var2.d));
    }

    public static v72 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new v72(i, i2, i3, i4);
    }

    public static v72 c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return Insets.of(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v72.class != obj.getClass()) {
            return false;
        }
        v72 v72Var = (v72) obj;
        return this.d == v72Var.d && this.a == v72Var.a && this.c == v72Var.c && this.b == v72Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
