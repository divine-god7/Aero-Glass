package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class op6 {
    public static final void a(h01 h01Var, h34 h34Var, boolean z) {
        ha a = ka.a();
        long j = 4294967295L;
        float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
        float f = 0.0f;
        a.h(0.0f, Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)));
        int i = 0;
        while (true) {
            float f2 = i / 360.0f;
            float f3 = h34Var.c;
            long j2 = h34Var.e;
            long j3 = h34Var.f;
            float f4 = h34Var.b;
            float f5 = f3 * f2 * 6.0f;
            byte b = h34Var.d;
            int i2 = z ? 6 : 2;
            long j4 = j;
            float f6 = f;
            float f7 = f6;
            float f8 = 1.0f;
            float f9 = 0.5f;
            int i3 = 0;
            while (i3 < i2) {
                float f10 = f;
                int i4 = i2;
                int i5 = (i3 * 1013) + b;
                int i6 = i3;
                float f11 = f6;
                int floor = (int) Math.floor(r6);
                float f12 = (f5 * f8) - floor;
                float C = ru3.C(f12, 2.0f, 3.0f, f12 * f12);
                f6 = (((d(i5, floor + 1) * C) + ((1.0f - C) * d(i5, floor))) * f9) + f11;
                f7 += f9;
                f9 *= 0.5f;
                f8 *= 2.0f;
                i3 = i6 + 1;
                f = f10;
                i2 = i4;
                f2 = f2;
                f5 = f5;
            }
            float f13 = f;
            float C2 = ru3.C(f4, f6 / f7, h34Var.a, Float.intBitsToFloat((int) (h01Var.d() & j4)));
            intBitsToFloat = Math.min(intBitsToFloat, C2);
            a.g(Float.intBitsToFloat((int) (h01Var.d() >> 32)) * f2, C2);
            if (i == 360) {
                a.g(Float.intBitsToFloat((int) (h01Var.d() >> 32)), Float.intBitsToFloat((int) (h01Var.d() & j4)));
                a.d();
                h01.w(h01Var, a, o63.v(new dm3[]{new dm3(Float.valueOf(f13), new b80(j3)), new dm3(Float.valueOf(0.25f), new b80(x92.G(j3, j2, 0.6f))), new dm3(Float.valueOf(1.0f), new b80(j2))}, intBitsToFloat, (Float.intBitsToFloat((int) (h01Var.d() & j4)) * f4) + (Float.intBitsToFloat((int) (h01Var.d() & j4)) * f4 * 0.35f) + intBitsToFloat, 8), 0.0f, null, 60);
                return;
            }
            i++;
            j = j4;
            f = f13;
        }
    }

    public static final void b(h01 h01Var, d20 d20Var) {
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.5f);
        Float valueOf3 = Float.valueOf(0.0f);
        d20Var.getClass();
        int ordinal = d20Var.ordinal();
        if (ordinal != 18) {
            if (ordinal != 19) {
                throw new IllegalStateException((d20Var + " is not a scene").toString());
            }
            h01.G(h01Var, o63.v(new dm3[]{new dm3(valueOf3, new b80(x92.c(4285507798L))), new dm3(Float.valueOf(0.38f), new b80(x92.c(4290368483L))), new dm3(valueOf2, new b80(x92.c(4294105270L))), new dm3(valueOf, new b80(x92.c(4287253290L)))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 0, 126);
            float sqrt = (float) Math.sqrt(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * Float.intBitsToFloat((int) (h01Var.d() >> 32)));
            float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) * 0.27999997f;
            float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * 0.36f;
            float f = sqrt * 0.45f;
            c(f, (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), x92.c(2583687632L), h01Var);
            Iterator it = w70.R(new h34(0.52f, 0.07f, 0.35f, 5, x92.c(4293376389L), x92.c(4294763458L)), new h34(0.62f, 0.1f, 0.4f, 17, x92.c(4292254306L), x92.c(4294496931L)), new h34(0.74f, 0.12f, 0.45f, 29, x92.c(4290278207L), x92.c(4293966207L)), new h34(0.88f, 0.13f, 0.5f, 41, x92.c(4287516455L), x92.c(4292448600L))).iterator();
            while (it.hasNext()) {
                a(h01Var, (h34) it.next(), false);
            }
            return;
        }
        h01.G(h01Var, o63.v(new dm3[]{new dm3(valueOf3, new b80(x92.c(4278980656L))), new dm3(Float.valueOf(0.32f), new b80(x92.c(4281018972L))), new dm3(valueOf2, new b80(x92.c(4286208654L))), new dm3(Float.valueOf(0.6f), new b80(x92.c(4293040774L))), new dm3(valueOf, new b80(x92.c(4280950586L)))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 0, 126);
        float sqrt2 = (float) Math.sqrt(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * Float.intBitsToFloat((int) (h01Var.d() >> 32)));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var.d() >> 32)) * 0.72f;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * 0.52f;
        float f2 = sqrt2 * 0.45f;
        c(f2, (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32), x92.c(3439314058L), h01Var);
        float sqrt3 = (float) Math.sqrt(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * Float.intBitsToFloat((int) (h01Var.d() >> 32)));
        for (int i = 0; i < 70; i++) {
            int i2 = i * 3;
            float intBitsToFloat5 = Float.intBitsToFloat((int) (h01Var.d() >> 32)) * d(7, i2);
            float intBitsToFloat6 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * d(7, i2 + 1) * 0.38f;
            float d = d(7, i2 + 2);
            h01.a0(h01Var, b80.b(ru3.z(d, 0.7f, 0.3f, 0.55f), b80.d), (d + 0.5f) * 0.0012f * sqrt3, (Float.floatToRawIntBits(intBitsToFloat5) << 32) | (Float.floatToRawIntBits(intBitsToFloat6) & 4294967295L), 0.0f, null, 120);
        }
        Iterator it2 = w70.R(new h34(0.5f, 0.16f, 0.9f, 11, x92.c(4287397798L), x92.c(4294170326L)), new h34(0.58f, 0.15f, 1.0f, 23, x92.c(4284372351L), x92.c(4293509319L)), new h34(0.67f, 0.13f, 1.1f, 37, x92.c(4282070361L), x92.c(4291271342L)), new h34(0.78f, 0.11f, 1.2f, 53, x92.c(4280491832L), x92.c(4285422206L)), new h34(0.9f, 0.09f, 1.3f, 71, x92.c(4279308061L), x92.c(4281082936L))).iterator();
        while (it2.hasNext()) {
            a(h01Var, (h34) it2.next(), true);
        }
    }

    public static final void c(float f, long j, long j2, h01 h01Var) {
        h01.s0(h01Var, o63.t(new dm3[]{new dm3(Float.valueOf(0.0f), new b80(j2)), new dm3(Float.valueOf(0.35f), new b80(b80.b(b80.c(j2) * 0.4f, j2))), new dm3(Float.valueOf(1.0f), new b80(b80.k))}, j, f, 8), f, j, 0.0f, 120);
    }

    public static final float d(int i, int i2) {
        float sin = ((float) Math.sin((i * 311.7f) + (i2 * 127.1f))) * 43758.547f;
        return sin - ((float) Math.floor(sin));
    }

    public static int e(byte[] bArr, int i, xm0 xm0Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return f(b, i2, xm0Var, bArr);
        }
        xm0Var.b = b;
        return i2;
    }

    public static int f(int i, int i2, xm0 xm0Var, byte[] bArr) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            xm0Var.b = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            xm0Var.b = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            xm0Var.b = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            xm0Var.b = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                xm0Var.b = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int g(int i, int i2, xm0 xm0Var, byte[] bArr) {
        int e = e(bArr, i, xm0Var);
        int i3 = xm0Var.b;
        if (i3 < 0) {
            g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 <= i2 - e) {
            return e;
        }
        g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int h(byte[] bArr, int i, xm0 xm0Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            xm0Var.a = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        xm0Var.a = j2;
        return i3;
    }

    public static int i(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static long j(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static int k(byte[] bArr, int i, xm0 xm0Var) {
        int g = g(i, bArr.length, xm0Var, bArr);
        int i2 = xm0Var.b;
        if (i2 == 0) {
            xm0Var.d = ir5.p;
            return g;
        }
        xm0Var.d = ir5.l(bArr, g, i2);
        return g + i2;
    }

    public static int l(Object obj, jt5 jt5Var, byte[] bArr, int i, int i2, xm0 xm0Var) {
        int g = g(i, i2, xm0Var, bArr);
        int i3 = xm0Var.b;
        int i4 = xm0Var.c + 1;
        xm0Var.c = i4;
        s(i4);
        int i5 = i3 + g;
        jt5Var.a(obj, bArr, g, i5, xm0Var);
        xm0Var.c--;
        xm0Var.d = obj;
        return i5;
    }

    public static int m(Object obj, jt5 jt5Var, byte[] bArr, int i, int i2, int i3, xm0 xm0Var) {
        int i4 = xm0Var.c + 1;
        xm0Var.c = i4;
        s(i4);
        int w = ((dt5) jt5Var).w(obj, bArr, i, i2, i3, xm0Var);
        xm0Var.c--;
        xm0Var.d = obj;
        return w;
    }

    public static int n(int i, byte[] bArr, int i2, int i3, os5 os5Var, xm0 xm0Var) {
        es5 es5Var = (es5) os5Var;
        int e = e(bArr, i2, xm0Var);
        es5Var.f(xm0Var.b);
        while (e < i3) {
            int e2 = e(bArr, e, xm0Var);
            if (i != xm0Var.b) {
                break;
            }
            e = e(bArr, e2, xm0Var);
            es5Var.f(xm0Var.b);
        }
        return e;
    }

    public static int o(byte[] bArr, int i, os5 os5Var, xm0 xm0Var) {
        es5 es5Var = (es5) os5Var;
        int g = g(i, bArr.length, xm0Var, bArr);
        int i2 = xm0Var.b + g;
        while (g < i2) {
            g = e(bArr, g, xm0Var);
            es5Var.f(xm0Var.b);
        }
        if (g == i2) {
            return g;
        }
        g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int p(jt5 jt5Var, int i, byte[] bArr, int i2, int i3, os5 os5Var, xm0 xm0Var) {
        ds5 zza = jt5Var.zza();
        jt5 jt5Var2 = jt5Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        xm0 xm0Var2 = xm0Var;
        int l = l(zza, jt5Var2, bArr2, i2, i4, xm0Var2);
        jt5Var2.h(zza);
        xm0Var2.d = zza;
        os5Var.add(zza);
        while (l < i4) {
            xm0 xm0Var3 = xm0Var2;
            int i5 = i4;
            int e = e(bArr2, l, xm0Var3);
            if (i != xm0Var3.b) {
                break;
            }
            byte[] bArr3 = bArr2;
            jt5 jt5Var3 = jt5Var2;
            ds5 zza2 = jt5Var3.zza();
            l = l(zza2, jt5Var3, bArr3, e, i5, xm0Var3);
            jt5Var2 = jt5Var3;
            bArr2 = bArr3;
            i4 = i5;
            xm0Var2 = xm0Var3;
            jt5Var2.h(zza2);
            xm0Var2.d = zza2;
            os5Var.add(zza2);
        }
        return l;
    }

    public static int q(int i, byte[] bArr, int i2, int i3, ot5 ot5Var, xm0 xm0Var) {
        if ((i >>> 3) == 0) {
            g24.f("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int h = h(bArr, i2, xm0Var);
            ot5Var.d(i, Long.valueOf(xm0Var.a));
            return h;
        }
        if (i4 == 1) {
            ot5Var.d(i, Long.valueOf(j(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int g = g(i2, bArr.length, xm0Var, bArr);
            int i5 = xm0Var.b;
            if (i5 == 0) {
                ot5Var.d(i, ir5.p);
            } else {
                ot5Var.d(i, ir5.l(bArr, g, i5));
            }
            return g + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                ot5Var.d(i, Integer.valueOf(i(i2, bArr)));
                return i2 + 4;
            }
            g24.f("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        ot5 a = ot5.a();
        int i7 = xm0Var.c + 1;
        xm0Var.c = i7;
        s(i7);
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int e = e(bArr, i2, xm0Var);
            int i9 = xm0Var.b;
            if (i9 == i6) {
                i8 = i9;
                i2 = e;
                break;
            }
            i2 = q(i9, bArr, e, i3, a, xm0Var);
            i8 = i9;
        }
        xm0Var.c--;
        if (i2 > i3 || i8 != i6) {
            g24.f("Failed to parse the message.");
            return 0;
        }
        ot5Var.d(i, a);
        return i2;
    }

    public static int r(int i, byte[] bArr, int i2, int i3, xm0 xm0Var) {
        if ((i >>> 3) == 0) {
            g24.f("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return h(bArr, i2, xm0Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return g(i2, bArr.length, xm0Var, bArr) + xm0Var.b;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            g24.f("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = (i & (-8)) | 4;
        int i6 = xm0Var.c + 1;
        xm0Var.c = i6;
        s(i6);
        int i7 = 0;
        while (i2 < i3) {
            i2 = e(bArr, i2, xm0Var);
            i7 = xm0Var.b;
            if (i7 == i5) {
                break;
            }
            i2 = r(i7, bArr, i2, i3, xm0Var);
        }
        xm0Var.c--;
        if (i2 <= i3 && i7 == i5) {
            return i2;
        }
        g24.f("Failed to parse the message.");
        return 0;
    }

    public static void s(int i) {
        if (i < 100) {
            return;
        }
        g24.f("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
