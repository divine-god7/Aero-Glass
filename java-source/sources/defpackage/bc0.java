package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bc0 implements fy3 {
    public final /* synthetic */ kc0 o;
    public final /* synthetic */ k63 p;

    public bc0(kc0 kc0Var, k63 k63Var) {
        this.o = kc0Var;
        this.p = k63Var;
    }

    @Override // defpackage.fy3
    public final ja2 a(ey3 ey3Var, Object obj) {
        ja2 ja2Var;
        kc0 kc0Var = this.o;
        kc0 kc0Var2 = kc0Var instanceof fy3 ? kc0Var : null;
        ja2 ja2Var2 = ja2.o;
        if (kc0Var2 == null || (ja2Var = kc0Var2.a(ey3Var, obj)) == null) {
            ja2Var = ja2Var2;
        }
        if (ja2Var != ja2Var2) {
            return ja2Var;
        }
        k63 k63Var = this.p;
        k63Var.f = v70.G0(k63Var.f, new dm3(ey3Var, obj));
        return ja2.p;
    }

    @Override // defpackage.fy3
    public final void c(Object obj) {
    }

    @Override // defpackage.fy3
    public final void b() {
    }
}
