package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class m27 {
    public static final xn4 a(zf1 zf1Var, ih1 ih1Var, int i) {
        s00 s00Var = (s00) ih1Var.j(u00.a);
        pk2 pk2Var = (pk2) ih1Var.j(qc0.n);
        boolean d = ((((i & 896) ^ 384) > 256 && ih1Var.f(zf1Var)) || (i & 384) == 256) | ((((i & 14) ^ 6) > 4 && ih1Var.g(false)) || (i & 6) == 4) | ih1Var.d(pk2Var.ordinal()) | ih1Var.f(s00Var) | ((((i & 112) ^ 48) > 32 && ih1Var.g(true)) || (i & 48) == 32);
        Object P = ih1Var.P();
        if (d || P == yb0.a) {
            P = new xn4(zf1Var, pk2Var, s00Var);
            ih1Var.m0(P);
        }
        return (xn4) P;
    }
}
