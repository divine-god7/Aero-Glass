package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ym4 {
    public final boolean a;
    public final tm3 b = ux5.x(yf3.p);
    public final re c = u42.a(0.0f);
    public final re d = u42.a(0.0f);
    public final re e = u42.a(0.0f);
    public final re f = u42.a(0.0f);
    public final re g = u42.a(0.0f);
    public final pm3 h = new pm3(1.0f);
    public final re i = u42.a(0.0f);
    public final pm3 j = new pm3(-1.0f);
    public final re k = u42.a(0.0f);
    public final re l = u42.a(0.0f);
    public final tm3 m = ux5.x(new qc3(9205357640488583168L));
    public final pm3 n = new pm3(0.0f);
    public final re o = u42.a(0.0f);
    public final tm3 p = ux5.x(null);
    public final tm3 q = ux5.x(null);
    public final rm4 r = new rm4();
    public final float[] s;
    public final float[] t;
    public int u;

    public ym4(boolean z) {
        this.a = z;
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = -1000.0f;
        }
        this.s = fArr;
        this.t = new float[8];
    }

    public final float a() {
        float h = this.j.h();
        Float valueOf = Float.valueOf(h);
        if (h < 0.0f) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.floatValue() : ((Number) this.i.d()).floatValue();
    }

    public final rm4 b(xe4 xe4Var, float f) {
        float f2;
        float f3;
        float f4;
        long j;
        float f5;
        float f6;
        float f7;
        boolean z;
        xe4Var.getClass();
        float f8 = xe4Var.a;
        rm4 rm4Var = this.r;
        float[] fArr = rm4Var.m;
        yf3 c = c();
        float floatValue = ((Number) this.c.d()).floatValue();
        rm4Var.a = ((Number) this.d.d()).floatValue();
        int compareTo = c.compareTo(yf3.q);
        yf3 yf3Var = yf3.r;
        rm4Var.b = compareTo <= 0 ? 1.55f : c == yf3Var ? 1.1f : 1.08f;
        rm4Var.c = (c != yf3Var || ((ff4) this.q.getValue()) == null) ? 0.0f : ((Number) this.g.d()).floatValue();
        rm4Var.d = this.h.h();
        float a = c == yf3.t ? a() : 0.0f;
        rm4Var.e = a;
        yf3 yf3Var2 = yf3.p;
        boolean z2 = this.a;
        if (c == yf3Var2) {
            rm4Var.h = f8 / 2.0f;
            rm4Var.k = 0.0f;
            rm4Var.j = 0.0f;
            if (!z2) {
                float f9 = xe4Var.b * 0.42f;
                if (floatValue < 0.6f) {
                    rm4Var.i = f * (-40.0f);
                } else if (floatValue < 1.6f) {
                    float f10 = f * (-40.0f);
                    float f11 = (floatValue - 0.6f) / 1.0f;
                    rm4Var.i = (f11 * f11 * (f9 - f10)) + f10;
                    rm4Var.j = f * 20.0f;
                } else {
                    f4 = 2.0f;
                    float f12 = floatValue - 1.6f;
                    rm4Var.i = f9;
                    rm4Var.k = f12;
                    float x = b33.x(f12 / 0.9f, 0.0f, 1.0f);
                    f2 = 1.0f;
                    f3 = a;
                    rm4Var.j = (1.0f - o46.a(o46.c(f12, 0.55f, 1.9f))) * ru3.z(1.0f - (((float) Math.exp(x * (-6.0f))) * ((float) Math.cos(x * 9.0f))), 70.0f, 20.0f, f);
                }
            }
            f2 = 1.0f;
            f3 = a;
            f4 = 2.0f;
        } else {
            f2 = 1.0f;
            f3 = a;
            f4 = 2.0f;
            rm4Var.j = 0.0f;
            rm4Var.k = 0.0f;
        }
        float f13 = 0.7f;
        yf3 yf3Var3 = yf3.s;
        Float valueOf = c == yf3Var3 ? Float.valueOf(floatValue) : c.compareTo(yf3Var3) > 0 ? Float.valueOf(0.7f) : null;
        float floatValue2 = (c == yf3Var || c == yf3Var3) ? ((Number) this.f.d()).floatValue() : 0.0f;
        rm4Var.f = this.n.h();
        rm4Var.g = ((Number) this.o.d()).floatValue();
        long j2 = xe4Var.g;
        float f14 = xe4Var.c;
        float[] fArr2 = rm4Var.l;
        Arrays.fill(fArr2, 0, fArr2.length, 0.0f);
        Arrays.fill(fArr, 0, fArr.length, 0.0f);
        float f15 = f2;
        float f16 = f3;
        float x2 = f15 - b33.x(f16, 0.0f, f15);
        if (floatValue2 > 0.0f) {
            long j3 = j2;
            int i = 0;
            while (i < 4) {
                int i2 = i + 8;
                float f17 = f13;
                float f18 = ((i2 % 4) * xe4Var.e) + xe4Var.f;
                float z3 = ru3.z(i2 / 4, 98.0f, 150.0f, f14);
                float f19 = xe4Var.d;
                float f20 = f15;
                float f21 = f19 / f4;
                rm4Var.a(i, f18, z3, f21, f21, f19 * 0.24f, floatValue2 * x2);
                i++;
                f15 = f20;
                f16 = f16;
                j3 = j3;
                z2 = z2;
                f13 = f17;
            }
            j = j3;
            f5 = f13;
            f7 = f15;
            z = z2;
            f6 = f16;
        } else {
            j = j2;
            f5 = 0.7f;
            f6 = f16;
            f7 = f15;
            z = z2;
        }
        if (valueOf != null) {
            float a2 = z ? f7 : o46.a(b33.x(valueOf.floatValue() / f5, 0.0f, f7));
            float f22 = f14 * 18.5f;
            rm4Var.a(4, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), ru3.z(a2, 0.88f, 0.12f, 62.5f * f14), Math.min(f7, a2 + 0.4f) * f22, f22, 1.0f);
            fArr[17] = f7;
        }
        if (f6 > 0.001f) {
            float f23 = 69.0f * f14;
            float f24 = f14 * 16.0f;
            float f25 = (f8 / f4) - (((3.0f * f24) + (4.0f * f23)) / f4);
            float f26 = (133.0f * f14) - (((f7 - f6) * 120.0f) * f14);
            float f27 = (f6 * 0.13999999f) + 0.86f;
            float f28 = (f23 * f4) + f24;
            for (int i3 = 0; i3 < 11; i3++) {
                float f29 = (xe4.j[i3] * f24) + (xe4.i[i3] * f23);
                float f30 = (xe4.l[i3] * f24) + (xe4.k[i3] * f23);
                boolean z4 = xe4.m[i3];
                float f31 = z4 ? f28 : f23;
                boolean z5 = xe4.n[i3];
                float f32 = z5 ? f28 : f23;
                float f33 = f31 / f4;
                float f34 = f32 / f4;
                rm4Var.a(i3 + 5, f29 + f25 + f33, f30 + f26 + f34, f33 * f27, f34 * f27, ((z4 && z5) ? 32.0f * f14 : Math.min(f31, f32) / f4) * f27, f6);
            }
        }
        return rm4Var;
    }

    public final yf3 c() {
        return (yf3) this.b.getValue();
    }

    public final float d() {
        if (c() != yf3.p) {
            return ((Number) this.e.d()).floatValue();
        }
        float floatValue = ((Number) this.c.d()).floatValue();
        boolean z = this.a;
        float f = floatValue - (z ? 0.1f : 1.6f);
        return z ? b33.x(f / 0.25f, 0.0f, 1.0f) : o46.b(o46.c(f, 0.45f, 1.8f));
    }
}
