package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ea5 {
    public final d20 a;
    public final boolean b;
    public final z95 c;
    public final boolean d;
    public final ra5 e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public ea5(d20 d20Var, boolean z, z95 z95Var, boolean z2, ra5 ra5Var, boolean z3, boolean z4, boolean z5) {
        ra5Var.getClass();
        this.a = d20Var;
        this.b = z;
        this.c = z95Var;
        this.d = z2;
        this.e = ra5Var;
        this.f = z3;
        this.g = z4;
        this.h = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ea5)) {
            return false;
        }
        ea5 ea5Var = (ea5) obj;
        return this.a == ea5Var.a && this.b == ea5Var.b && this.c == ea5Var.c && this.d == ea5Var.d && this.e == ea5Var.e && this.f == ea5Var.f && this.g == ea5Var.g && this.h == ea5Var.h;
    }

    public final int hashCode() {
        d20 d20Var = this.a;
        int c = yk2.c((d20Var == null ? 0 : d20Var.hashCode()) * 31, 31, this.b);
        z95 z95Var = this.c;
        return Boolean.hashCode(this.h) + yk2.c(yk2.c((this.e.hashCode() + yk2.c((c + (z95Var != null ? z95Var.hashCode() : 0)) * 31, 31, this.d)) * 31, 31, this.f), 31, this.g);
    }

    public final String toString() {
        return "WallpaperPickerState(current=" + this.a + ", applying=" + this.b + ", failure=" + this.c + ", dimInDark=" + this.d + ", shuffle=" + this.e + ", depthEffect=" + this.f + ", depthStopped=" + this.g + ", effects=" + this.h + ")";
    }
}
