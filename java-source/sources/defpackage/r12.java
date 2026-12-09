package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class r12 {
    public static final long i = x92.c(4286218384L);
    public final tm3 a = ux5.x(new b92(0));
    public final tm3 b = ux5.x(eb5.a);
    public final tm3 c = ux5.x(null);
    public final tm3 d = ux5.x(null);
    public final pm3 e = new pm3(0.5f);
    public final tm3 f = ux5.x(null);
    public final pm3 g = new pm3(1.0f);
    public final tm3 h = ux5.x(Boolean.FALSE);

    public final si1 a() {
        hr4 hr4Var;
        f95 d = d();
        if (d != null) {
            if (b() == null) {
                d = null;
            }
            if (d != null) {
                return d;
            }
        }
        fb5 fb5Var = (fb5) this.b.getValue();
        db5 db5Var = fb5Var instanceof db5 ? (db5) fb5Var : null;
        return new nr4((db5Var == null || (hr4Var = db5Var.b) == null) ? i : hr4Var.a());
    }

    public final qt2 b() {
        return (qt2) this.c.getValue();
    }

    public final long c() {
        f95 d = d();
        if (d != null) {
            return d.a();
        }
        return 0L;
    }

    public final f95 d() {
        return (f95) this.d.getValue();
    }

    public final void e(qt2 qt2Var) {
        this.c.setValue(qt2Var);
        if (qt2Var != null) {
            f95 d = d();
            lb5 lb5Var = qt2Var.d;
            if (d == null) {
                this.d.setValue(new f95(lb5Var));
            } else {
                d.a.setValue(lb5Var);
            }
            aa5 aa5Var = qt2Var.c;
            f95 d2 = d();
            if (d2 != null) {
                d2.c.setValue(new e6(aa5Var, (byte) 12));
            }
        }
        qt2 b = b();
        if (b != null) {
            aa5 aa5Var2 = b.c;
            f95 d3 = d();
            if (d3 != null) {
                ru3.v(aa5Var2.a(this.e.h()), d3.b);
            }
        }
    }
}
