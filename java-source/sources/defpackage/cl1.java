package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class cl1 {
    public final float a;
    public final float b;
    public final ri1 c;
    public final long d;
    public final tm3 e;
    public final tm3 f;
    public final pm3 g;
    public final ov0 h;
    public boolean i;

    public cl1(float f, float f2, ri1 ri1Var, long j) {
        ri1Var.getClass();
        this.a = f;
        this.b = f2;
        this.c = ri1Var;
        this.d = j;
        int i = yi1.d;
        this.e = ux5.x(yi1.c(f2, f, ri1Var, j));
        this.f = ux5.x(null);
        this.g = new pm3(1.0f);
        this.h = mj4.b(new lh1(this, (byte) 1));
    }

    public final bl1 a() {
        bl1 bl1Var = (bl1) this.f.getValue();
        tm3 tm3Var = this.e;
        if (bl1Var != null) {
            pm3 pm3Var = this.g;
            if (pm3Var.h() >= 1.0f) {
                bl1Var = null;
            }
            if (bl1Var != null) {
                bl1 bl1Var2 = (bl1) tm3Var.getValue();
                float h = pm3Var.h();
                long G = x92.G(bl1Var.a, bl1Var2.a, h);
                long G2 = x92.G(bl1Var.b, bl1Var2.b, h);
                float f = bl1Var.c;
                float f2 = f + ((bl1Var2.c - f) * h);
                float f3 = bl1Var.d;
                return new bl1(G, G2, f2, ((bl1Var2.d - f3) * h) + f3);
            }
        }
        return (bl1) tm3Var.getValue();
    }

    public final boolean b(Float f) {
        float floatValue = f != null ? f.floatValue() : this.b;
        boolean z = this.i;
        int i = yi1.d;
        float f2 = this.a;
        ri1 ri1Var = this.c;
        long j = this.d;
        bl1 c = yi1.c(floatValue, f2, ri1Var, j);
        tm3 tm3Var = this.e;
        long j2 = ((bl1) tm3Var.getValue()).a;
        if (z && ri1Var == ri1.o) {
            long j3 = c.a;
            int i2 = b80.m;
            if (!g45.a(j3, j2)) {
                boolean a = g45.a(j2, yi1.b);
                if (g45.a(yi1.c(a ? 1.25f * floatValue : floatValue / 1.25f, f2, ri1Var, j).a, j2)) {
                    c = yi1.c(floatValue, f2, a ? ri1.p : ri1.q, j);
                }
            }
        }
        this.i = this.i || f != null;
        long j4 = c.a;
        long j5 = ((bl1) tm3Var.getValue()).a;
        int i3 = b80.m;
        boolean a2 = g45.a(j4, j5);
        boolean z2 = !a2;
        if (!a2) {
            this.f.setValue(a());
            this.g.i(0.0f);
        }
        tm3Var.setValue(c);
        return z2;
    }
}
