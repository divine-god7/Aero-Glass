package defpackage;

import defpackage.e0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class p1 extends wb1 implements Runnable {
    public static final /* synthetic */ int v = 0;
    public bt2 t;
    public Object u;

    public p1(bt2 bt2Var, Object obj) {
        bt2Var.getClass();
        this.t = bt2Var;
        this.u = obj;
    }

    public static n1 y(bt2 bt2Var, iq iqVar, Executor executor) {
        n1 n1Var = new n1(bt2Var, iqVar);
        bt2Var.a(n1Var, x77.a(executor, n1Var));
        return n1Var;
    }

    public void A(Object obj) {
        w((bt2) obj);
    }

    @Override // defpackage.e0
    public final void m() {
        bt2 bt2Var = this.t;
        if ((bt2Var != null) & (this.valueField instanceof e0.a)) {
            bt2Var.cancel(x());
        }
        this.t = null;
        this.u = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bt2 bt2Var = this.t;
        Object obj = this.u;
        if (((this.valueField instanceof e0.a) | (bt2Var == null)) || (obj == null)) {
            return;
        }
        this.t = null;
        if (bt2Var.isCancelled()) {
            w(bt2Var);
            return;
        }
        try {
            try {
                Object z = z(obj, ny6.a(bt2Var));
                this.u = null;
                A(z);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    v(th);
                } finally {
                    this.u = null;
                }
            }
        } catch (Error e) {
            v(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            v(e2.getCause());
        } catch (Exception e3) {
            v(e3);
        }
    }

    @Override // defpackage.e0
    public final String t() {
        String str;
        bt2 bt2Var = this.t;
        Object obj = this.u;
        String t = super.t();
        if (bt2Var != null) {
            str = "inputFuture=[" + bt2Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (t != null) {
                return str.concat(t);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    public Object z(Object obj, Object obj2) {
        iq iqVar = (iq) obj;
        bt2 apply = iqVar.apply(obj2);
        uy5.e(apply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", iqVar);
        return apply;
    }
}
