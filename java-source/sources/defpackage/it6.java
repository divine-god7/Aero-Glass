package defpackage;

import android.os.RemoteException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class it6 extends pv6 {
    public final /* synthetic */ byte p = 0;
    public final /* synthetic */ ms4 q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it6(ms4 ms4Var, ms4 ms4Var2, String str, u27 u27Var) {
        super(ms4Var);
        this.s = u27Var;
        this.r = str;
        this.q = ms4Var2;
    }

    @Override // defpackage.pv6
    public final void a() {
        switch (this.p) {
            case u42.s /* 0 */:
                ms4 ms4Var = this.q;
                u27 u27Var = (u27) this.s;
                String str = (String) this.r;
                try {
                    u27Var.a.m.H(u27Var.b, u27.a(u27Var, str), new f17(u27Var, ms4Var, str));
                    return;
                } catch (RemoteException e) {
                    u27.e.s(e, "requestUpdateInfo(%s)", str);
                    ms4Var.a(new RuntimeException(e));
                    return;
                }
            default:
                synchronized (((y67) this.s).f) {
                    try {
                        y67 y67Var = (y67) this.s;
                        ms4 ms4Var2 = this.q;
                        y67Var.e.add(ms4Var2);
                        t67 t67Var = ms4Var2.a;
                        f44 f44Var = new f44(y67Var, ms4Var2, (byte) 22);
                        t67Var.getClass();
                        t67Var.b.a(new pk6(ns4.a, f44Var));
                        t67Var.p();
                        if (((y67) this.s).k.getAndIncrement() > 0) {
                            ((y67) this.s).b.t("Already connected to the service.", new Object[0]);
                        }
                        y67.b((y67) this.s, (pv6) this.r);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it6(y67 y67Var, ms4 ms4Var, ms4 ms4Var2, pv6 pv6Var) {
        super(ms4Var);
        this.s = y67Var;
        this.q = ms4Var2;
        this.r = pv6Var;
    }
}
