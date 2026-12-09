package defpackage;

import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class in1 {
    public tt1 f;
    public fh4 g;
    public gn1 h;
    public ColorMatrixColorFilter k;
    public LinearGradient l;
    public b80 m;
    public final nr2 n;
    public final nr2 o;
    public final Paint a = new Paint(3);
    public final Paint b = new Paint(1);
    public final Matrix c = new Matrix();
    public final float[] d = new float[24];
    public final float[] e = new float[6];
    public float i = Float.NaN;
    public float j = Float.NaN;

    public in1() {
        final byte b = 0;
        this.n = new nr2(new qg1() { // from class: fn1
            @Override // defpackage.qg1
            public final Object e(Object obj, Object obj2, Object obj3) {
                qc3 qc3Var = (qc3) obj;
                qc3 qc3Var2 = (qc3) obj2;
                Float f = (Float) obj3;
                switch (b) {
                    case u42.s /* 0 */:
                        float floatValue = f.floatValue();
                        Float valueOf = Float.valueOf(0.0f);
                        long j = b80.d;
                        return o63.o(new dm3[]{new dm3(valueOf, new b80(b80.b(floatValue, j))), new dm3(Float.valueOf(0.5f), new b80(b80.b(0.3f * floatValue, j))), new dm3(Float.valueOf(1.0f), new b80(b80.b(floatValue * 0.6f, j)))}, qc3Var.a, qc3Var2.a);
                    default:
                        float floatValue2 = f.floatValue();
                        Float valueOf2 = Float.valueOf(0.0f);
                        long j2 = b80.k;
                        return o63.o(new dm3[]{new dm3(valueOf2, new b80(j2)), new dm3(Float.valueOf(0.55f), new b80(j2)), new dm3(Float.valueOf(1.0f), new b80(b80.b(floatValue2 * 0.6f, b80.b)))}, qc3Var.a, qc3Var2.a);
                }
            }
        });
        final byte b2 = 1;
        this.o = new nr2(new qg1() { // from class: fn1
            @Override // defpackage.qg1
            public final Object e(Object obj, Object obj2, Object obj3) {
                qc3 qc3Var = (qc3) obj;
                qc3 qc3Var2 = (qc3) obj2;
                Float f = (Float) obj3;
                switch (b2) {
                    case u42.s /* 0 */:
                        float floatValue = f.floatValue();
                        Float valueOf = Float.valueOf(0.0f);
                        long j = b80.d;
                        return o63.o(new dm3[]{new dm3(valueOf, new b80(b80.b(floatValue, j))), new dm3(Float.valueOf(0.5f), new b80(b80.b(0.3f * floatValue, j))), new dm3(Float.valueOf(1.0f), new b80(b80.b(floatValue * 0.6f, j)))}, qc3Var.a, qc3Var2.a);
                    default:
                        float floatValue2 = f.floatValue();
                        Float valueOf2 = Float.valueOf(0.0f);
                        long j2 = b80.k;
                        return o63.o(new dm3[]{new dm3(valueOf2, new b80(j2)), new dm3(Float.valueOf(0.55f), new b80(j2)), new dm3(Float.valueOf(1.0f), new b80(b80.b(floatValue2 * 0.6f, b80.b)))}, qc3Var.a, qc3Var2.a);
                }
            }
        });
    }

    public static void d(il2 il2Var, fh4 fh4Var, w00 w00Var) {
        if (fh4Var instanceof n44) {
            float f = ((n44) fh4Var).a;
            h01.y(il2Var, w00Var, 0L, 0L, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), null, 246);
        } else if (fh4Var instanceof do3) {
            h01.w(il2Var, ((do3) fh4Var).a, w00Var, 0.0f, null, 60);
        } else {
            kp.r();
        }
    }

    public static void g(il2 il2Var, fh4 fh4Var, w00 w00Var, float f) {
        d40 d40Var = il2Var.o;
        float f2 = f / 2.0f;
        if (fh4Var instanceof n44) {
            float intBitsToFloat = Float.intBitsToFloat((int) (d40Var.d() >> 32)) - f;
            float max = Math.max(((n44) fh4Var).a - f2, 0.0f);
            h01.y(il2Var, w00Var, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (d40Var.d() & 4294967295L)) - f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), (Float.floatToRawIntBits(max) & 4294967295L) | (Float.floatToRawIntBits(max) << 32), new to4(f, 0.0f, 0, 0, 30), 208);
            return;
        }
        if (!(fh4Var instanceof do3)) {
            kp.r();
            return;
        }
        do3 do3Var = (do3) fh4Var;
        long d = d40Var.d();
        HashMap hashMap = do3Var.c;
        Float valueOf = Float.valueOf(f);
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            Matrix matrix = new Matrix();
            int i = (int) (d >> 32);
            float intBitsToFloat2 = (Float.intBitsToFloat(i) - f) / Float.intBitsToFloat(i);
            if (intBitsToFloat2 < 0.0f) {
                intBitsToFloat2 = 0.0f;
            }
            int i2 = (int) (d & 4294967295L);
            float intBitsToFloat3 = (Float.intBitsToFloat(i2) - f) / Float.intBitsToFloat(i2);
            matrix.setScale(intBitsToFloat2, intBitsToFloat3 >= 0.0f ? intBitsToFloat3 : 0.0f, Float.intBitsToFloat(i) / 2.0f, Float.intBitsToFloat(i2) / 2.0f);
            Path path = new Path(do3Var.a.a);
            path.transform(matrix);
            obj = new ha(path);
            hashMap.put(valueOf, obj);
        }
        h01.w(il2Var, (ha) obj, w00Var, 0.0f, new to4(f, 0.0f, 0, 0, 30), 52);
    }

    public final void a(il2 il2Var, fh4 fh4Var, fo1 fo1Var, long j) {
        d40 d40Var = il2Var.o;
        float max = Math.max(Float.intBitsToFloat((int) (d40Var.d() >> 32)), Float.intBitsToFloat((int) (d40Var.d() & 4294967295L))) / 2.0f;
        float intBitsToFloat = Float.intBitsToFloat((int) (d40Var.d() >> 32)) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (d40Var.d() & 4294967295L)) / 2.0f;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        long e = qc3.e(floatToRawIntBits, qc3.g(max, j));
        long f = qc3.f(floatToRawIntBits, qc3.g(max, j));
        float D = il2Var.D(fo1Var.h);
        float f2 = fo1Var.i;
        if (f2 > 0.0f && D > 0.0f) {
            g(il2Var, fh4Var, this.n.a(e, f, f2), D);
        }
        float f3 = fo1Var.l;
        if (f3 > 0.0f) {
            g(il2Var, fh4Var, this.o.a(e, f, f3), il2Var.D(6.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(defpackage.il2 r25, defpackage.fh4 r26, defpackage.nj1 r27, defpackage.fo1 r28, defpackage.lb5 r29, long r30, defpackage.mo1 r32, long r33, long r35, defpackage.l95 r37) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in1.b(il2, fh4, nj1, fo1, lb5, long, mo1, long, long, l95):void");
    }

    public final void c(il2 il2Var, RuntimeShader runtimeShader, Shader shader) {
        runtimeShader.setInputShader("backdrop", shader);
        Paint paint = this.a;
        paint.setShader(runtimeShader);
        d40 d40Var = il2Var.o;
        p5.b(d40Var.p.i()).drawRect(0.0f, 0.0f, Float.intBitsToFloat((int) (d40Var.d() >> 32)), Float.intBitsToFloat((int) (d40Var.d() & 4294967295L)), paint);
        paint.setShader(null);
    }

    public final RuntimeShader e(il2 il2Var, nj1 nj1Var, fo1 fo1Var, long j, long j2, float f, float f2) {
        float f3;
        RuntimeShader runtimeShader;
        float f4;
        d40 d40Var = il2Var.o;
        boolean z = nj1Var instanceof jh4;
        tn1 tn1Var = tn1.a;
        if (z) {
            runtimeShader = tn1Var.c();
            xn1 xn1Var = ((jh4) nj1Var).a;
            runtimeShader.setFloatUniform("cornerRadius", ux5.o(xn1Var, d40Var.d(), il2Var));
            long d = d40Var.d();
            if (xn1Var instanceof vn1) {
                vn1 vn1Var = (vn1) xn1Var;
                f4 = ux5.l(il2Var.D(vn1Var.a), vn1Var.b, d).b;
            } else {
                f4 = 2.0f;
            }
            runtimeShader.setFloatUniform("exponent", f4);
            f3 = 2.0f;
        } else {
            if (!(nj1Var instanceof fu1)) {
                kp.r();
                return null;
            }
            RuntimeShader b = tn1Var.b();
            float[] fArr = this.d;
            Arrays.fill(fArr, 0, fArr.length, 0.0f);
            float[] fArr2 = this.e;
            Arrays.fill(fArr2, 0, fArr2.length, 0.0f);
            int i = 0;
            for (Object obj : ((fu1) nj1Var).a()) {
                int i2 = i + 1;
                if (i < 0) {
                    w70.g0();
                    throw null;
                }
                oj1 oj1Var = (oj1) obj;
                int i3 = i * 4;
                fArr[i3] = oj1Var.a().a;
                fArr[i3 + 1] = oj1Var.a().b;
                vy3 a = oj1Var.a();
                fArr[i3 + 2] = a.c - a.a;
                vy3 a2 = oj1Var.a();
                fArr[i3 + 3] = a2.d - a2.b;
                float D = il2Var.D(28.0f);
                float d2 = oj1Var.a().d() / 2.0f;
                if (D > d2) {
                    D = d2;
                }
                fArr2[i] = D;
                i = i2;
            }
            f3 = 2.0f;
            b.setFloatUniform("shapes", fArr);
            b.setFloatUniform("radii", fArr2);
            b.setFloatUniform("shapeCount", r2.a().size());
            b.setFloatUniform("smoothness", il2Var.D(32.0f));
            runtimeShader = b;
        }
        runtimeShader.setFloatUniform("size", Float.intBitsToFloat((int) (d40Var.d() >> 32)), Float.intBitsToFloat((int) (d40Var.d() & 4294967295L)));
        runtimeShader.setFloatUniform("origin", Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
        runtimeShader.setFloatUniform("textureScale", f);
        dl1 dl1Var = fo1Var.p;
        long j3 = fo1Var.a;
        dl1 dl1Var2 = dl1.p;
        boolean z2 = dl1Var == dl1Var2;
        float b2 = z2 ? (rh4.b(d40Var.d()) * 0.6f) / f3 : il2Var.D(fo1Var.d);
        float D2 = il2Var.D(fo1Var.e);
        if (z2 && D2 > b2) {
            D2 = b2;
        }
        if (b2 < 0.001f) {
            b2 = 0.001f;
        }
        runtimeShader.setFloatUniform("refractionHeight", b2);
        runtimeShader.setFloatUniform("refractionAmount", D2);
        runtimeShader.setFloatUniform("dispersion", b33.x(fo1Var.f, 0.0f, 1.0f));
        runtimeShader.setFloatUniform("vibrancy", fo1Var.g);
        runtimeShader.setFloatUniform("tint", b80.g(j3), b80.f(j3), b80.d(j3), fo1Var.b);
        runtimeShader.setFloatUniform("lightDir", Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        runtimeShader.setFloatUniform("specular", fo1Var.j);
        float f5 = fo1Var.k;
        if (f5 < 1.0f) {
            f5 = 1.0f;
        }
        runtimeShader.setFloatUniform("specularFalloff", f5);
        runtimeShader.setFloatUniform("depth", fo1Var.l);
        runtimeShader.setFloatUniform("rimWidth", il2Var.D(fo1Var.h));
        runtimeShader.setFloatUniform("rimAlpha", fo1Var.i);
        runtimeShader.setFloatUniform("bodyAlpha", f2);
        runtimeShader.setFloatUniform("lens", fo1Var.p == dl1Var2 ? 1.0f : 0.0f);
        float f6 = fo1Var.q;
        runtimeShader.setFloatUniform("magnify", f6 >= 1.0f ? f6 : 1.0f);
        float f7 = fo1Var.r;
        runtimeShader.setFloatUniform("edgeLight", f7 >= 0.0f ? f7 : 0.0f);
        runtimeShader.setInputShader("plate", av6.x.m());
        runtimeShader.setFloatUniform("plateRect", 0.0f, 0.0f, 0.0f, 0.0f);
        runtimeShader.setFloatUniform("plateSize", 1.0f, 1.0f);
        runtimeShader.setFloatUniform("plateAmount", 0.0f);
        return runtimeShader;
    }

    public final fh4 f(il2 il2Var, nj1 nj1Var) {
        fh4 do3Var;
        float f;
        d40 d40Var = il2Var.o;
        gn1 gn1Var = new gn1(nj1Var, d40Var.d(), d40Var.b(), il2Var.getLayoutDirection());
        fh4 fh4Var = this.g;
        if (fh4Var != null) {
            if (!gn1Var.equals(this.h)) {
                fh4Var = null;
            }
            if (fh4Var != null) {
                return fh4Var;
            }
        }
        float f2 = 2.0f;
        if (nj1Var instanceof jh4) {
            xn1 xn1Var = ((jh4) nj1Var).a;
            float o = ux5.o(xn1Var, d40Var.d(), il2Var);
            long d = d40Var.d();
            boolean z = xn1Var instanceof vn1;
            if (z) {
                vn1 vn1Var = (vn1) xn1Var;
                f = ux5.l(il2Var.D(vn1Var.a), vn1Var.b, d).b;
            } else {
                f = 2.0f;
            }
            if (f <= 2.01f) {
                do3Var = new n44(o);
            } else {
                ha a = ka.a();
                e44.m(a, ux5.M(xn1Var).a(d40Var.d(), il2Var.getLayoutDirection(), il2Var));
                long d2 = d40Var.d();
                if (z) {
                    o = il2Var.D(((vn1) xn1Var).a);
                    float b = rh4.b(d2) / 2.0f;
                    if (o > b) {
                        o = b;
                    }
                }
                do3Var = new do3(a, o);
            }
        } else {
            if (!(nj1Var instanceof fu1)) {
                kp.r();
                return null;
            }
            ha a2 = ka.a();
            for (oj1 oj1Var : ((fu1) nj1Var).a()) {
                oj1Var.getClass();
                float D = il2Var.D(28.0f);
                float d3 = oj1Var.a().d() / f2;
                if (D > d3) {
                    D = d3;
                }
                vy3 a3 = oj1Var.a();
                long floatToRawIntBits = (Float.floatToRawIntBits(D) << 32) | (Float.floatToRawIntBits(D) & 4294967295L);
                float intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
                long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
                ha.c(a2, new m44(a3.a, a3.b, a3.c, a3.d, floatToRawIntBits2, floatToRawIntBits2, floatToRawIntBits2, floatToRawIntBits2));
                f2 = 2.0f;
            }
            do3Var = new do3(a2, -1.0f);
        }
        this.g = do3Var;
        this.h = gn1Var;
        return do3Var;
    }
}
