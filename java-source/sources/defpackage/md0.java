package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class md0 {
    public static final s73 a;

    static {
        g34 g34Var = s80.e;
        int i = g34Var.c;
        jd0 jd0Var = new jd0(g34Var, g34Var, 1);
        int i2 = g34Var.c;
        xc3 xc3Var = s80.x;
        int i3 = (xc3Var.c << 6) | i2;
        ld0 ld0Var = new ld0(g34Var, xc3Var, 0);
        int i4 = (i2 << 6) | xc3Var.c;
        ld0 ld0Var2 = new ld0(xc3Var, g34Var, 0);
        s73 s73Var = s82.a;
        s73 s73Var2 = new s73();
        s73Var2.i(i | (i << 6), jd0Var);
        s73Var2.i(i3, ld0Var);
        s73Var2.i(i4, ld0Var2);
        a = s73Var2;
    }
}
