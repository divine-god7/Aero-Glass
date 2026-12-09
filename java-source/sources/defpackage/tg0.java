package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tg0 {
    public final float a;
    public final boolean b;
    public final float c;
    public final Boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    public tg0(float f, boolean z, float f2, Boolean bool, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.a = f;
        this.b = z;
        this.c = f2;
        this.d = bool;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = z6;
        this.j = z7;
        this.k = z8;
        this.l = z9;
    }

    public static tg0 a(tg0 tg0Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = tg0Var.a;
        }
        float f3 = f;
        boolean z = tg0Var.b;
        float f4 = (i & 4) != 0 ? tg0Var.c : f2;
        Boolean bool = tg0Var.d;
        boolean z2 = tg0Var.e;
        boolean z3 = tg0Var.f;
        boolean z4 = tg0Var.g;
        boolean z5 = tg0Var.h;
        boolean z6 = tg0Var.i;
        boolean z7 = tg0Var.j;
        boolean z8 = tg0Var.k;
        boolean z9 = tg0Var.l;
        tg0Var.getClass();
        return new tg0(f3, z, f4, bool, z2, z3, z4, z5, z6, z7, z8, z9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg0)) {
            return false;
        }
        tg0 tg0Var = (tg0) obj;
        return Float.compare(this.a, tg0Var.a) == 0 && this.b == tg0Var.b && Float.compare(this.c, tg0Var.c) == 0 && x92.j(this.d, tg0Var.d) && this.e == tg0Var.e && this.f == tg0Var.f && this.g == tg0Var.g && this.h == tg0Var.h && this.i == tg0Var.i && this.j == tg0Var.j && this.k == tg0Var.k && this.l == tg0Var.l;
    }

    public final int hashCode() {
        int c = ge.c(this.c, yk2.c(Float.hashCode(this.a) * 31, 31, this.b), 31);
        Boolean bool = this.d;
        return Boolean.hashCode(this.l) + yk2.c(yk2.c(yk2.c(yk2.c(yk2.c(yk2.c(yk2.c((c + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControlsState(brightness=");
        sb.append(this.a);
        sb.append(", canWriteSettings=");
        sb.append(this.b);
        sb.append(", volume=");
        sb.append(this.c);
        sb.append(", torch=");
        sb.append(this.d);
        sb.append(", doNotDisturb=");
        yk2.p(sb, this.e, ", canSetDoNotDisturb=", this.f, ", silent=");
        yk2.p(sb, this.g, ", rotationLocked=", this.h, ", airplane=");
        yk2.p(sb, this.i, ", wifi=", this.j, ", bluetooth=");
        sb.append(this.k);
        sb.append(", vpn=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ tg0() {
        this(0.5f, false, 0.5f, null, false, false, false, false, false, false, false, false);
    }
}
