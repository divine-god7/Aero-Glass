package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n70 {
    public static final long h;
    public final long a;
    public final c b;
    public final ql0 c;
    public final i10 d;
    public final Object e;
    public boolean f;
    public final zm4 g;

    static {
        g70 g70Var = q11.p;
        h = u42.T(250, s11.MILLISECONDS);
    }

    public n70(me0 me0Var, th0 th0Var, c cVar, ql0 ql0Var) {
        me0Var.getClass();
        th0Var.getClass();
        this.a = h;
        this.b = cVar;
        this.c = ql0Var;
        this.d = e44.g(-1, 6, null);
        this.e = new Object();
        this.g = kp0.M(me0Var, th0Var, new m70(this, null, (byte) 0), 2);
    }

    public final void a() {
        synchronized (this.e) {
            this.f = true;
        }
        pb4.v(this.d);
        this.g.e(null);
    }

    public final void b() {
        this.d.c(t45.a);
    }
}
