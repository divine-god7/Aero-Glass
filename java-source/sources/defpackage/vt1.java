package defpackage;

import android.view.ViewParent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vt1 implements uj3 {
    public int B;
    public n63 D;
    public boolean E;
    public boolean F;
    public boolean H;
    public tt1 o;
    public final rt1 p;
    public final n6 q;
    public pg1 r;
    public zf1 s;
    public boolean u;
    public float[] w;
    public boolean x;
    public long t = 9223372034707292159L;
    public final float[] v = c33.a();
    public tu0 y = n63.d();
    public pk2 z = pk2.o;
    public final d40 A = new d40();
    public long C = o15.b;
    public boolean G = true;
    public final e6 I = new e6(this, 9);

    public vt1(tt1 tt1Var, rt1 rt1Var, n6 n6Var, pg1 pg1Var, zf1 zf1Var) {
        this.o = tt1Var;
        this.p = rt1Var;
        this.q = n6Var;
        this.r = pg1Var;
        this.s = zf1Var;
    }

    public final float[] a() {
        float[] fArr = this.w;
        if (fArr == null) {
            fArr = c33.a();
            this.w = fArr;
        }
        if (this.F) {
            this.F = false;
            float[] b = b();
            if (this.G) {
                return b;
            }
            if (!e44.G(b, fArr)) {
                fArr[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArr[0])) {
            return null;
        }
        return fArr;
    }

    public final float[] b() {
        boolean z = this.E;
        float[] fArr = this.v;
        if (z) {
            tt1 tt1Var = this.o;
            long j = tt1Var.z;
            if ((9223372034707292159L & j) == 9205357640488583168L) {
                j = d7.v(x92.j0(this.t));
            }
            float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            xt1 xt1Var = tt1Var.a;
            float f = xt1Var.m;
            float f2 = xt1Var.n;
            float f3 = xt1Var.r;
            float f4 = xt1Var.s;
            float f5 = xt1Var.t;
            float f6 = xt1Var.k;
            float f7 = xt1Var.l;
            double d = f3 * 0.017453292519943295d;
            float sin = (float) Math.sin(d);
            float cos = (float) Math.cos(d);
            float f8 = -sin;
            float f9 = (f2 * cos) - (0.0f * sin);
            float f10 = (0.0f * cos) + (f2 * sin);
            double d2 = f4 * 0.017453292519943295d;
            float sin2 = (float) Math.sin(d2);
            float cos2 = (float) Math.cos(d2);
            float f11 = -sin2;
            float f12 = sin * sin2;
            float f13 = sin * cos2;
            float f14 = cos * sin2;
            float f15 = cos * cos2;
            float f16 = (f10 * sin2) + (f * cos2);
            float f17 = (f10 * cos2) + ((-f) * sin2);
            double d3 = f5 * 0.017453292519943295d;
            float sin3 = (float) Math.sin(d3);
            float cos3 = (float) Math.cos(d3);
            float f18 = -sin3;
            float f19 = (cos3 * f12) + (f18 * cos2);
            float f20 = ((f12 * sin3) + (cos2 * cos3)) * f6;
            float f21 = sin3 * cos * f6;
            float f22 = ((sin3 * f13) + (cos3 * f11)) * f6;
            float f23 = f19 * f7;
            float f24 = cos * cos3 * f7;
            float f25 = ((cos3 * f13) + (f18 * f11)) * f7;
            float f26 = f14 * 1.0f;
            float f27 = f8 * 1.0f;
            float f28 = f15 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f20;
                fArr[1] = f21;
                fArr[2] = f22;
                fArr[3] = 0.0f;
                fArr[4] = f23;
                fArr[5] = f24;
                fArr[6] = f25;
                fArr[7] = 0.0f;
                fArr[8] = f26;
                fArr[9] = f27;
                fArr[10] = f28;
                fArr[11] = 0.0f;
                float f29 = -intBitsToFloat;
                fArr[12] = ((f20 * f29) - (intBitsToFloat2 * f23)) + f16 + intBitsToFloat;
                fArr[13] = ((f21 * f29) - (intBitsToFloat2 * f24)) + f9 + intBitsToFloat2;
                fArr[14] = ((f29 * f22) - (intBitsToFloat2 * f25)) + f17;
                fArr[15] = 1.0f;
            }
            this.E = false;
            this.G = w70.N(fArr);
        }
        return fArr;
    }

    public final void c() {
        if (this.x || this.u) {
            return;
        }
        this.q.invalidate();
        f(true);
    }

    public final void d(long j) {
        boolean o = n6.o();
        n6 n6Var = this.q;
        if (o) {
            n6Var.O(-4.0f);
        }
        tt1 tt1Var = this.o;
        if (!t82.a(tt1Var.t, j)) {
            tt1Var.t = j;
            tt1Var.h(j, tt1Var.u);
        }
        ViewParent parent = n6Var.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(n6Var, n6Var);
        }
    }

    public final void e(long j) {
        if (b92.a(j, this.t)) {
            return;
        }
        if (n6.o()) {
            this.q.O(-4.0f);
        }
        this.t = j;
        c();
    }

    public final void f(boolean z) {
        if (z != this.x) {
            this.x = z;
            n6 n6Var = this.q;
            h83 h83Var = n6Var.O;
            boolean z2 = n6Var.Q;
            if (!z) {
                if (z2) {
                    return;
                }
                h83Var.k(this);
                h83 h83Var2 = n6Var.P;
                if (h83Var2 != null) {
                    h83Var2.k(this);
                    return;
                }
                return;
            }
            if (!z2) {
                h83Var.a(this);
                return;
            }
            h83 h83Var3 = n6Var.P;
            if (h83Var3 == null) {
                h83Var3 = new h83();
                n6Var.P = h83Var3;
            }
            h83Var3.a(this);
        }
    }

    public final void g() {
        n6.o();
        if (this.x) {
            if (!o15.a(this.C, o15.b) && !b92.a(this.o.u, this.t)) {
                tt1 tt1Var = this.o;
                float intBitsToFloat = Float.intBitsToFloat((int) (this.C >> 32)) * ((int) (this.t >> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (this.C & 4294967295L)) * ((int) (this.t & 4294967295L));
                tt1Var.g((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32));
            }
            this.o.e(this.y, this.z, this.t, this.I);
            f(false);
        }
    }
}
