package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jt6 extends sk6 {
    public final /* synthetic */ ms4 p;
    public final /* synthetic */ g86 q;
    public final /* synthetic */ o57 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt6(o57 o57Var, ms4 ms4Var, ms4 ms4Var2, g86 g86Var) {
        super(ms4Var);
        this.p = ms4Var2;
        this.q = g86Var;
        this.r = o57Var;
    }

    @Override // defpackage.sk6
    public final void a() {
        synchronized (this.r.f) {
            try {
                o57 o57Var = this.r;
                ms4 ms4Var = this.p;
                o57Var.e.add(ms4Var);
                t67 t67Var = ms4Var.a;
                lx5 lx5Var = new lx5(o57Var, ms4Var, (byte) 4);
                t67Var.getClass();
                t67Var.b.a(new pk6(ns4.a, lx5Var));
                t67Var.p();
                if (this.r.k.getAndIncrement() > 0) {
                    this.r.b.a("Already connected to the service.", new Object[0]);
                }
                o57.b(this.r, this.q);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
