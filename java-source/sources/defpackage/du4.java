package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class du4 {
    public static final String a = so4.n();

    public static long a(iw4 iw4Var, tu0 tu0Var, od1 od1Var) {
        ca b = b(iw4Var, tu0Var, od1Var, 1, false);
        return (ok4.c(b.a.a()) << 32) | (ok4.c(b.f) & 4294967295L);
    }

    public static final ca b(iw4 iw4Var, tu0 tu0Var, od1 od1Var, int i, boolean z) {
        String A0 = v70.A0(b33.g0(0, i), "\n", null, null, new c84((byte) 20), 30);
        s31 s31Var = s31.o;
        return new ca(new ga(A0, iw4Var, s31Var, s31Var, od1Var, tu0Var, z), i, 1, pd0.b(0, 0, 0, 0, 15));
    }
}
