package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v27 extends pv6 {
    public final /* synthetic */ y67 p;

    public v27(y67 y67Var) {
        this.p = y67Var;
    }

    @Override // defpackage.pv6
    public final void a() {
        synchronized (this.p.f) {
            try {
                if (this.p.k.get() > 0 && this.p.k.decrementAndGet() > 0) {
                    this.p.b.t("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                y67 y67Var = this.p;
                if (y67Var.m != null) {
                    y67Var.b.t("Unbind from service.", new Object[0]);
                    y67 y67Var2 = this.p;
                    y67Var2.a.unbindService(y67Var2.l);
                    y67Var = this.p;
                    y67Var.g = false;
                    y67Var.m = null;
                    y67Var.l = null;
                }
                y67Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
