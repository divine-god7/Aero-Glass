package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class hv0 {
    public static final t11 a = new t11(new oc0((byte) 8), (byte) 1);

    public static g53 a(g53 g53Var, gv0 gv0Var, boolean z, iv0 iv0Var, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        float f = (i & 4) != 0 ? 0.6f : 0.25f;
        g53Var.getClass();
        return gv0Var == null ? g53Var : g53Var.f(new a62(gv0Var, z, f, iv0Var));
    }

    public static final vy3 b(cb3 cb3Var) {
        long j = cb3Var.q;
        return o35.g(cb3Var.j(0L), cb3Var.j((Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32)));
    }
}
