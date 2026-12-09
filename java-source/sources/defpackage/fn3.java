package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fn3 implements zc0 {
    public final c54 o;
    public final String p;
    public final pg1 q;
    public final gr4 r = new gr4(new e9(this, (byte) 20));

    public fn3(c54 c54Var, String str, pg1 pg1Var) {
        this.o = c54Var;
        this.p = str;
        this.q = pg1Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        gr4 gr4Var = this.r;
        if (gr4Var.a()) {
            ((b54) gr4Var.getValue()).close();
        }
    }

    @Override // defpackage.zc0
    public final Object m(boolean z, pg1 pg1Var, pe0 pe0Var) {
        en3 en3Var = (en3) pe0Var.g().q(en3.p);
        dn3 dn3Var = en3Var != null ? en3Var.o : null;
        if (dn3Var != null) {
            return pg1Var.f(dn3Var, pe0Var);
        }
        dn3 dn3Var2 = new dn3(this.q, (b54) this.r.getValue());
        return kp0.Z(new en3(dn3Var2), new h9(pg1Var, dn3Var2, null, (byte) 12), pe0Var);
    }
}
