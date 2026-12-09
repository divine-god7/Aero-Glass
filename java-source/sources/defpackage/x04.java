package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x04 implements zf1 {
    public final xf1 o;
    public final zf1 p;
    public final xj4 q;
    public final o r;

    public x04(xf1 xf1Var, zf1 zf1Var) {
        boolean z;
        boolean z2;
        this.o = xf1Var;
        this.p = zf1Var;
        xj4 xj4Var = new xj4(new tf2((byte) 18));
        xj4Var.e();
        this.q = xj4Var;
        o oVar = new o(1, this, x04.class, "observeReporter", "observeReporter(Lkotlin/jvm/functions/Function0;)V", 0, (byte) 3);
        this.r = oVar;
        synchronized (xf1Var.c) {
            if (xf1Var.f) {
                z = true;
            } else {
                xf1Var.g.add(this);
                z = false;
            }
        }
        if (z) {
            a();
        }
        synchronized (xf1Var.c) {
            z2 = xf1Var.f;
        }
        if (z2) {
            return;
        }
        synchronized (xf1Var.c) {
            if (!xf1Var.f) {
                xf1Var.d++;
            }
        }
        az3 az3Var = new az3();
        xj4Var.d(zf1Var, oVar, new ic(az3Var, zf1Var, (byte) 13));
        if (az3Var.o) {
            d();
        }
    }

    @Override // defpackage.zf1
    public final Object a() {
        xj4 xj4Var = this.q;
        xj4Var.a();
        q3 q3Var = xj4Var.h;
        if (q3Var != null) {
            q3Var.a();
        }
        return t45.a;
    }

    public final void d() {
        boolean z;
        int i;
        this.q.b(this.p);
        xf1 xf1Var = this.o;
        synchronized (xf1Var.c) {
            z = xf1Var.f;
        }
        if (!z) {
            xf1 xf1Var2 = this.o;
            synchronized (xf1Var2.c) {
                if (!xf1Var2.f && (i = xf1Var2.d) > 0) {
                    int i2 = i - 1;
                    xf1Var2.d = i2;
                    if (!xf1Var2.e && i2 == 0) {
                        xf1Var2.e = true;
                        xf1Var2.a.execute(xf1Var2.h);
                    }
                }
            }
        }
        xj4 xj4Var = this.q;
        xj4Var.a();
        q3 q3Var = xj4Var.h;
        if (q3Var != null) {
            q3Var.a();
        }
    }
}
