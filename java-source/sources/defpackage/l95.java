package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l95 {
    public final iv0 a;
    public final /* synthetic */ m95 b;

    public l95(m95 m95Var, iv0 iv0Var) {
        iv0Var.getClass();
        this.b = m95Var;
        this.a = iv0Var;
    }

    public final float a() {
        m95 m95Var = this.b;
        bv0 b = m95Var.b();
        if (b == null || b.e == null) {
            return 0.0f;
        }
        h11 h11Var = (h11) m95Var.a.a();
        if (x92.j(h11Var != null ? h11Var.a : null, b.c)) {
            return this.a.e.h() * m95Var.f.h();
        }
        return 0.0f;
    }

    public final vy3 b() {
        c23 c23Var;
        bv0 b = this.b.b();
        return (b == null || (c23Var = b.e) == null) ? vy3.e : (vy3) c23Var.q;
    }

    public final z8 c() {
        c23 c23Var;
        bv0 b = this.b.b();
        if (b == null || (c23Var = b.e) == null) {
            return null;
        }
        return (z8) c23Var.p;
    }
}
