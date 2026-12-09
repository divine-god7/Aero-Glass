package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b75 {
    public final boolean a;
    public final a75 b;
    public final int c;
    public final do0[] d;
    public int e;
    public final float[] f;
    public final float[] g;
    public final float[] h;

    public b75(boolean z, a75 a75Var) {
        int i;
        this.a = z;
        this.b = a75Var;
        if (z && a75Var.equals(a75.o)) {
            kp.w("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int ordinal = a75Var.ordinal();
        if (ordinal == 0) {
            i = 3;
        } else {
            if (ordinal != 1) {
                g24.c();
                throw null;
            }
            i = 2;
        }
        this.c = i;
        this.d = new do0[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public final void a(float f, long j) {
        int i = (this.e + 1) % 20;
        this.e = i;
        do0[] do0VarArr = this.d;
        do0 do0Var = do0VarArr[i];
        if (do0Var != null) {
            do0Var.a = j;
            do0Var.b = f;
        } else {
            do0 do0Var2 = new do0();
            do0Var2.a = j;
            do0Var2.b = f;
            do0VarArr[i] = do0Var2;
        }
    }

    public final float b() {
        boolean z;
        a75 a75Var;
        float[] fArr;
        int i;
        float[] fArr2;
        int i2;
        float f;
        float f2;
        float f3;
        int i3 = this.e;
        do0[] do0VarArr = this.d;
        do0 do0Var = do0VarArr[i3];
        if (do0Var == null) {
            return 0.0f;
        }
        int i4 = 0;
        do0 do0Var2 = do0Var;
        do {
            do0 do0Var3 = do0VarArr[i3];
            z = this.a;
            a75Var = this.b;
            float[] fArr3 = this.f;
            fArr = this.g;
            if (do0Var3 == null) {
                i = i4;
                fArr2 = fArr3;
                i2 = 1;
                f = 0.0f;
            } else {
                long j = do0Var.a;
                i = i4;
                f = 0.0f;
                long j2 = do0Var3.a;
                float f4 = j - j2;
                fArr2 = fArr3;
                i2 = 1;
                float abs = Math.abs(j2 - do0Var2.a);
                do0Var2 = (a75Var == a75.o || z) ? do0Var3 : do0Var;
                if (f4 <= 100.0f && abs <= 40.0f) {
                    fArr2[i] = do0Var3.b;
                    fArr[i] = -f4;
                    if (i3 == 0) {
                        i3 = 20;
                    }
                    i3--;
                    i4 = i + 1;
                }
            }
            i4 = i;
            break;
        } while (i4 < 20);
        if (i4 < this.c) {
            return f;
        }
        int ordinal = a75Var.ordinal();
        if (ordinal == 0) {
            try {
                float[] fArr4 = this.h;
                gm6.e(fArr, fArr2, i4, fArr4);
                f2 = fArr4[1];
            } catch (IllegalArgumentException unused) {
                f2 = f;
            }
            f3 = f2;
        } else {
            if (ordinal != i2) {
                g24.c();
                return f;
            }
            int i5 = i4 - i2;
            float f5 = fArr[i5];
            int i6 = i5;
            float f6 = f;
            while (i6 > 0) {
                int i7 = i6 - 1;
                float f7 = fArr[i7];
                if (f5 != f7) {
                    float f8 = (z ? -fArr2[i7] : fArr2[i6] - fArr2[i7]) / (f5 - f7);
                    float abs2 = (Math.abs(f8) * (f8 - (Math.signum(f6) * ((float) Math.sqrt(Math.abs(f6) * 2.0f))))) + f6;
                    if (i6 == i5) {
                        abs2 *= 0.5f;
                    }
                    f6 = abs2;
                }
                i6--;
                f5 = f7;
            }
            f3 = Math.signum(f6) * ((float) Math.sqrt(Math.abs(f6) * 2.0f));
        }
        return f3 * 1000.0f;
    }

    public final float c(float f) {
        if (f <= 0.0f) {
            h72.b("maximumVelocity should be a positive value. You specified=" + f);
        }
        float b = b();
        if (b == 0.0f || Float.isNaN(b)) {
            return 0.0f;
        }
        if (b <= 0.0f) {
            float f2 = -f;
            if (b < f2) {
                return f2;
            }
        } else if (b > f) {
            return f;
        }
        return b;
    }

    public /* synthetic */ b75() {
        this(false, a75.o);
    }

    public b75(boolean z) {
        this(z, a75.p);
    }
}
