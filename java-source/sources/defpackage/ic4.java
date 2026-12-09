package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ic4 implements vh1 {
    public static final ic4 a;
    private static final yb4 descriptor;

    static {
        ic4 ic4Var = new ic4();
        a = ic4Var;
        ps3 ps3Var = new ps3("com.google.firebase.sessions.SessionData", ic4Var, 3);
        ps3Var.k("sessionDetails", false);
        ps3Var.k("backgroundTime", true);
        ps3Var.k("processDataMap", true);
        descriptor = ps3Var;
    }

    @Override // defpackage.vh1
    public final bd2[] a() {
        return new bd2[]{nc4.a, lp6.a(iy4.a), lp6.a((bd2) kc4.d[2].getValue())};
    }

    @Override // defpackage.bd2
    public final Object b(bo4 bo4Var) {
        yb4 yb4Var = descriptor;
        bo4 a2 = bo4Var.a(yb4Var);
        yl2[] yl2VarArr = kc4.d;
        pc4 pc4Var = null;
        boolean z = true;
        int i = 0;
        ky4 ky4Var = null;
        Map map = null;
        while (z) {
            int b = a2.b(yb4Var);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                pc4Var = (pc4) a2.i(yb4Var, 0, nc4.a, pc4Var);
                i |= 1;
            } else if (b == 1) {
                ky4Var = (ky4) a2.h(yb4Var, 1, iy4.a, ky4Var);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new pc2(b);
                }
                map = (Map) a2.h(yb4Var, 2, (bd2) yl2VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.m(yb4Var);
        return new kc4(i, pc4Var, ky4Var, map);
    }

    @Override // defpackage.bd2
    public final yb4 c() {
        return descriptor;
    }

    @Override // defpackage.bd2
    public final void d(co4 co4Var, Object obj) {
        kc4 kc4Var = (kc4) obj;
        kc4Var.getClass();
        yb4 yb4Var = descriptor;
        co4 a2 = co4Var.a(yb4Var);
        yl2[] yl2VarArr = kc4.d;
        nc4 nc4Var = nc4.a;
        pc4 pc4Var = kc4Var.a;
        Map map = kc4Var.c;
        ky4 ky4Var = kc4Var.b;
        a2.h(yb4Var, 0, nc4Var, pc4Var);
        if (a2.l(yb4Var) || ky4Var != null) {
            a2.g(yb4Var, 1, iy4.a, ky4Var);
        }
        if (a2.l(yb4Var) || map != null) {
            a2.g(yb4Var, 2, (bd2) yl2VarArr[2].getValue(), map);
        }
        a2.k(yb4Var);
    }
}
