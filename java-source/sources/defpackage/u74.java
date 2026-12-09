package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u74 extends f53 implements g01, ss1 {
    public jk2 C;
    public float D;
    public float E;
    public float F;
    public tt1 G;
    public float H;
    public long I;

    @Override // defpackage.f53
    public final void X0() {
        tt1 tt1Var = this.G;
        if (tt1Var != null) {
            x92.V(this).a(tt1Var);
        }
        this.G = null;
        this.H = Float.NaN;
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        d40 d40Var = il2Var.o;
        il2Var.a();
        final tt1 tt1Var = (tt1) this.C.a.getValue();
        if (tt1Var != null && Build.VERSION.SDK_INT >= 31 && Float.intBitsToFloat((int) (d40Var.d() & 4294967295L)) > 0.0f) {
            tt1 tt1Var2 = this.G;
            if (tt1Var2 == null) {
                tt1Var2 = x92.V(this).b();
                xt1 xt1Var = tt1Var2.a;
                if (xt1Var.F != 1) {
                    xt1Var.F = 1;
                    xt1Var.c();
                }
                this.G = tt1Var2;
            }
            float D = il2Var.D(this.D);
            if (D != this.H) {
                tt1Var2.i(D > 0.0f ? new qy(D, D, 0) : null);
                this.H = D;
            }
            final long e = qc3.e(((qc3) this.C.b.getValue()).a, this.I);
            final float x = b33.x(il2Var.D(this.E) / Float.intBitsToFloat((int) (d40Var.d() & 4294967295L)), 0.0f, 1.0f);
            final float x2 = b33.x(il2Var.D(this.F) / Float.intBitsToFloat((int) (d40Var.d() & 4294967295L)), x, 1.0f);
            h01.p0(il2Var, tt1Var2, new bg1() { // from class: t74
                @Override // defpackage.bg1
                public final Object k(Object obj) {
                    tt1 tt1Var3 = tt1Var;
                    h01 h01Var = (h01) obj;
                    h01Var.getClass();
                    long j = e;
                    float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                    ((m04) h01Var.L().o).s(intBitsToFloat, intBitsToFloat2);
                    try {
                        u42.p(h01Var, tt1Var3);
                        ((m04) h01Var.L().o).s(-intBitsToFloat, -intBitsToFloat2);
                        Float valueOf = Float.valueOf(0.0f);
                        long j2 = b80.b;
                        h01.G(h01Var, o63.v(new dm3[]{new dm3(valueOf, new b80(j2)), new dm3(Float.valueOf(x), new b80(j2)), new dm3(Float.valueOf(x2), new b80(b80.k))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 6, 62);
                        return t45.a;
                    } catch (Throwable th) {
                        ((m04) h01Var.L().o).s(-intBitsToFloat, -intBitsToFloat2);
                        throw th;
                    }
                }
            });
            float intBitsToFloat = Float.intBitsToFloat((int) (d40Var.d() >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (d40Var.d() & 4294967295L));
            sk skVar = d40Var.p;
            long t = skVar.t();
            skVar.i().o();
            try {
                ((m04) skVar.o).e(0.0f, 0.0f, intBitsToFloat, intBitsToFloat2, 1);
                u42.p(il2Var, tt1Var2);
            } finally {
                ru3.w(skVar, t);
            }
        }
    }

    @Override // defpackage.ss1
    public final void x(cb3 cb3Var) {
        long j = cb3Var.j(0L);
        if (qc3.c(j, this.I)) {
            return;
        }
        this.I = j;
        o35.P(this);
    }
}
