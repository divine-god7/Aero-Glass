package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ym5 extends km5 {
    public final ls4 b;
    public final ms4 c;
    public final av6 d;

    public ym5(int i, ls4 ls4Var, ms4 ms4Var, av6 av6Var) {
        super(i);
        this.c = ms4Var;
        this.b = ls4Var;
        this.d = av6Var;
        if (i == 2 && ls4Var.b) {
            kp.q("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // defpackage.km5
    public final boolean a(em5 em5Var) {
        return this.b.b;
    }

    @Override // defpackage.km5
    public final j61[] b(em5 em5Var) {
        return this.b.a;
    }

    @Override // defpackage.km5
    public final void c(Status status) {
        this.d.getClass();
        this.c.a(status.q != null ? new s14(status) : new ih(status));
    }

    @Override // defpackage.km5
    public final void d(Exception exc) {
        this.c.a(exc);
    }

    @Override // defpackage.km5
    public final void e(em5 em5Var) {
        ms4 ms4Var = this.c;
        try {
            ls4 ls4Var = this.b;
            ((k04) ((ls4) ls4Var.d).d).accept(em5Var.e, ms4Var);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            c(km5.g(e2));
        } catch (RuntimeException e3) {
            ms4Var.a(e3);
        }
    }

    @Override // defpackage.km5
    public final void f(c23 c23Var, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) c23Var.q;
        ms4 ms4Var = this.c;
        map.put(ms4Var, valueOf);
        t67 t67Var = ms4Var.a;
        q72 q72Var = new q72(c23Var, ms4Var, false, (byte) 28);
        t67Var.getClass();
        t67Var.b.a(new pk6(ns4.a, q72Var));
        t67Var.p();
    }
}
