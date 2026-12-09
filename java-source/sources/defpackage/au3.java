package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class au3 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final short f;

    public au3(boolean z, t94 t94Var, boolean z2) {
        t11 t11Var = bb.a;
        int i = !z ? 262152 : 262144;
        i = t94Var == t94.p ? i | 8192 : i;
        i = z2 ? i : i | 512;
        boolean z3 = t94Var == t94.o;
        this.a = i;
        this.b = z3;
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = (short) 1002;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof au3)) {
            return false;
        }
        au3 au3Var = (au3) obj;
        return this.a == au3Var.a && this.b == au3Var.b && this.c == au3Var.c && this.d == au3Var.d && this.e == au3Var.e && this.f == au3Var.f;
    }

    public final int hashCode() {
        return (yk2.c(yk2.c(yk2.c(yk2.c(yk2.c(this.a * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, false) + this.f) * 31;
    }
}
