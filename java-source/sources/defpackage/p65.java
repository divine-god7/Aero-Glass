package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class p65 extends n65 {
    public final float A;
    public final float B;
    public final String o;
    public final List p;
    public final int q;
    public final w00 r;
    public final float s;
    public final w00 t;
    public final float u;
    public final float v;
    public final int w;
    public final int x;
    public final float y;
    public final float z;

    public p65(String str, List list, int i, w00 w00Var, float f, w00 w00Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.o = str;
        this.p = list;
        this.q = i;
        this.r = w00Var;
        this.s = f;
        this.t = w00Var2;
        this.u = f2;
        this.v = f3;
        this.w = i2;
        this.x = i3;
        this.y = f4;
        this.z = f5;
        this.A = f6;
        this.B = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p65.class != obj.getClass()) {
            return false;
        }
        p65 p65Var = (p65) obj;
        return this.o.equals(p65Var.o) && x92.j(this.r, p65Var.r) && this.s == p65Var.s && x92.j(this.t, p65Var.t) && this.u == p65Var.u && this.v == p65Var.v && this.w == p65Var.w && this.x == p65Var.x && this.y == p65Var.y && this.z == p65Var.z && this.A == p65Var.A && this.B == p65Var.B && this.q == p65Var.q && x92.j(this.p, p65Var.p);
    }

    public final int hashCode() {
        int e = yk2.e(this.p, this.o.hashCode() * 31, 31);
        w00 w00Var = this.r;
        int c = ge.c(this.s, (e + (w00Var != null ? w00Var.hashCode() : 0)) * 31, 31);
        w00 w00Var2 = this.t;
        return Integer.hashCode(this.q) + ge.c(this.B, ge.c(this.A, ge.c(this.z, ge.c(this.y, ru3.c(this.x, ru3.c(this.w, ge.c(this.v, ge.c(this.u, (c + (w00Var2 != null ? w00Var2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
