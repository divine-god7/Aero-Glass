package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iv6 extends sk6 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ Object q;

    public /* synthetic */ iv6(Object obj, byte b) {
        this.p = b;
        this.q = obj;
    }

    @Override // defpackage.sk6
    public final void a() {
        switch (this.p) {
            case u42.s /* 0 */:
                synchronized (((o57) this.q).f) {
                    try {
                        if (((o57) this.q).k.get() > 0 && ((o57) this.q).k.decrementAndGet() > 0) {
                            ((o57) this.q).b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        o57 o57Var = (o57) this.q;
                        if (o57Var.m != null) {
                            o57Var.b.a("Unbind from service.", new Object[0]);
                            o57 o57Var2 = (o57) this.q;
                            o57Var2.a.unbindService(o57Var2.l);
                            o57Var = (o57) this.q;
                            o57Var.g = false;
                            o57Var.m = null;
                            o57Var.l = null;
                        }
                        o57Var.c();
                        return;
                    } finally {
                    }
                }
            default:
                o57 o57Var3 = ((w27) this.q).o;
                o57Var3.b.a("unlinkToDeath", new Object[0]);
                o57Var3.m.asBinder().unlinkToDeath(o57Var3.j, 0);
                o57Var3.m = null;
                o57Var3.g = false;
                return;
        }
    }
}
