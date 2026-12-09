package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ml1 {
    public static final float a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final float f;
    public static final long g;
    public static final long h;

    static {
        float f2 = ip1.a;
        a = 44.0f + vl1.e;
        b = x92.c(4278216396L);
        c = x92.c(4282424575L);
        d = x92.c(4292280341L);
        e = x92.c(4294928737L);
        f = 1.0f;
        g = x92.c(4293454056L);
        h = x92.c(4281874491L);
    }

    public static ll1 a(ih1 ih1Var) {
        long b2;
        long j = ((b80) ih1Var.j(vd0.a)).a;
        boolean z = x92.H(j) > 0.5f;
        t11 t11Var = vl1.a;
        boolean z2 = ih1Var.j(t11Var) != null;
        b80 b80Var = (b80) ih1Var.j(t11Var);
        long b3 = b80Var != null ? b80Var.a : z ? b80.b(0.07f, b80.d) : b80.b(0.06f, b80.b);
        long b4 = b80.b(0.6f, j);
        long b5 = b80.b(0.3f, j);
        if (z2) {
            b2 = z ? h : g;
        } else {
            b2 = b80.b(z ? 0.2f : 0.12f, j);
        }
        long j2 = b2;
        b80 b80Var2 = (b80) ih1Var.j(tw4.a);
        return new ll1(b3, b4, b5, j2, b80Var2 != null ? b80Var2.a : z ? c : b, z ? e : d, z2 ? f : vl1.b);
    }
}
