package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r43 {
    public static r43 h;
    public final pk2 a;
    public final iw4 b;
    public final wu0 c;
    public final od1 d;
    public final iw4 e;
    public float f = Float.NaN;
    public float g = Float.NaN;

    public r43(pk2 pk2Var, iw4 iw4Var, wu0 wu0Var, od1 od1Var) {
        this.a = pk2Var;
        this.b = iw4Var;
        this.c = wu0Var;
        this.d = od1Var;
        this.e = tn4.f(iw4Var, pk2Var);
    }

    public final long a(int i, long j) {
        int i2;
        float f = this.g;
        float f2 = this.f;
        int i3 = 1;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = s43.a;
            iw4 iw4Var = this.e;
            s31 s31Var = s31.o;
            od1 od1Var = this.d;
            wu0 wu0Var = this.c;
            ca caVar = new ca(new ga(str, iw4Var, s31Var, s31Var, od1Var, wu0Var, false), 1, 1, pd0.b(0, 0, 0, 0, 15));
            i3 = 1;
            float f3 = new ca(new ga(s43.b, iw4Var, s31Var, s31Var, this.d, wu0Var, true), 2, 1, pd0.b(0, 0, 0, 0, 15)).f;
            float f4 = caVar.f;
            float f5 = f3 - f4;
            this.g = f4;
            this.f = f5;
            f2 = f5;
            f = f4;
        }
        if (i != i3) {
            int round = Math.round((f2 * (i - 1)) + f);
            i2 = round >= 0 ? round : 0;
            int g = od0.g(j);
            if (i2 > g) {
                i2 = g;
            }
        } else {
            i2 = od0.i(j);
        }
        return pd0.a(od0.j(j), od0.h(j), i2, od0.g(j));
    }
}
