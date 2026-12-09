package defpackage;

import android.os.Handler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class bj6 {
    public static final Object a = new Object();
    public static Thread b;
    public static volatile Handler c;

    public static void a(h01 h01Var, qv4 qv4Var, long j, float f, int i) {
        long j2;
        pv4 pv4Var = qv4Var.a;
        long j3 = b80.l;
        float f2 = (i & 8) != 0 ? Float.NaN : f;
        kk4 kk4Var = pv4Var.b.a;
        mf4 mf4Var = kk4Var.n;
        yt4 yt4Var = kk4Var.m;
        ux5 ux5Var = kk4Var.o;
        sk L = h01Var.L();
        long t = L.t();
        L.i().o();
        try {
            m04 m04Var = (m04) L.o;
            m04Var.s(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            if (!qv4Var.d() || pv4Var.f == 3) {
                j2 = j3;
            } else {
                long j4 = qv4Var.c;
                j2 = j3;
                m04Var.e(0.0f, 0.0f, (int) (j4 >> 32), (int) (j4 & 4294967295L), 1);
            }
            iw4 iw4Var = pv4Var.b;
            w00 j5 = iw4Var.a.a.j();
            if (j5 == null || j2 != 16) {
                qv4Var.b.i(h01Var.L().i(), rh6.b(f2, j2 != 16 ? j2 : iw4Var.b()), mf4Var, yt4Var, ux5Var);
            } else {
                r63 r63Var = qv4Var.b;
                b40 i2 = h01Var.L().i();
                if (Float.isNaN(f2)) {
                    f2 = iw4Var.a.a.l();
                }
                float f3 = f2;
                r63Var.getClass();
                zl6.c(r63Var, i2, j5, f3, mf4Var, yt4Var, ux5Var);
            }
            ru3.w(L, t);
        } catch (Throwable th) {
            ru3.w(L, t);
            throw th;
        }
    }
}
