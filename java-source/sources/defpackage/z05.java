package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z05 {
    public final long a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final boolean i;
    public final boolean j;
    public final float k;

    public z05(long j, long j2, float f, float f2, float f3, float f4, int i) {
        j2 = (i & 2) != 0 ? j : j2;
        float f5 = (i & 8) != 0 ? 260.0f : 140.0f;
        f2 = (i & 16) != 0 ? f + f5 : f2;
        f3 = (i & 32) != 0 ? f2 : f3;
        f4 = (i & 64) != 0 ? f3 : f4;
        float f6 = 300.0f + f4;
        boolean z = (i & 256) == 0;
        float f7 = (i & 1024) != 0 ? f5 : 480.0f;
        this.a = j;
        this.b = j2;
        this.c = f;
        this.d = f5;
        this.e = f2;
        this.f = f3;
        this.g = f4;
        this.h = f6;
        this.i = z;
        this.j = true;
        this.k = f7;
    }

    public final long a(float f) {
        return a43.c(this.a, this.b, nz5.d(nz5.i(f, this.e, this.f)));
    }
}
