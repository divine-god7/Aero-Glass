package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qd1 implements od1 {
    public final o8 a;
    public final p8 b;
    public final f44 c;
    public final vd1 d;
    public final e6 e;

    public qd1(o8 o8Var, p8 p8Var) {
        f44 f44Var = rd1.a;
        vd1 vd1Var = new vd1(rd1.b);
        new o63((byte) 18);
        this.a = o8Var;
        this.b = p8Var;
        this.c = f44Var;
        this.d = vd1Var;
        this.e = new e6(this, (byte) 5);
    }

    public final a45 a(x35 x35Var) {
        f44 f44Var = this.c;
        v4 v4Var = new v4(this, x35Var, (byte) 3);
        synchronized (((o63) f44Var.p)) {
            a45 a45Var = (a45) ((b13) f44Var.q).c(x35Var);
            if (a45Var != null) {
                if (a45Var.a()) {
                    return a45Var;
                }
            }
            try {
                a45 a45Var2 = (a45) v4Var.k(new v4(f44Var, x35Var, (byte) 16));
                synchronized (((o63) f44Var.p)) {
                    if (((b13) f44Var.q).c(x35Var) == null && a45Var2.a()) {
                        ((b13) f44Var.q).d(x35Var, a45Var2);
                    }
                }
                return a45Var2;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    public final a45 b(pd1 pd1Var, qe1 qe1Var, int i, int i2) {
        int i3 = this.b.o;
        return a(new x35(pd1Var, (i3 == 0 || i3 == Integer.MAX_VALUE) ? qe1Var : new qe1(b33.y(qe1Var.o + i3, 1, 1000)), i, i2, null));
    }
}
