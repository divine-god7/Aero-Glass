package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class am3 {
    public aa a;
    public d80 b;
    public float c = 1.0f;
    public pk2 d = pk2.o;

    public abstract void a(float f);

    public abstract void b(d80 d80Var);

    public final void c(h01 h01Var, long j, float f, d80 d80Var) {
        if (this.c != f) {
            a(f);
            this.c = f;
        }
        if (!x92.j(this.b, d80Var)) {
            b(d80Var);
            this.b = d80Var;
        }
        pk2 layoutDirection = h01Var.getLayoutDirection();
        if (this.d != layoutDirection) {
            this.d = layoutDirection;
        }
        int i = (int) (j >> 32);
        float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((m04) h01Var.L().o).m(0.0f, 0.0f, intBitsToFloat, intBitsToFloat2);
        if (f > 0.0f) {
            try {
                if (Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f) {
                    f(h01Var);
                }
            } finally {
                ((m04) h01Var.L().o).m(-0.0f, -0.0f, -intBitsToFloat, -intBitsToFloat2);
            }
        }
    }

    public abstract long e();

    public abstract void f(h01 h01Var);
}
