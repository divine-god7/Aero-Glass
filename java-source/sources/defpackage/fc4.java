package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fc4 implements vh1 {
    public static final fc4 a;
    private static final yb4 descriptor;

    static {
        fc4 fc4Var = new fc4();
        a = fc4Var;
        ps3 ps3Var = new ps3("com.google.firebase.sessions.settings.SessionConfigs", fc4Var, 5);
        ps3Var.k("sessionsEnabled", false);
        ps3Var.k("sessionSamplingRate", false);
        ps3Var.k("sessionTimeoutSeconds", false);
        ps3Var.k("cacheDurationSeconds", false);
        ps3Var.k("cacheUpdatedTimeSeconds", false);
        descriptor = ps3Var;
    }

    @Override // defpackage.vh1
    public final bd2[] a() {
        bd2 a2 = lp6.a(vy.a);
        bd2 a3 = lp6.a(by0.a);
        z82 z82Var = z82.a;
        return new bd2[]{a2, a3, lp6.a(z82Var), lp6.a(z82Var), lp6.a(k03.a)};
    }

    @Override // defpackage.bd2
    public final Object b(bo4 bo4Var) {
        yb4 yb4Var = descriptor;
        bo4 a2 = bo4Var.a(yb4Var);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(yb4Var);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.h(yb4Var, 0, vy.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.h(yb4Var, 1, by0.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.h(yb4Var, 2, z82.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.h(yb4Var, 3, z82.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new pc2(b);
                }
                l = (Long) a2.h(yb4Var, 4, k03.a, l);
                i |= 16;
            }
        }
        a2.m(yb4Var);
        return new hc4(i, bool, d, num, num2, l);
    }

    @Override // defpackage.bd2
    public final yb4 c() {
        return descriptor;
    }

    @Override // defpackage.bd2
    public final void d(co4 co4Var, Object obj) {
        hc4 hc4Var = (hc4) obj;
        hc4Var.getClass();
        yb4 yb4Var = descriptor;
        co4 a2 = co4Var.a(yb4Var);
        a2.g(yb4Var, 0, vy.a, hc4Var.a);
        a2.g(yb4Var, 1, by0.a, hc4Var.b);
        z82 z82Var = z82.a;
        a2.g(yb4Var, 2, z82Var, hc4Var.c);
        a2.g(yb4Var, 3, z82Var, hc4Var.d);
        a2.g(yb4Var, 4, k03.a, hc4Var.e);
        a2.k(yb4Var);
    }
}
