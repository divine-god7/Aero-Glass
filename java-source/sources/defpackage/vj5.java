package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vj5 {
    public static final vj5 n;
    public final cu1 a;
    public final s52 b;
    public final s52 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final a01 g;
    public final int h;
    public final boolean i;
    public final int j;
    public final boolean k;
    public final s52 l;
    public final boolean m;

    static {
        cu1 cu1Var = new cu1(4, 6);
        gi4 gi4Var = gi4.p;
        n = new vj5(cu1Var, o35.U(new mi5(0L, gi4Var)), gi4Var, false, false, null, 0, false, 0, false, null, false, 8176);
    }

    public vj5(cu1 cu1Var, s52 s52Var, s52 s52Var2, boolean z, boolean z2, a01 a01Var, int i, boolean z3, int i2, boolean z4, s52 s52Var3, boolean z5, int i3) {
        boolean z6 = (i3 & 8) == 0;
        z = (i3 & 16) != 0 ? false : z;
        boolean z7 = (i3 & 32) != 0 ? true : z2;
        a01 a01Var2 = (i3 & 64) != 0 ? null : a01Var;
        int i4 = (i3 & 128) != 0 ? 4 : i;
        boolean z8 = (i3 & 256) != 0 ? false : z3;
        int i5 = (i3 & 512) != 0 ? 0 : i2;
        boolean z9 = (i3 & 1024) == 0 ? z4 : true;
        s52 s52Var4 = (i3 & 2048) != 0 ? gi4.p : s52Var3;
        boolean z10 = (i3 & 4096) == 0 ? z5 : false;
        cu1Var.getClass();
        s52Var.getClass();
        s52Var2.getClass();
        s52Var4.getClass();
        this.a = cu1Var;
        this.b = s52Var;
        this.c = s52Var2;
        this.d = z6;
        this.e = z;
        this.f = z7;
        this.g = a01Var2;
        this.h = i4;
        this.i = z8;
        this.j = i5;
        this.k = z9;
        this.l = s52Var4;
        this.m = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vj5)) {
            return false;
        }
        vj5 vj5Var = (vj5) obj;
        return x92.j(this.a, vj5Var.a) && x92.j(this.b, vj5Var.b) && x92.j(this.c, vj5Var.c) && this.d == vj5Var.d && this.e == vj5Var.e && this.f == vj5Var.f && x92.j(this.g, vj5Var.g) && this.h == vj5Var.h && this.i == vj5Var.i && this.j == vj5Var.j && this.k == vj5Var.k && this.l.equals(vj5Var.l) && this.m == vj5Var.m;
    }

    public final int hashCode() {
        int c = yk2.c(yk2.c(yk2.c((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d), 31, this.e), 31, this.f);
        a01 a01Var = this.g;
        return Boolean.hashCode(this.m) + ((this.l.hashCode() + yk2.c(ru3.c(this.j, yk2.c(ru3.c(this.h, (c + (a01Var == null ? 0 : a01Var.hashCode())) * 31, 31), 31, this.i), 31), 31, this.k)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkspaceState(grid=");
        sb.append(this.a);
        sb.append(", pages=");
        sb.append(this.b);
        sb.append(", dock=");
        sb.append(this.c);
        sb.append(", loading=");
        sb.append(this.d);
        sb.append(", locked=");
        yk2.p(sb, this.e, ", magnify=", this.f, ", drag=");
        sb.append(this.g);
        sb.append(", dockCapacity=");
        sb.append(this.h);
        sb.append(", counts=");
        sb.append(this.i);
        sb.append(", defaultPage=");
        sb.append(this.j);
        sb.append(", widgetGlass=");
        sb.append(this.k);
        sb.append(", today=");
        sb.append(this.l);
        sb.append(", missingFeatures=");
        return yk2.g(sb, this.m, ")");
    }
}
