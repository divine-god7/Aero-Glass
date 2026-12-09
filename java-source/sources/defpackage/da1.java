package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class da1 implements ca1 {
    public float o;
    public float p;

    @Override // defpackage.ca1
    public long a(float f) {
        return ((long) ((((float) Math.log(this.o / Math.abs(f))) * 1000.0f) / this.p)) * 1000000;
    }

    @Override // defpackage.ca1
    public float b() {
        return this.o;
    }

    @Override // defpackage.ca1
    public float c(float f, float f2) {
        if (Math.abs(f2) <= this.o) {
            return f;
        }
        double log = Math.log(Math.abs(r1 / f2));
        float f3 = this.p;
        return ((f2 / f3) * ((float) Math.exp((f3 * ((log / f3) * 1000.0d)) / 1000.0d))) + (f - (f2 / f3));
    }

    @Override // defpackage.ca1
    public float d(float f, long j) {
        return f * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.p));
    }

    @Override // defpackage.ca1
    public float e(float f, float f2, long j) {
        float f3 = this.p;
        return ((f2 / f3) * ((float) Math.exp((f3 * (j / 1000000)) / 1000.0f))) + (f - (f2 / f3));
    }

    public float f(int i) {
        return (this.p * (i - 1)) + (this.o * i);
    }
}
