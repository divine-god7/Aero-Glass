package defpackage;

import android.graphics.Canvas;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class at1 extends gr0 implements g01 {
    public final g8 E;
    public final f21 F;
    public final gk3 G;

    public at1(xq4 xq4Var, g8 g8Var, f21 f21Var, gk3 gk3Var) {
        this.E = g8Var;
        this.F = f21Var;
        this.G = gk3Var;
        e1(xq4Var);
    }

    public static boolean h1(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(f);
        canvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        boolean z;
        char c;
        long j;
        d40 d40Var = il2Var.o;
        long d = d40Var.d();
        g8 g8Var = this.E;
        g8Var.l(d);
        if (rh4.c(d40Var.d())) {
            il2Var.a();
            return;
        }
        il2Var.a();
        g8Var.d.getValue();
        Canvas b = p5.b(d40Var.p.i());
        f21 f21Var = this.F;
        boolean f = f21.f(f21Var.f);
        gk3 gk3Var = this.G;
        if (f) {
            EdgeEffect c2 = f21Var.c();
            float f2 = -Float.intBitsToFloat((int) (d40Var.d() & 4294967295L));
            z = h1(270.0f, (Float.floatToRawIntBits(il2Var.D(gk3Var.a(il2Var.getLayoutDirection()))) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), c2, b);
        } else {
            z = false;
        }
        if (f21.f(f21Var.d)) {
            c = ' ';
            j = 4294967295L;
            z = h1(0.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(il2Var.D(gk3Var.b))) & 4294967295L), f21Var.e(), b) || z;
        } else {
            c = ' ';
            j = 4294967295L;
        }
        if (f21.f(f21Var.g)) {
            z = h1(90.0f, (((long) Float.floatToRawIntBits(il2Var.D(gk3Var.b(il2Var.getLayoutDirection())) + (-((float) b33.W(Float.intBitsToFloat((int) (d40Var.d() >> c))))))) & j) | (((long) Float.floatToRawIntBits(0.0f)) << c), f21Var.d(), b) || z;
        }
        if (f21.f(f21Var.e)) {
            EdgeEffect b2 = f21Var.b();
            z = h1(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (d40Var.d() >> c)))) << c) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (d40Var.d() & j))) + il2Var.D(gk3Var.d))) & j), b2, b) || z;
        }
        if (z) {
            g8Var.g();
        }
    }
}
