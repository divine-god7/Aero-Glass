package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gy4 {
    public final boolean a;
    public final s52 b;
    public final s52 c;
    public final int d;
    public final pg1 e;

    public gy4(boolean z, s52 s52Var, s52 s52Var2, int i, pg1 pg1Var) {
        s52Var.getClass();
        s52Var2.getClass();
        pg1Var.getClass();
        this.a = z;
        this.b = s52Var;
        this.c = s52Var2;
        this.d = i;
        this.e = pg1Var;
    }

    public final List a(int i, int i2, p12 p12Var, ih1 ih1Var) {
        s52 s52Var;
        dr3 dr3Var;
        ih1Var.d0(-1737188920);
        if (this.a) {
            ih1Var.q(false);
            return s31.o;
        }
        mi5 mi5Var = (mi5) v70.x0(i, this.b);
        p12 p12Var2 = (mi5Var == null || (s52Var = mi5Var.b) == null || (dr3Var = (dr3) v70.x0(i2 + (-1), s52Var)) == null) ? null : dr3Var.a;
        boolean g = w55.g(p12Var);
        List c = ng5.c(p12Var, aq4.e(new mz1(i, i2), (p12Var instanceof md1) || g, (p12Var2 == null || w55.g(p12Var2)) ? false : true, this.c.size() < this.d && !g), p12Var2, this.e, ih1Var, 0);
        ih1Var.q(false);
        return c;
    }
}
