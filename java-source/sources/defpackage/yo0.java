package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yo0 extends rq4 implements bg1 {
    public Throwable s;
    public byte t;
    public final /* synthetic */ ep0 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo0(ep0 ep0Var, ne0 ne0Var) {
        super(1, ne0Var);
        this.u = ep0Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        return new yo0(this.u, (ne0) obj).t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Throwable th;
        gn4 gn4Var;
        byte b = this.t;
        ep0 ep0Var = this.u;
        bi0 bi0Var = bi0.o;
        try {
        } catch (Throwable th2) {
            e92 d = ep0Var.d();
            this.s = th2;
            this.t = (byte) 2;
            Object b2 = d.b(this);
            if (b2 != bi0Var) {
                obj = b2;
                th = th2;
            }
        }
        if (b == 0) {
            u42.R(obj);
            this.t = (byte) 1;
            obj = ep0Var.i(true, this);
            if (obj == bi0Var) {
                return bi0Var;
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.s;
                u42.R(obj);
                gn4Var = new wx3(th, ((Number) obj).intValue());
                return new dm3(gn4Var, Boolean.TRUE);
            }
            u42.R(obj);
        }
        gn4Var = (gn4) obj;
        return new dm3(gn4Var, Boolean.TRUE);
    }
}
