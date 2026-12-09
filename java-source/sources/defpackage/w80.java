package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class w80 {
    public static final y80 a = new y80(x92.b, g70.B);

    public static final y80 a(pp ppVar, fy fyVar, ih1 ih1Var, int i) {
        if (ppVar.equals(x92.b) && fyVar.equals(g70.B)) {
            ih1Var.d0(-1446604504);
            ih1Var.q(false);
            return a;
        }
        ih1Var.d0(-1446550657);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && ih1Var.f(ppVar)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !ih1Var.f(fyVar)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object P = ih1Var.P();
        if (z3 || P == yb0.a) {
            P = new y80(ppVar, fyVar);
            ih1Var.m0(P);
        }
        y80 y80Var = (y80) P;
        ih1Var.q(false);
        return y80Var;
    }
}
