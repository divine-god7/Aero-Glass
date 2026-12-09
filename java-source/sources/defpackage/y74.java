package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y74 extends f53 implements xk2, wa4 {
    public d84 C;
    public boolean D;

    @Override // defpackage.xk2
    public final int K(u03 u03Var, d33 d33Var, int i) {
        if (!this.D) {
            i = Integer.MAX_VALUE;
        }
        return d33Var.j0(i);
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        o35.x(j, this.D ? li3.o : li3.p);
        ar3 e = d33Var.e(od0.a(j, 0, this.D ? od0.h(j) : Integer.MAX_VALUE, 0, this.D ? Integer.MAX_VALUE : od0.g(j), 5));
        int i = e.o;
        int h = od0.h(j);
        if (i > h) {
            i = h;
        }
        int i2 = e.p;
        int g = od0.g(j);
        if (i2 > g) {
            i2 = g;
        }
        int i3 = e.p - i2;
        int i4 = e.o - i;
        if (!this.D) {
            i3 = i4;
        }
        d84 d84Var = this.C;
        qm3 qm3Var = d84Var.f;
        qm3 qm3Var2 = d84Var.a;
        qm3Var.i(i3);
        xi4 x = x92.x();
        bg1 e2 = x != null ? x.e() : null;
        xi4 I = x92.I(x);
        try {
            if (qm3Var2.h() > i3) {
                qm3Var2.i(i3);
            }
            x92.Z(x, I, e2);
            this.C.b.i(this.D ? i2 : i);
            this.C.c.i(this.D ? e.p : e.o);
            this.C.d.setValue(Boolean.FALSE);
            return k33Var.z0(i, i2, t31.o, new rq1((Object) this, i3, (Object) e, (byte) 3));
        } catch (Throwable th) {
            x92.Z(x, I, e2);
            throw th;
        }
    }

    @Override // defpackage.xk2
    public final int e0(u03 u03Var, d33 d33Var, int i) {
        if (this.D) {
            i = Integer.MAX_VALUE;
        }
        return d33Var.V(i);
    }

    @Override // defpackage.xk2
    public final int g(u03 u03Var, d33 d33Var, int i) {
        if (this.D) {
            i = Integer.MAX_VALUE;
        }
        return d33Var.g0(i);
    }

    @Override // defpackage.xk2
    public final int p(u03 u03Var, d33 d33Var, int i) {
        if (!this.D) {
            i = Integer.MAX_VALUE;
        }
        return d33Var.g(i);
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        ad2[] ad2VarArr = eb4.a;
        gb4 gb4Var = db4.m;
        ad2[] ad2VarArr2 = eb4.a;
        ad2 ad2Var = ad2VarArr2[6];
        Object obj = Boolean.TRUE;
        gb4Var.getClass();
        hb4Var.b(gb4Var, obj);
        final byte b = 0;
        final byte b2 = 1;
        p74 p74Var = new p74(new zf1(this) { // from class: x74
            public final /* synthetic */ y74 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                int h;
                byte b3 = b;
                y74 y74Var = this.p;
                switch (b3) {
                    case u42.s /* 0 */:
                        h = y74Var.C.a.h();
                        break;
                    default:
                        h = y74Var.C.f.h();
                        break;
                }
                return Float.valueOf(h);
            }
        }, new zf1(this) { // from class: x74
            public final /* synthetic */ y74 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                int h;
                byte b3 = b2;
                y74 y74Var = this.p;
                switch (b3) {
                    case u42.s /* 0 */:
                        h = y74Var.C.a.h();
                        break;
                    default:
                        h = y74Var.C.f.h();
                        break;
                }
                return Float.valueOf(h);
            }
        });
        if (this.D) {
            eb4.o(hb4Var, p74Var);
            return;
        }
        gb4 gb4Var2 = db4.u;
        ad2 ad2Var2 = ad2VarArr2[12];
        gb4Var2.getClass();
        hb4Var.b(gb4Var2, p74Var);
    }
}
