package defpackage;

import android.graphics.Paint;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d40 implements h01 {
    public final c40 o;
    public final sk p;
    public aa q;
    public aa r;

    public d40() {
        wu0 wu0Var = ux5.c;
        c40 c40Var = new c40();
        c40Var.a = wu0Var;
        c40Var.b = pk2.o;
        c40Var.c = o31.a;
        c40Var.d = 0L;
        this.o = c40Var;
        sk skVar = new sk();
        skVar.q = this;
        skVar.o = new m04((Object) skVar, (byte) 6);
        this.p = skVar;
    }

    public static aa a(d40 d40Var, long j, ux5 ux5Var, float f, int i) {
        aa e = d40Var.e(ux5Var);
        Paint paint = e.a;
        if (f != 1.0f) {
            j = b80.b(b80.c(j) * f, j);
        }
        long a = kl5.a.a(paint);
        int i2 = b80.m;
        if (!g45.a(a, j)) {
            e.e(j);
        }
        if (e.c != null) {
            e.i(null);
        }
        if (!x92.j(e.d, null)) {
            e.f(null);
        }
        if (e.b != i) {
            e.d(i);
        }
        if (paint.isFilterBitmap()) {
            return e;
        }
        e.g(1);
        return e;
    }

    @Override // defpackage.h01
    public final void B(rx3 rx3Var, long j, long j2, ux5 ux5Var) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.o.c.k(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i2), c(rx3Var, ux5Var, 1.0f, null, 3, 1));
    }

    @Override // defpackage.h01
    public final void C(long j, long j2, long j3, float f, int i, ia iaVar) {
        b40 b40Var = this.o.c;
        aa aaVar = this.r;
        if (aaVar == null) {
            aaVar = x92.g();
            aaVar.m(1);
            this.r = aaVar;
        }
        Paint paint = aaVar.a;
        long a = kl5.a.a(paint);
        int i2 = b80.m;
        if (!g45.a(a, j)) {
            aaVar.e(j);
        }
        if (aaVar.c != null) {
            aaVar.i(null);
        }
        if (!x92.j(aaVar.d, null)) {
            aaVar.f(null);
        }
        if (aaVar.b != 3) {
            aaVar.d(3);
        }
        if (paint.getStrokeWidth() != f) {
            aaVar.l(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (aaVar.a() != i) {
            aaVar.j(i);
        }
        if (aaVar.b() != 0) {
            aaVar.k(0);
        }
        if (!x92.j(aaVar.e, iaVar)) {
            aaVar.h(iaVar);
        }
        if (!paint.isFilterBitmap()) {
            aaVar.g(1);
        }
        b40Var.p(j2, j3, aaVar);
    }

    @Override // defpackage.h01
    public final void C0(long j, long j2, long j3, float f, ux5 ux5Var, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.o.c.s(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3), a(this, j, ux5Var, f, i));
    }

    @Override // defpackage.h01
    public final void D0(z8 z8Var, float f, d80 d80Var) {
        this.o.c.a(z8Var, c(null, b81.k, f, d80Var, 3, 1));
    }

    @Override // defpackage.h01
    public final void E0(w00 w00Var, long j, long j2, float f, int i, float f2) {
        b40 b40Var = this.o.c;
        aa aaVar = this.r;
        if (aaVar == null) {
            aaVar = x92.g();
            aaVar.m(1);
            this.r = aaVar;
        }
        Paint paint = aaVar.a;
        w00Var.a(f2, d(), aaVar);
        if (!x92.j(aaVar.d, null)) {
            aaVar.f(null);
        }
        if (aaVar.b != 3) {
            aaVar.d(3);
        }
        if (paint.getStrokeWidth() != f) {
            aaVar.l(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (aaVar.a() != i) {
            aaVar.j(i);
        }
        if (aaVar.b() != 0) {
            aaVar.k(0);
        }
        if (!x92.j(aaVar.e, null)) {
            aaVar.h(null);
        }
        if (!paint.isFilterBitmap()) {
            aaVar.g(1);
        }
        b40Var.p(j, j2, aaVar);
    }

    @Override // defpackage.h01
    public final void H(long j, long j2, long j3, long j4, ux5 ux5Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.o.c.m(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), a(this, j, ux5Var, 1.0f, 3));
    }

    @Override // defpackage.h01
    public final void I0(bs2 bs2Var, long j, long j2, ux5 ux5Var) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.o.c.f(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), 0.0f, 90.0f, false, c(bs2Var, ux5Var, 1.0f, null, 3, 1));
    }

    @Override // defpackage.h01
    public final sk L() {
        return this.p;
    }

    @Override // defpackage.h01
    public final void R(w00 w00Var, float f, long j, float f2) {
        this.o.c.d(f, j, c(w00Var, b81.k, f2, null, 3, 1));
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.o.a.b();
    }

    @Override // defpackage.h01
    public final void b0(w00 w00Var, long j, long j2, float f, ux5 ux5Var, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        this.o.c.s(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i3), c(w00Var, ux5Var, f, null, i, 1));
    }

    public final aa c(w00 w00Var, ux5 ux5Var, float f, d80 d80Var, int i, int i2) {
        aa e = e(ux5Var);
        Paint paint = e.a;
        if (w00Var != null) {
            w00Var.a(f, d(), e);
        } else {
            if (e.c != null) {
                e.i(null);
            }
            long a = kl5.a.a(paint);
            long j = b80.b;
            if (!g45.a(a, j)) {
                e.e(j);
            }
            if (paint.getAlpha() / 255.0f != f) {
                e.c(f);
            }
        }
        if (!x92.j(e.d, d80Var)) {
            e.f(d80Var);
        }
        if (e.b != i) {
            e.d(i);
        }
        if (paint.isFilterBitmap() == i2) {
            return e;
        }
        e.g(i2);
        return e;
    }

    @Override // defpackage.h01
    public final void c0(w00 w00Var, long j, long j2, long j3, float f, ux5 ux5Var) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.o.c.m(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), c(w00Var, ux5Var, f, null, 3, 1));
    }

    public final aa e(ux5 ux5Var) {
        if (x92.j(ux5Var, b81.k)) {
            aa aaVar = this.q;
            if (aaVar != null) {
                return aaVar;
            }
            aa g = x92.g();
            g.m(0);
            this.q = g;
            return g;
        }
        if (!(ux5Var instanceof to4)) {
            kp.r();
            return null;
        }
        aa aaVar2 = this.r;
        if (aaVar2 == null) {
            aaVar2 = x92.g();
            aaVar2.m(1);
            this.r = aaVar2;
        }
        Paint paint = aaVar2.a;
        float strokeWidth = paint.getStrokeWidth();
        to4 to4Var = (to4) ux5Var;
        float f = to4Var.k;
        if (strokeWidth != f) {
            aaVar2.l(f);
        }
        int a = aaVar2.a();
        int i = to4Var.m;
        if (a != i) {
            aaVar2.j(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = to4Var.l;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        int b = aaVar2.b();
        int i2 = to4Var.n;
        if (b != i2) {
            aaVar2.k(i2);
        }
        if (!x92.j(aaVar2.e, null)) {
            aaVar2.h(null);
        }
        return aaVar2;
    }

    @Override // defpackage.h01
    public final void f(z8 z8Var, long j, long j2, long j3, long j4, float f, d80 d80Var, int i) {
        this.o.c.j(z8Var, j, j2, j3, j4, c(null, b81.k, f, d80Var, 3, i));
    }

    @Override // defpackage.h01
    public final void f0(ha haVar, w00 w00Var, float f, ux5 ux5Var, int i) {
        this.o.c.i(haVar, c(w00Var, ux5Var, f, null, i, 1));
    }

    @Override // defpackage.h01
    public final pk2 getLayoutDirection() {
        return this.o.b;
    }

    @Override // defpackage.h01
    public final void h0(ha haVar, long j, float f, ux5 ux5Var) {
        this.o.c.i(haVar, a(this, j, ux5Var, f, 3));
    }

    @Override // defpackage.h01
    public final void k0(long j, float f, long j2, float f2, ux5 ux5Var) {
        this.o.c.d(f, j2, a(this, j, ux5Var, f2, 3));
    }

    @Override // defpackage.h01
    public final void m(long j, long j2, long j3, float f, ux5 ux5Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.o.c.k(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i2), a(this, j, ux5Var, f, 3));
    }

    @Override // defpackage.h01
    public final void m0(long j, float f, float f2, boolean z, long j2, long j3, ux5 ux5Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.o.c.f(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, z, a(this, j, ux5Var, 1.0f, 3));
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.o.a.n();
    }
}
