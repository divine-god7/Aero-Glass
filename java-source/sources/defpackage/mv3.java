package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class mv3 implements vh1 {
    public static final mv3 a;
    private static final yb4 descriptor;

    static {
        mv3 mv3Var = new mv3();
        a = mv3Var;
        ps3 ps3Var = new ps3("com.google.firebase.sessions.ProcessData", mv3Var, 2);
        ps3Var.k("pid", false);
        ps3Var.k("uuid", false);
        descriptor = ps3Var;
    }

    @Override // defpackage.vh1
    public final bd2[] a() {
        return new bd2[]{z82.a, io4.a};
    }

    @Override // defpackage.bd2
    public final Object b(bo4 bo4Var) {
        yb4 yb4Var = descriptor;
        bo4 a2 = bo4Var.a(yb4Var);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(yb4Var);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.d(yb4Var, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new pc2(b);
                }
                str = a2.l(yb4Var, 1);
                i |= 2;
            }
        }
        a2.m(yb4Var);
        return new ov3(i, i2, str);
    }

    @Override // defpackage.bd2
    public final yb4 c() {
        return descriptor;
    }

    @Override // defpackage.bd2
    public final void d(co4 co4Var, Object obj) {
        ov3 ov3Var = (ov3) obj;
        ov3Var.getClass();
        yb4 yb4Var = descriptor;
        co4 a2 = co4Var.a(yb4Var);
        int i = ov3Var.a;
        a2.b(yb4Var, 0);
        a2.c(i);
        String str = ov3Var.b;
        str.getClass();
        a2.b(yb4Var, 1);
        a2.j(str);
        a2.k(yb4Var);
    }
}
