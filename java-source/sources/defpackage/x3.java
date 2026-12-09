package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x3 implements qh1 {
    public final la0 o;
    public final la0 p;
    public volatile ln0 q;
    public final Object r = new Object();

    public x3(la0 la0Var) {
        this.o = la0Var;
        this.p = la0Var;
    }

    @Override // defpackage.qh1
    public final Object d() {
        if (this.q == null) {
            synchronized (this.r) {
                try {
                    if (this.q == null) {
                        la0 la0Var = this.o;
                        t3 t3Var = new t3(this.p, (byte) 0);
                        h85 g = la0Var.g();
                        nk0 g2 = wn4.g(la0Var);
                        g2.getClass();
                        y8 y8Var = new y8(g, t3Var, g2);
                        o60 a = fz3.a(v3.class);
                        String b = a.b();
                        if (b == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        this.q = ((v3) y8Var.f(a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b))).b;
                    }
                } finally {
                }
            }
        }
        return this.q;
    }
}
