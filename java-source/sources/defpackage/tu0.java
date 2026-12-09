package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public interface tu0 {
    default long A(long j) {
        if (j != 9205357640488583168L) {
            return or4.a(O0(Float.intBitsToFloat((int) (j >> 32))), O0(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default long B0(float f) {
        return z(O0(f));
    }

    default float D(float f) {
        return b() * f;
    }

    default float L0(int i) {
        return i / b();
    }

    default float O0(float f) {
        return f / b();
    }

    default int P(long j) {
        return Math.round(v0(j));
    }

    default float T(long j) {
        if (!mw4.a(lw4.b(j), 4294967296L)) {
            j72.b("Only Sp can convert to Px");
        }
        float[] fArr = ke1.a;
        if (n() < 1.03f) {
            return n() * lw4.c(j);
        }
        je1 a = ke1.a(n());
        if (a != null) {
            return a.b(lw4.c(j));
        }
        return n() * lw4.c(j);
    }

    float b();

    default int d0(float f) {
        float D = D(f);
        if (Float.isInfinite(D)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(D);
    }

    float n();

    default long t0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float D = D(iy0.b(j));
        float D2 = D(iy0.a(j));
        return (Float.floatToRawIntBits(D) << 32) | (Float.floatToRawIntBits(D2) & 4294967295L);
    }

    default float v0(long j) {
        if (!mw4.a(lw4.b(j), 4294967296L)) {
            j72.b("Only Sp can convert to Px");
        }
        return D(T(j));
    }

    default long z(float f) {
        float[] fArr = ke1.a;
        if (n() < 1.03f) {
            return wn4.j(f / n(), 4294967296L);
        }
        je1 a = ke1.a(n());
        return wn4.j(a != null ? a.a(f) : f / n(), 4294967296L);
    }
}
