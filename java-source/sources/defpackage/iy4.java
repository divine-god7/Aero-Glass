package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class iy4 implements vh1 {
    public static final iy4 a;
    private static final yb4 descriptor;

    static {
        iy4 iy4Var = new iy4();
        a = iy4Var;
        ps3 ps3Var = new ps3("com.google.firebase.sessions.Time", iy4Var, 3);
        ps3Var.k("ms", false);
        ps3Var.k("us", true);
        ps3Var.k("seconds", true);
        descriptor = ps3Var;
    }

    @Override // defpackage.vh1
    public final bd2[] a() {
        k03 k03Var = k03.a;
        return new bd2[]{k03Var, k03Var, k03Var};
    }

    @Override // defpackage.bd2
    public final Object b(bo4 bo4Var) {
        yb4 yb4Var = descriptor;
        bo4 a2 = bo4Var.a(yb4Var);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(yb4Var);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.f(yb4Var, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.f(yb4Var, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new pc2(b);
                }
                j3 = a2.f(yb4Var, 2);
                i |= 4;
            }
        }
        a2.m(yb4Var);
        return new ky4(i, j, j2, j3);
    }

    @Override // defpackage.bd2
    public final yb4 c() {
        return descriptor;
    }

    @Override // defpackage.bd2
    public final void d(co4 co4Var, Object obj) {
        ky4 ky4Var = (ky4) obj;
        ky4Var.getClass();
        yb4 yb4Var = descriptor;
        co4 a2 = co4Var.a(yb4Var);
        long j = ky4Var.a;
        long j2 = ky4Var.c;
        long j3 = ky4Var.b;
        a2.e(yb4Var, 0, j);
        if (a2.l(yb4Var) || j3 != j * 1000) {
            a2.e(yb4Var, 1, j3);
        }
        if (a2.l(yb4Var) || j2 != j / 1000) {
            a2.e(yb4Var, 2, j2);
        }
        a2.k(yb4Var);
    }
}
