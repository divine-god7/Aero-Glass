package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ha {
    public final Path a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public ha(Path path) {
        this.a = path;
    }

    public static void a(ha haVar, ha haVar2) {
        Path path = haVar.a;
        if (!(haVar2 instanceof ha)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path.addPath(haVar2.a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
    }

    public static void b(ha haVar, vy3 vy3Var) {
        float f = vy3Var.a;
        float f2 = vy3Var.d;
        float f3 = vy3Var.c;
        float f4 = vy3Var.b;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            ka.b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = haVar.b;
        if (rectF == null) {
            rectF = new RectF();
            haVar.b = rectF;
        }
        rectF.set(f, f4, f3, f2);
        Path path = haVar.a;
        RectF rectF2 = haVar.b;
        rectF2.getClass();
        path.addRect(rectF2, ka.c(gn3.o));
    }

    public static void c(ha haVar, m44 m44Var) {
        RectF rectF = haVar.b;
        if (rectF == null) {
            rectF = new RectF();
            haVar.b = rectF;
        }
        float f = m44Var.a;
        long j = m44Var.h;
        long j2 = m44Var.g;
        long j3 = m44Var.f;
        long j4 = m44Var.e;
        rectF.set(f, m44Var.b, m44Var.c, m44Var.d);
        float[] fArr = haVar.c;
        if (fArr == null) {
            fArr = new float[8];
            haVar.c = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = haVar.a;
        RectF rectF2 = haVar.b;
        rectF2.getClass();
        float[] fArr2 = haVar.c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, ka.c(gn3.o));
    }

    public final void d() {
        this.a.close();
    }

    public final void e(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.cubicTo(f, f2, f3, f4, f5, f6);
    }

    public final vy3 f() {
        RectF rectF = this.b;
        if (rectF == null) {
            rectF = new RectF();
            this.b = rectF;
        }
        this.a.computeBounds(rectF, true);
        return new vy3(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void g(float f, float f2) {
        this.a.lineTo(f, f2);
    }

    public final void h(float f, float f2) {
        this.a.moveTo(f, f2);
    }

    public final boolean i(ha haVar, ha haVar2, int i) {
        Path.Op op = fx5.a(i, 0) ? Path.Op.DIFFERENCE : fx5.a(i, 1) ? Path.Op.INTERSECT : fx5.a(i, 4) ? Path.Op.REVERSE_DIFFERENCE : fx5.a(i, 2) ? Path.Op.UNION : Path.Op.XOR;
        if (!(haVar instanceof ha)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = haVar.a;
        if (haVar2 instanceof ha) {
            return this.a.op(path, haVar2.a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void j() {
        this.a.reset();
    }

    public final void k(long j) {
        Matrix matrix = this.d;
        if (matrix == null) {
            this.d = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.d;
        matrix2.getClass();
        matrix2.setTranslate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        Matrix matrix3 = this.d;
        matrix3.getClass();
        this.a.transform(matrix3);
    }
}
