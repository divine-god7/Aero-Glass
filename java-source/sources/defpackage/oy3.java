package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class oy3 implements xo {
    public final r73 o = new r73();
    public final h83 p = new h83();
    public final Object q;

    public oy3(Object obj) {
        this.q = obj;
    }

    public final void a(h45 h45Var, wz3 wz3Var) {
        Exception exc;
        r73 r73Var = this.o;
        int i = r73Var.b;
        h83 h83Var = new h83();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            h83 h83Var2 = this.p;
            if (i2 >= i) {
                if (i3 != h83Var2.b) {
                    cc0.a("Applier operation size mismatch");
                }
                h83Var2.d();
                r73Var.b = 0;
                h45Var.g();
                return;
            }
            int i4 = i2 + 1;
            try {
                try {
                    switch (r73Var.b(i2)) {
                        case u42.s /* 0 */:
                            h45Var.m();
                            i2 = i4;
                        case 1:
                            int i5 = i3 + 1;
                            h45Var.c(h83Var2.g(i3));
                            i3 = i5;
                            i2 = i4;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            int i6 = i2 + 2;
                            i2 += 3;
                            h45Var.j(r73Var.b(i4), r73Var.b(i6));
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            int i7 = i2 + 2;
                            try {
                                int i8 = i2 + 3;
                                try {
                                    i2 += 4;
                                    h45Var.h(r73Var.b(i4), r73Var.b(i7), r73Var.b(i8));
                                } catch (Exception e) {
                                    exc = e;
                                    i2 = i8;
                                    break;
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                i2 = i7;
                                break;
                            }
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            h45Var.a();
                            i2 = i4;
                        case 5:
                            i2 += 2;
                            int i9 = i3 + 1;
                            h45Var.b(r73Var.b(i4), h83Var2.g(i3));
                            i3 = i9;
                        case 6:
                            i2 += 2;
                            try {
                                r73Var.b(i4);
                                int i10 = i3 + 1;
                                i3 = i10;
                            } catch (Exception e3) {
                                exc = e3;
                                break;
                            }
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            int i11 = i3 + 1;
                            Object g = h83Var2.g(i3);
                            g.getClass();
                            o35.l(2, g);
                            i3 += 2;
                            h45Var.l((pg1) g, h83Var2.g(i11));
                            i2 = i4;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            Object obj = h45Var.q;
                            if (obj instanceof ib0) {
                                ib0 ib0Var = (ib0) obj;
                                if (wz3Var.f.j(ib0Var)) {
                                    ib0Var.c();
                                }
                            }
                            h83Var.a(obj);
                            h45Var.e();
                            i2 = i4;
                        default:
                            i2 = i4;
                    }
                } catch (Throwable th) {
                    h45Var.g();
                    throw th;
                }
            } catch (Exception e4) {
                exc = e4;
                i2 = i4;
            }
            exc = e3;
            throw new kb0(h83Var2, h83Var, r73Var, i2 - 1, exc);
        }
    }

    @Override // defpackage.xo
    public final void b(int i, Object obj) {
        r73 r73Var = this.o;
        r73Var.a(5);
        r73Var.a(i);
        this.p.a(obj);
    }

    @Override // defpackage.xo
    public final void c(Object obj) {
        this.o.a(1);
        this.p.a(obj);
    }

    @Override // defpackage.xo
    public final void e() {
        this.o.a(8);
    }

    @Override // defpackage.xo
    public final void f(int i, Object obj) {
        r73 r73Var = this.o;
        r73Var.a(6);
        r73Var.a(i);
        this.p.a(obj);
    }

    @Override // defpackage.xo
    public final void h(int i, int i2, int i3) {
        r73 r73Var = this.o;
        r73Var.a(3);
        r73Var.a(i);
        r73Var.a(i2);
        r73Var.a(i3);
    }

    @Override // defpackage.xo
    public final Object i() {
        return this.q;
    }

    @Override // defpackage.xo
    public final void j(int i, int i2) {
        r73 r73Var = this.o;
        r73Var.a(2);
        r73Var.a(i);
        r73Var.a(i2);
    }

    @Override // defpackage.xo
    public final void l(pg1 pg1Var, Object obj) {
        this.o.a(7);
        h83 h83Var = this.p;
        h83Var.a(pg1Var);
        h83Var.a(obj);
    }

    @Override // defpackage.xo
    public final void m() {
        this.o.a(0);
    }
}
