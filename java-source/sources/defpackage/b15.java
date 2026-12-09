package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b15 {
    public final long a;
    public final float b;
    public final float c;
    public final to4 d;
    public final to4 e;
    public final float f;
    public final bs2 g;
    public final rx3 h;
    public final rx3 i;

    public b15(float f, float f2, long j) {
        this.a = j;
        float f3 = 30.0f * f;
        float max = Math.max(f3, 11.0f * f2);
        this.b = max;
        float f4 = max / f3;
        this.c = 46.0f * f * f4;
        Float valueOf = Float.valueOf(1.0f);
        this.d = new to4(Math.max(2.0f * f, f2 * 1.0f), 0.0f, 0, 0, 30);
        this.e = new to4(Math.max(3.0f * f, 1.4f * f2), 0.0f, 1, 0, 26);
        this.f = 9.0f * f * f4;
        Float valueOf2 = Float.valueOf(0.0f);
        long j2 = b80.k;
        this.g = o63.n(new dm3[]{new dm3(valueOf2, new b80(j2)), new dm3(valueOf, new b80(b80.b(0.42f, j)))}, 0.0f, 1.0f);
        this.h = o63.t(new dm3[]{new dm3(valueOf2, new b80(b80.b(0.5f, j))), new dm3(valueOf, new b80(j2))}, 0L, 1.0f, 8);
        long j3 = b80.b;
        this.i = o63.t(new dm3[]{new dm3(valueOf2, new b80(b80.b(0.22f, j3))), new dm3(Float.valueOf(0.45f), new b80(b80.b(0.22f, j3))), new dm3(valueOf, new b80(j2))}, 0L, 1.0f, 8);
    }
}
