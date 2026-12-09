package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v03 extends zq3 {
    public final /* synthetic */ byte p;
    public final Object q;

    public /* synthetic */ v03(Object obj, byte b) {
        this.p = b;
        this.q = obj;
    }

    @Override // defpackage.zq3
    public float a(e22 e22Var) {
        bg1 bg1Var;
        int x0;
        yj3 snapshotObserver;
        int x02;
        switch (this.p) {
            case u42.s /* 0 */:
                pg1 pg1Var = e22Var.a;
                if (pg1Var != null) {
                    return ((Number) pg1Var.f(this, Float.valueOf(Float.NaN))).floatValue();
                }
                u03 u03Var = (u03) this.q;
                if (u03Var.C) {
                    return Float.NaN;
                }
                ez3 ez3Var = new ez3();
                ez3Var.o = u03Var;
                while (true) {
                    y44 y44Var = ((u03) ez3Var.o).E;
                    float f = (y44Var == null || (x02 = aq.x0(y44Var.b, e22Var)) < 0) ? Float.NaN : y44Var.c[x02];
                    boolean isNaN = Float.isNaN(f);
                    Object obj = ez3Var.o;
                    if (!isNaN) {
                        ((u03) obj).y0(u03Var.N0(), e22Var);
                        return e22Var.a(f, ((u03) ez3Var.o).K0(), u03Var.K0());
                    }
                    u03 u03Var2 = (u03) obj;
                    pg1 pg1Var2 = u03Var2.v;
                    if (pg1Var2 != null && (bg1Var = u03Var2.w) != null && ((Boolean) bg1Var.k(e22Var)).booleanValue()) {
                        u03 u03Var3 = (u03) ez3Var.o;
                        q83 q83Var = u03Var3.y;
                        if (q83Var == null) {
                            long[] jArr = u64.a;
                            q83Var = new q83();
                            u03Var3.y = q83Var;
                        }
                        Object g = q83Var.g(e22Var);
                        if (g == null) {
                            g = new cr3(u03Var3.R0(), u03Var3, e22Var);
                            q83Var.m(e22Var, g);
                        }
                        cr3 cr3Var = (cr3) g;
                        cr3Var.o = u03Var3.R0();
                        wj3 wj3Var = u03Var.N0().B;
                        if (wj3Var != null && (snapshotObserver = ((n6) wj3Var).getSnapshotObserver()) != null) {
                            snapshotObserver.a.d(cr3Var, u03.H, new c((Object) pg1Var2, (Object) ez3Var, (Object) e22Var, (byte) 29));
                        }
                        ((u03) ez3Var.o).y0(u03Var.N0(), e22Var);
                        y44 y44Var2 = ((u03) ez3Var.o).E;
                        float f2 = (y44Var2 == null || (x0 = aq.x0(y44Var2.b, e22Var)) < 0) ? Float.NaN : y44Var2.c[x0];
                        if (!Float.isNaN(f2)) {
                            return e22Var.a(f2, ((u03) ez3Var.o).K0(), u03Var.K0());
                        }
                    }
                    u03 S0 = ((u03) ez3Var.o).S0();
                    if (S0 == null) {
                        ((u03) ez3Var.o).y0(u03Var.N0(), e22Var);
                        return Float.NaN;
                    }
                    ez3Var.o = S0;
                }
                break;
            default:
                return super.a(e22Var);
        }
    }

    @Override // defpackage.tu0
    public final float b() {
        byte b = this.p;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                return ((u03) obj).b();
            default:
                return ((n6) obj).getDensity().b();
        }
    }

    @Override // defpackage.zq3
    public final ok2 c() {
        byte b = this.p;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                u03 u03Var = (u03) obj;
                ok2 K0 = u03Var.C ? null : u03Var.K0();
                if (K0 == null) {
                    u03Var.N0().U.b();
                }
                return K0;
            default:
                return ((n6) obj).getRoot().T.d;
        }
    }

    @Override // defpackage.zq3
    public final pk2 e() {
        byte b = this.p;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                return ((u03) obj).getLayoutDirection();
            default:
                return ((n6) obj).getLayoutDirection();
        }
    }

    @Override // defpackage.zq3
    public final int g() {
        byte b = this.p;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                return ((u03) obj).q0();
            default:
                return ((n6) obj).getRoot().U.p.o;
        }
    }

    @Override // defpackage.tu0
    public final float n() {
        byte b = this.p;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                return ((u03) obj).n();
            default:
                return ((n6) obj).getDensity().n();
        }
    }
}
