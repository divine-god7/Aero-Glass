package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ei6 {
    public static final Object a = new Object();
    public static boolean b;
    public static int c;

    public static final vy3 a(zq3 zq3Var, int i, p15 p15Var, qv4 qv4Var, boolean z, int i2) {
        vy3 vy3Var;
        if (qv4Var != null) {
            p15Var.b.a(i);
            vy3Var = qv4Var.c(i);
        } else {
            vy3Var = vy3.e;
        }
        int d0 = zq3Var.d0(2.0f);
        float f = vy3Var.a;
        return vy3.b(vy3Var, z ? (i2 - f) - d0 : f, z ? i2 - f : d0 + f, 0.0f, 10);
    }
}
