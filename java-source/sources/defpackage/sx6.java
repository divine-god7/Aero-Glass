package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sx6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ xx6 p;
    public final /* synthetic */ String q;

    public /* synthetic */ sx6(xx6 xx6Var, String str, byte b) {
        this.o = b;
        this.p = xx6Var;
        this.q = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        xx6 xx6Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                xw6 xw6Var = xx6Var.x;
                xw6Var.G();
                String str = this.q;
                if (xw6Var.T(str).c == xe6.s) {
                    xx6Var.d().B.b(str, "[sgtm] bundling and queuing sgtm events on retrieving. appId");
                    int Z = xx6Var.f0().Z(str, xc6.r0);
                    for (int i = 0; i < Z && xx6Var.H(str, 0L); i++) {
                    }
                    xx6Var.b().getClass();
                    xx6Var.s(str, System.currentTimeMillis());
                    break;
                }
                break;
            default:
                da6 da6Var = xx6Var.q;
                xx6.V(da6Var);
                da6Var.C0(this.q, "event_dropped_count", "event_cardinality_exceeded", 1L, 0L);
                break;
        }
    }
}
