package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class oh4 extends bn2 {
    public Object b;
    public Object c;
    public r83 d;
    public r83 e;
    public pb4 f;
    public final e6 g;
    public final q3 h;

    public oh4() {
        super((byte) 1);
        this.g = new e6(this, (byte) 28);
        y yVar = new y(this, (byte) 9);
        ej4.b(ej4.a);
        synchronized (ej4.c) {
            ej4.h = v70.G0(ej4.h, yVar);
        }
        this.h = new q3(yVar);
    }

    @Override // defpackage.bn2
    public final void a(pb4 pb4Var) {
        this.c = null;
        this.e = null;
    }

    @Override // defpackage.bn2
    public final void b() {
        synchronized (this.a) {
            try {
                this.b = this.c;
                if (this.e == null) {
                    this.d = null;
                } else {
                    r83 r83Var = this.d;
                    if (r83Var == null) {
                        r83 r83Var2 = v64.a;
                        r83Var = new r83();
                        this.d = r83Var;
                    }
                    this.d = this.e;
                    this.e = r83Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bn2
    public final void d() {
        this.h.a();
        this.c = null;
        this.e = null;
        synchronized (this.a) {
            this.f = null;
            this.b = null;
            this.d = null;
        }
    }

    @Override // defpackage.bn2
    public final bg1 m(pb4 pb4Var) {
        pb4 pb4Var2 = this.f;
        if (pb4Var2 != null && !pb4Var2.equals(pb4Var)) {
            cu3.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.f = pb4Var;
        return this.g;
    }

    @Override // defpackage.bn2
    public final void n(v40 v40Var) {
        this.f = null;
        this.c = null;
        this.e = null;
        b();
    }
}
