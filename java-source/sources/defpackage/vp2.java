package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vp2 {
    public final tm3 A;
    public final tm3 B;
    public au4 a;
    public final ey3 b;
    public final yj4 c;
    public final q72 d;
    public jv4 e;
    public final tm3 f;
    public final tm3 g;
    public ok2 h;
    public final tm3 i;
    public rg j;
    public final tm3 k;
    public final tm3 l;
    public final tm3 m;
    public final tm3 n;
    public final tm3 o;
    public boolean p;
    public final tm3 q;
    public final ld2 r;
    public final tm3 s;
    public final tm3 t;
    public bg1 u;
    public final yg0 v;
    public final yg0 w;
    public final yg0 x;
    public final aa y;
    public long z;

    public vp2(au4 au4Var, ey3 ey3Var, yj4 yj4Var) {
        this.a = au4Var;
        this.b = ey3Var;
        this.c = yj4Var;
        q72 q72Var = new q72((byte) 10);
        rg rgVar = sg.a;
        long j = aw4.b;
        bv4 bv4Var = new bv4(rgVar, j, (aw4) null);
        q72Var.p = bv4Var;
        q72Var.q = new j21(rgVar, bv4Var.b);
        this.d = q72Var;
        Boolean bool = Boolean.FALSE;
        this.f = ux5.x(bool);
        this.g = ux5.x(new ey0(0.0f));
        this.i = ux5.x(null);
        this.k = ux5.x(nu1.o);
        this.l = ux5.x(bool);
        this.m = ux5.x(bool);
        this.n = ux5.x(bool);
        this.o = ux5.x(bool);
        this.p = true;
        this.q = ux5.x(Boolean.TRUE);
        this.r = new ld2(yj4Var);
        this.s = ux5.x(bool);
        this.t = ux5.x(bool);
        this.u = new qf2((byte) 25);
        this.v = new yg0(this, (byte) 1);
        this.w = new yg0(this, (byte) 2);
        this.x = new yg0(this, (byte) 3);
        this.y = x92.g();
        this.z = b80.l;
        this.A = ux5.x(new aw4(j));
        this.B = ux5.x(new aw4(j));
    }

    public final nu1 a() {
        return (nu1) this.k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final ok2 c() {
        ok2 ok2Var = this.h;
        if (ok2Var == null || !ok2Var.e0()) {
            return null;
        }
        return ok2Var;
    }

    public final rv4 d() {
        return (rv4) this.i.getValue();
    }

    public final void e(long j) {
        this.B.setValue(new aw4(j));
    }

    public final void f(long j) {
        this.A.setValue(new aw4(j));
    }
}
