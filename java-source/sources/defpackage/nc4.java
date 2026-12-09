package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class nc4 implements vh1 {
    public static final nc4 a;
    private static final yb4 descriptor;

    static {
        nc4 nc4Var = new nc4();
        a = nc4Var;
        ps3 ps3Var = new ps3("com.google.firebase.sessions.SessionDetails", nc4Var, 4);
        ps3Var.k("sessionId", false);
        ps3Var.k("firstSessionId", false);
        ps3Var.k("sessionIndex", false);
        ps3Var.k("sessionStartTimestampUs", false);
        descriptor = ps3Var;
    }

    @Override // defpackage.vh1
    public final bd2[] a() {
        io4 io4Var = io4.a;
        return new bd2[]{io4Var, io4Var, z82.a, k03.a};
    }

    @Override // defpackage.bd2
    public final Object b(bo4 bo4Var) {
        yb4 yb4Var = descriptor;
        bo4 a2 = bo4Var.a(yb4Var);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(yb4Var);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.l(yb4Var, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.l(yb4Var, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.d(yb4Var, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new pc2(b);
                }
                j = a2.f(yb4Var, 3);
                i |= 8;
            }
        }
        a2.m(yb4Var);
        return new pc4(i, str, str2, i2, j);
    }

    @Override // defpackage.bd2
    public final yb4 c() {
        return descriptor;
    }

    @Override // defpackage.bd2
    public final void d(co4 co4Var, Object obj) {
        pc4 pc4Var = (pc4) obj;
        pc4Var.getClass();
        yb4 yb4Var = descriptor;
        co4 a2 = co4Var.a(yb4Var);
        String str = pc4Var.a;
        str.getClass();
        a2.b(yb4Var, 0);
        a2.j(str);
        String str2 = pc4Var.b;
        str2.getClass();
        a2.b(yb4Var, 1);
        a2.j(str2);
        int i = pc4Var.c;
        a2.b(yb4Var, 2);
        a2.c(i);
        a2.e(yb4Var, 3, pc4Var.d);
        a2.k(yb4Var);
    }
}
