package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gm5 implements hx {
    public final bh o;
    public final kh p;
    public d32 q = null;
    public Set r = null;
    public boolean s = false;
    public final /* synthetic */ mt1 t;

    public gm5(mt1 mt1Var, bh bhVar, kh khVar) {
        this.t = mt1Var;
        this.o = bhVar;
        this.p = khVar;
    }

    public final void a(ed0 ed0Var) {
        em5 em5Var = (em5) this.t.j.get(this.p);
        if (em5Var != null) {
            em5Var.q(ed0Var);
        }
    }

    @Override // defpackage.hx
    public final void f(ed0 ed0Var) {
        this.t.m.post(new m30(this, ed0Var, false, (byte) 4));
    }
}
