package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class pf5 {
    public static final s73 a;
    public static final nf5[] b;

    static {
        s73 s73Var = new s73(8);
        nf5.a.getClass();
        of5 of5Var = mf5.g;
        s73Var.i(1, of5Var);
        of5 of5Var2 = mf5.f;
        s73Var.i(2, of5Var2);
        of5 of5Var3 = mf5.b;
        s73Var.i(4, of5Var3);
        of5 of5Var4 = mf5.d;
        s73Var.i(8, of5Var4);
        of5 of5Var5 = mf5.h;
        s73Var.i(16, of5Var5);
        of5 of5Var6 = mf5.e;
        s73Var.i(32, of5Var6);
        of5 of5Var7 = mf5.i;
        s73Var.i(64, of5Var7);
        of5 of5Var8 = mf5.c;
        s73Var.i(128, of5Var8);
        a = s73Var;
        b = new nf5[]{of5Var, of5Var2, of5Var3, of5Var7, of5Var5, of5Var6, of5Var4, mf5.j, of5Var8};
    }

    public static final void a(s03 s03Var, o72 o72Var, long j, int i, int i2) {
        if (pk4.d(j, -1L)) {
            return;
        }
        s03Var.a(o72Var.b, (int) ((j >>> 48) & 65535));
        s03Var.a(o72Var.c, (int) ((j >>> 32) & 65535));
        s03Var.a(o72Var.d, i - ((int) ((j >>> 16) & 65535)));
        s03Var.a(o72Var.e, i2 - ((int) (j & 65535)));
    }
}
