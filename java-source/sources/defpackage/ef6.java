package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ef6 {
    public static long a(int i) {
        return i * (-1);
    }

    public static final d84 b(ih1 ih1Var) {
        Object[] objArr = new Object[0];
        boolean d = ih1Var.d(0);
        Object P = ih1Var.P();
        if (d || P == yb0.a) {
            P = new sr3((byte) 3);
            ih1Var.m0(P);
        }
        return (d84) ux5.E(objArr, d84.k, (zf1) P, ih1Var, 0);
    }

    public static g53 c(g53 g53Var, d84 d84Var, boolean z) {
        li3 li3Var = li3.o;
        li3 li3Var2 = z ? li3Var : li3.p;
        u73 u73Var = d84Var.e;
        d53 d53Var = d53.a;
        return g53Var.f(li3Var2 == li3Var ? d7.g(d53Var, g22.c) : d7.g(d53Var, g22.b)).f(new e84(null, null, u73Var, li3Var2, null, d84Var, true, true)).f(new r84(d84Var, z));
    }
}
