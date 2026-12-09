package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class wl3 {
    public static final vl3 a;
    public static final il3 b;

    static {
        vl3 vl3Var = new vl3((byte) 0);
        a = vl3Var;
        b = new il3(0, 0, 0, li3.p, 0, 0, 0, c53.z, new ul3(), n63.c(p31.o), vl3Var, pd0.b(0, 0, 0, 0, 15));
    }

    public static final long a(il3 il3Var, int i) {
        int i2 = il3Var.c;
        int i3 = il3Var.b;
        long j = i * (i2 + i3);
        int i4 = -il3Var.f;
        long j2 = ((j + i4) + il3Var.d) - i2;
        int i5 = (int) (il3Var.e == li3.p ? il3Var.i() >> 32 : il3Var.i() & 4294967295L);
        long y = j2 - (i5 - b33.y(il3Var.n.p(i5, i3, i4, r2), 0, i5));
        if (y < 0) {
            return 0L;
        }
        return y;
    }

    public static final jq0 b(int i, zf1 zf1Var, ih1 ih1Var, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        f44 f44Var = jq0.H;
        boolean d = ih1Var.d(i) | ih1Var.c(0.0f) | ih1Var.f(zf1Var);
        Object P = ih1Var.P();
        if (d || P == yb0.a) {
            P = new dh5(i, zf1Var, (byte) 2);
            ih1Var.m0(P);
        }
        jq0 jq0Var = (jq0) ux5.E(objArr, f44Var, (zf1) P, ih1Var, 0);
        jq0Var.G.setValue(zf1Var);
        return jq0Var;
    }
}
