package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ay4 {
    public final int a;
    public final f53 b;
    public final bg1 c;
    public ay4 d;
    public long e;
    public long f;
    public long g = Long.MIN_VALUE;
    public final /* synthetic */ by4 h;

    public ay4(by4 by4Var, int i, f53 f53Var, bg1 bg1Var) {
        this.h = by4Var;
        this.a = i;
        this.b = f53Var;
        this.c = bg1Var;
    }

    public final void a(long j, long j2, long j3, long j4, float[] fArr) {
        tz3 f = wj6.f(j, j2, j3, j4, this.h.f, this.b, fArr);
        if (f == null) {
            return;
        }
        this.c.k(f);
    }

    public final void b() {
        by4 by4Var = this.h;
        s73 s73Var = by4Var.a;
        int i = this.a;
        ay4 ay4Var = (ay4) s73Var.g(i);
        if (ay4Var != null) {
            if (ay4Var == this) {
                ay4 ay4Var2 = this.d;
                this.d = null;
                if (ay4Var2 != null) {
                    int d = s73Var.d(i);
                    Object[] objArr = s73Var.c;
                    Object obj = objArr[d];
                    s73Var.b[d] = i;
                    objArr[d] = ay4Var2;
                    return;
                }
                gl2 X = x92.X(this.b.o);
                if (X.I()) {
                    xy3 rectManager = ((n6) jl2.a(X)).getRectManager();
                    rectManager.getClass();
                    if (X.u != -4) {
                        v73 v73Var = rectManager.c;
                        int d2 = rectManager.d(X);
                        long[] jArr = (long[]) v73Var.b;
                        int i2 = d2 + 2;
                        jArr[i2] = jArr[i2] & 8070450532247928831L;
                        return;
                    }
                    return;
                }
                return;
            }
            int d3 = s73Var.d(i);
            Object[] objArr2 = s73Var.c;
            Object obj2 = objArr2[d3];
            s73Var.b[d3] = i;
            objArr2[d3] = ay4Var;
            while (true) {
                ay4 ay4Var3 = ay4Var.d;
                if (ay4Var3 == null) {
                    break;
                }
                if (ay4Var3 == this) {
                    ay4Var.d = this.d;
                    this.d = null;
                    return;
                }
                ay4Var = ay4Var3;
            }
        }
        ay4 ay4Var4 = by4Var.b;
        if (ay4Var4 == this) {
            by4Var.b = ay4Var4.d;
            this.d = null;
            return;
        }
        ay4 ay4Var5 = ay4Var4 != null ? ay4Var4.d : null;
        while (true) {
            ay4 ay4Var6 = ay4Var4;
            ay4Var4 = ay4Var5;
            if (ay4Var4 == null) {
                return;
            }
            if (ay4Var4 == this) {
                if (ay4Var6 != null) {
                    ay4Var6.d = ay4Var4.d;
                }
                this.d = null;
                return;
            }
            ay4Var5 = ay4Var4.d;
        }
    }
}
