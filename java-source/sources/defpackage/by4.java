package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class by4 {
    public final s73 a;
    public ay4 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public float[] g;

    public by4() {
        s73 s73Var = s82.a;
        this.a = new s73();
        this.c = -1L;
        this.d = 0L;
        this.e = 0L;
    }

    public final void a(ay4 ay4Var, long j, long j2, float[] fArr, long j3) {
        long j4 = ay4Var.g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            ay4Var.g = j3;
            ay4Var.a(ay4Var.e, ay4Var.f, j, j2, fArr);
        }
    }

    public final boolean b(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (t82.a(j2, this.d)) {
            z = false;
        } else {
            this.d = j2;
            z = true;
        }
        if (!t82.a(j, this.e)) {
            this.e = j;
            z = true;
        }
        if (fArr != null) {
            this.g = fArr;
            z = true;
        }
        long j3 = (i << 32) | (i2 & 4294967295L);
        if (j3 == this.f) {
            return z;
        }
        this.f = j3;
        return true;
    }
}
