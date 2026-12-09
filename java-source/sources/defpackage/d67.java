package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d67 extends pv6 {
    public final /* synthetic */ u67 p;

    public d67(u67 u67Var) {
        this.p = u67Var;
    }

    @Override // defpackage.pv6
    public final void a() {
        y67 y67Var = this.p.o;
        y67Var.b.t("unlinkToDeath", new Object[0]);
        y67Var.m.asBinder().unlinkToDeath(y67Var.j, 0);
        y67Var.m = null;
        y67Var.g = false;
    }
}
