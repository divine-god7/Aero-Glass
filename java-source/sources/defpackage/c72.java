package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c72 {
    public final z83 a = new z83(new b72[16]);
    public final tm3 b = ux5.x(Boolean.FALSE);
    public long c = Long.MIN_VALUE;
    public final tm3 d = ux5.x(Boolean.TRUE);

    public final void a(int i, ih1 ih1Var) {
        ih1Var.e0(-318043801);
        int i2 = (ih1Var.h(this) ? 4 : 2) | i;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            Object P = ih1Var.P();
            ne0 ne0Var = null;
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(null);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            if (((Boolean) this.d.getValue()).booleanValue() || ((Boolean) this.b.getValue()).booleanValue()) {
                ih1Var.d0(-144841960);
                boolean h = ih1Var.h(this);
                Object P2 = ih1Var.P();
                if (h || P2 == g70Var) {
                    P2 = new en0((Object) w83Var, (Object) this, ne0Var, (byte) 3);
                    ih1Var.m0(P2);
                }
                kp0.n((pg1) P2, ih1Var, this);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-143455237);
                ih1Var.q(false);
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pw2(this, i, (byte) 13);
        }
    }
}
