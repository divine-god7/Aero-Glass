package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class b80 {
    public static final long b = x92.c(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;
    public static final long k;
    public static final long l;
    public static final /* synthetic */ int m = 0;
    public final long a;

    static {
        x92.c(4282664004L);
        c = x92.c(4287137928L);
        x92.c(4291611852L);
        d = x92.c(4294967295L);
        e = x92.c(4294901760L);
        f = x92.c(4278255360L);
        g = x92.c(4278190335L);
        h = x92.c(4294967040L);
        i = x92.c(4278255615L);
        j = x92.c(4294902015L);
        k = x92.b(0);
        float[] fArr = s80.a;
        l = x92.a(0.0f, 0.0f, 0.0f, 0.0f, s80.u);
    }

    public /* synthetic */ b80(long j2) {
        this.a = j2;
    }

    public static final long a(long j2, q80 q80Var) {
        ld0 ld0Var;
        q80 e2 = e(j2);
        int i2 = e2.c;
        int i3 = q80Var.c;
        if ((i2 | i3) < 0) {
            ld0Var = n63.p(e2, q80Var);
        } else {
            s73 s73Var = md0.a;
            int i4 = i2 | (i3 << 6);
            Object b2 = s73Var.b(i4);
            if (b2 == null) {
                b2 = n63.p(e2, q80Var);
                s73Var.i(i4, b2);
            }
            ld0Var = (ld0) b2;
        }
        return ld0Var.a(j2);
    }

    public static long b(float f2, long j2) {
        return x92.a(g(j2), f(j2), d(j2), f2, e(j2));
    }

    public static final float c(long j2) {
        float f2;
        float f3;
        if ((63 & j2) == 0) {
            f2 = (float) ho4.f((j2 >>> 56) & 255);
            f3 = 255.0f;
        } else {
            f2 = (float) ho4.f((j2 >>> 6) & 1023);
            f3 = 1023.0f;
        }
        return f2 / f3;
    }

    public static final float d(long j2) {
        int i2;
        int i3;
        int i4;
        float f2;
        if ((63 & j2) == 0) {
            return ((float) ho4.f((j2 >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 16) & 65535);
        int i5 = 32768 & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i7 + 1056964608);
                f2 = z91.a;
                float f3 = intBitsToFloat - f2;
                return i5 == 0 ? f3 : -f3;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final q80 e(long j2) {
        float[] fArr = s80.a;
        return s80.y[(int) (j2 & 63)];
    }

    public static final float f(long j2) {
        int i2;
        int i3;
        int i4;
        float f2;
        if ((63 & j2) == 0) {
            return ((float) ho4.f((j2 >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 32) & 65535);
        int i5 = 32768 & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i7 + 1056964608);
                f2 = z91.a;
                float f3 = intBitsToFloat - f2;
                return i5 == 0 ? f3 : -f3;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final float g(long j2) {
        int i2;
        int i3;
        int i4;
        float f2;
        if ((63 & j2) == 0) {
            return ((float) ho4.f((j2 >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 48) & 65535);
        int i5 = 32768 & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i7 + 1056964608);
                f2 = z91.a;
                float f3 = intBitsToFloat - f2;
                return i5 == 0 ? f3 : -f3;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static String h(long j2) {
        float g2 = g(j2);
        float f2 = f(j2);
        float d2 = d(j2);
        float c2 = c(j2);
        String str = e(j2).a;
        StringBuilder r = ru3.r("Color(", g2, ", ", f2, ", ");
        ge.r(r, d2, ", ", c2, ", ");
        return ru3.q(r, str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b80) {
            return this.a == ((b80) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return h(this.a);
    }
}
