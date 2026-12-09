package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class t44 {
    public static final u44 a = new u44(x92.a, g70.y);

    public static final u44 a(mp mpVar, gy gyVar, ih1 ih1Var, int i) {
        if (mpVar.equals(x92.a) && x92.j(gyVar, g70.y)) {
            ih1Var.d0(-1073830487);
            ih1Var.q(false);
            return a;
        }
        ih1Var.d0(-1073779616);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && ih1Var.f(mpVar)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !ih1Var.f(gyVar)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object P = ih1Var.P();
        if (z3 || P == yb0.a) {
            P = new u44(mpVar, gyVar);
            ih1Var.m0(P);
        }
        u44 u44Var = (u44) P;
        ih1Var.q(false);
        return u44Var;
    }
}
