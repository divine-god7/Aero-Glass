package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class j55 extends f53 implements xk2 {
    public float C;
    public float D;

    @Override // defpackage.xk2
    public final int K(u03 u03Var, d33 d33Var, int i) {
        int j0 = d33Var.j0(i);
        int d0 = !Float.isNaN(this.D) ? u03Var.d0(this.D) : 0;
        return j0 < d0 ? d0 : j0;
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        int j2;
        int i;
        if (Float.isNaN(this.C) || od0.j(j) != 0) {
            j2 = od0.j(j);
        } else {
            int d0 = k33Var.d0(this.C);
            j2 = od0.h(j);
            if (d0 < 0) {
                d0 = 0;
            }
            if (d0 <= j2) {
                j2 = d0;
            }
        }
        int h = od0.h(j);
        if (Float.isNaN(this.D) || od0.i(j) != 0) {
            i = od0.i(j);
        } else {
            int d02 = k33Var.d0(this.D);
            i = od0.g(j);
            int i2 = d02 >= 0 ? d02 : 0;
            if (i2 <= i) {
                i = i2;
            }
        }
        ar3 e = d33Var.e(pd0.a(j2, h, i, od0.g(j)));
        return k33Var.z0(e.o, e.p, t31.o, new f6(e, (byte) 8));
    }

    @Override // defpackage.xk2
    public final int e0(u03 u03Var, d33 d33Var, int i) {
        int V = d33Var.V(i);
        int d0 = !Float.isNaN(this.C) ? u03Var.d0(this.C) : 0;
        return V < d0 ? d0 : V;
    }

    @Override // defpackage.xk2
    public final int g(u03 u03Var, d33 d33Var, int i) {
        int g0 = d33Var.g0(i);
        int d0 = !Float.isNaN(this.C) ? u03Var.d0(this.C) : 0;
        return g0 < d0 ? d0 : g0;
    }

    @Override // defpackage.xk2
    public final int p(u03 u03Var, d33 d33Var, int i) {
        int g = d33Var.g(i);
        int d0 = !Float.isNaN(this.D) ? u03Var.d0(this.D) : 0;
        return g < d0 ? d0 : g;
    }
}
