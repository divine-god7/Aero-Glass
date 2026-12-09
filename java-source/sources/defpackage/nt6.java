package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nt6 extends tw5 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ hv6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nt6(hv6 hv6Var, cm6 cm6Var, byte b) {
        super(cm6Var);
        this.e = b;
        this.f = hv6Var;
    }

    @Override // defpackage.tw5
    public final void a() {
        byte b = this.e;
        hv6 hv6Var = this.f;
        switch (b) {
            case u42.s /* 0 */:
                hv6Var.G();
                if (hv6Var.j0()) {
                    gf6 gf6Var = ((ui6) hv6Var.o).t;
                    ui6.m(gf6Var);
                    gf6Var.B.a("Inactivity, disconnecting from the service");
                    hv6Var.Z();
                    break;
                }
                break;
            default:
                gf6 gf6Var2 = ((ui6) hv6Var.o).t;
                ui6.m(gf6Var2);
                gf6Var2.w.a("Tasks have been queued for a long time");
                break;
        }
    }
}
