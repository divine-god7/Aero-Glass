package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lu4 {
    public static final f44 g = ux5.w(new sk4(1), new c84(27));
    public final pm3 a;
    public final pm3 b = new pm3(0.0f);
    public final qm3 c = new qm3(0);
    public vy3 d = vy3.e;
    public long e = aw4.b;
    public final tm3 f;

    public lu4(li3 li3Var, float f) {
        this.a = new pm3(f);
        this.f = new tm3(li3Var, o63.y);
    }

    public final void a(li3 li3Var, vy3 vy3Var, int i, int i2) {
        float f = i2 - i;
        this.b.i(f);
        float f2 = vy3Var.a;
        float f3 = vy3Var.b;
        vy3 vy3Var2 = this.d;
        float f4 = vy3Var2.a;
        pm3 pm3Var = this.a;
        if (f2 != f4 || f3 != vy3Var2.b) {
            boolean z = li3Var == li3.o;
            if (z) {
                f2 = f3;
            }
            float f5 = z ? vy3Var.d : vy3Var.c;
            float h = pm3Var.h();
            float f6 = i;
            float f7 = h + f6;
            pm3Var.i(pm3Var.h() + ((f5 <= f7 && (f2 >= h || f5 - f2 <= f6)) ? (f2 >= h || f5 - f2 > f6) ? 0.0f : f2 - h : f5 - f7));
            this.d = vy3Var;
        }
        pm3Var.i(b33.x(pm3Var.h(), 0.0f, f));
        this.c.i(i);
    }
}
