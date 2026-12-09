package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class o5 implements b40 {
    public Canvas a = p5.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.b40
    public final void a(z8 z8Var, aa aaVar) {
        this.a.drawBitmap(u42.h(z8Var), Float.intBitsToFloat(0), Float.intBitsToFloat(0), aaVar.a);
    }

    @Override // defpackage.b40
    public final void b(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.b40
    public final void c(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.b40
    public final void d(float f, long j, aa aaVar) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, aaVar.a);
    }

    @Override // defpackage.b40
    public final void e(ha haVar, int i) {
        Canvas canvas = this.a;
        if (!(haVar instanceof ha)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(haVar.a, ar6.a(i) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.b40
    public final void f(float f, float f2, float f3, float f4, float f5, float f6, boolean z, aa aaVar) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, z, aaVar.a);
    }

    @Override // defpackage.b40
    public final void g(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, ar6.a(i) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.b40
    public final void h(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.b40
    public final void i(ha haVar, aa aaVar) {
        Canvas canvas = this.a;
        if (!(haVar instanceof ha)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(haVar.a, x92.A(aaVar));
    }

    @Override // defpackage.b40
    public final void j(z8 z8Var, long j, long j2, long j3, long j4, aa aaVar) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap h = u42.h(z8Var);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        int i3 = (int) (j3 >> 32);
        rect2.left = i3;
        int i4 = (int) (j3 & 4294967295L);
        rect2.top = i4;
        rect2.right = i3 + ((int) (j4 >> 32));
        rect2.bottom = i4 + ((int) (j4 & 4294967295L));
        canvas.drawBitmap(h, rect, rect2, aaVar.a);
    }

    @Override // defpackage.b40
    public final void k(float f, float f2, float f3, float f4, aa aaVar) {
        this.a.drawOval(f, f2, f3, f4, aaVar.a);
    }

    @Override // defpackage.b40
    public final void l() {
        this.a.restore();
    }

    @Override // defpackage.b40
    public final void m(float f, float f2, float f3, float f4, float f5, float f6, aa aaVar) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, aaVar.a);
    }

    @Override // defpackage.b40
    public final void o() {
        this.a.save();
    }

    @Override // defpackage.b40
    public final void p(long j, long j2, aa aaVar) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), aaVar.a);
    }

    @Override // defpackage.b40
    public final void q() {
        hq6.a(this.a, false);
    }

    @Override // defpackage.b40
    public final void r(vy3 vy3Var, aa aaVar) {
        this.a.saveLayer(vy3Var.a, vy3Var.b, vy3Var.c, vy3Var.d, aaVar.a, 31);
    }

    @Override // defpackage.b40
    public final void s(float f, float f2, float f3, float f4, aa aaVar) {
        this.a.drawRect(f, f2, f3, f4, x92.A(aaVar));
    }

    @Override // defpackage.b40
    public final void t(float[] fArr) {
        if (w70.N(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        w70.d0(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // defpackage.b40
    public final void u() {
        hq6.a(this.a, true);
    }
}
