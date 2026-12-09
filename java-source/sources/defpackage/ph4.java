package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ph4 {
    public static final lm4 a = or4.c0(0.0f, 0.0f, null, 7);

    public static final hn4 a(long j, m35 m35Var, String str, ih1 ih1Var, int i) {
        fg fgVar = m35Var;
        if ((i & 2) != 0) {
            fgVar = a;
        }
        fg fgVar2 = fgVar;
        boolean f = ih1Var.f(b80.e(j));
        Object P = ih1Var.P();
        if (f || P == yb0.a) {
            n35 n35Var = new n35(ue.t, new ye(b80.e(j), (byte) 2));
            ih1Var.m0(n35Var);
            P = n35Var;
        }
        return te.c(new b80(j), (n35) P, fgVar2, null, str, ih1Var, 24576, 8);
    }
}
