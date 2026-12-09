package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class zi6 {
    public static final Object a = new Object();
    public static volatile nt1 b;
    public static volatile nt1 c;

    public static final wv4 a(ih1 ih1Var) {
        od1 od1Var = (od1) ih1Var.j(qc0.k);
        tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
        pk2 pk2Var = (pk2) ih1Var.j(qc0.n);
        boolean f = ih1Var.f(od1Var) | ih1Var.f(tu0Var) | ih1Var.d(pk2Var.ordinal()) | ih1Var.d(8);
        Object P = ih1Var.P();
        if (f || P == yb0.a) {
            P = new wv4(od1Var, tu0Var, pk2Var);
            ih1Var.m0(P);
        }
        return (wv4) P;
    }
}
