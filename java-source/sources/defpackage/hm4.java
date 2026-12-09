package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hm4 extends c85 {
    public final l14 b;
    public final k5 c;
    public final c23 d;
    public final sl4 e;
    public final kn4 f;
    public final kn4 g;
    public final vf3 h;
    public final ay3 i;
    public final kn4 j;
    public final kn4 k;

    public hm4(d94 d94Var, gp gpVar, zn znVar, l14 l14Var, k5 k5Var, c23 c23Var, sl4 sl4Var) {
        ha1 ha1Var;
        Object obj;
        d94Var.getClass();
        gpVar.getClass();
        znVar.getClass();
        k5Var.getClass();
        this.b = l14Var;
        this.c = k5Var;
        this.d = c23Var;
        this.e = sl4Var;
        kn4 f = o35.f("");
        this.f = f;
        byte b = 0;
        kn4 f2 = o35.f(Boolean.valueOf(o35.y(d94Var.e.o, "android.permission.READ_CONTACTS") == 0));
        this.g = f2;
        this.h = new vf3(d94Var, (byte) 11);
        tk0 tk0Var = d94Var.h;
        ne0 ne0Var = null;
        if (tk0Var != null) {
            kp0.M(tk0Var.d, tk0Var.c, new sk0(tk0Var, System.currentTimeMillis(), null), 2);
        }
        ha1 H = b33.H(new ra1(new ha1[]{f, new va1(new ha1[]{f, new va1(new ya1(d94Var.a.g, (byte) 1), d94Var, (byte) 3), d94Var.b.e, (tk0Var == null || (ha1Var = tk0Var.i) == null) ? new zm(null, (byte) 2) : ha1Var}, new c94(d94Var, null), (byte) 1), new nb1(new fd(znVar.d, (byte) 14), (sl4Var == null || (obj = sl4Var.d) == null) ? new zm(s31.o, (byte) 2) : obj, new dm4(3, ne0Var, b), b), f2, new ya1(gpVar.g, (byte) 1)}, new gm4(null), (byte) 2), vw0.a);
        i70 D = x92.D(this);
        fn4 fn4Var = new fn4(5000L, Long.MAX_VALUE);
        f94 f94Var = f94.h;
        gi4 gi4Var = gi4.p;
        this.i = or4.d0(H, D, fn4Var, new bm4("", f94Var, gi4Var, gi4Var, false, null, null));
        kn4 f3 = o35.f(null);
        this.j = f3;
        this.k = f3;
    }

    public final void X() {
        this.j.j(null);
    }

    public final void Y(String str) {
        str.getClass();
        kn4 kn4Var = this.f;
        kn4Var.getClass();
        kn4Var.k(null, str);
    }

    public final void Z() {
        kn4 kn4Var = this.f;
        kn4Var.getClass();
        kn4Var.k(null, "");
        this.j.j(null);
    }
}
