package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class p00 extends f53 implements h00, mk2 {
    public zd0 C;
    public boolean D;

    public static final vy3 e1(p00 p00Var, cb3 cb3Var, v5 v5Var) {
        vy3 vy3Var;
        if (p00Var.B && p00Var.D) {
            cb3 W = x92.W(p00Var);
            if (!cb3Var.k1().B) {
                cb3Var = null;
            }
            if (cb3Var != null && (vy3Var = (vy3) v5Var.a()) != null) {
                return ip6.a(W, cb3Var, vy3Var);
            }
        }
        return null;
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.mk2
    public final void q(ok2 ok2Var) {
        this.D = true;
    }

    @Override // defpackage.h00
    public final Object q0(cb3 cb3Var, v5 v5Var, pe0 pe0Var) {
        Object o = n63.o(new o00(this, cb3Var, v5Var, new c((Object) this, (Object) cb3Var, (Object) v5Var, (byte) 8), null), pe0Var);
        return o == bi0.o ? o : t45.a;
    }
}
