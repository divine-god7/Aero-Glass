package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t67 {
    public final Object a = new Object();
    public final t27 b = new t27();
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    public final t67 a(Executor executor, id3 id3Var) {
        this.b.a(new pk6(executor, id3Var));
        p();
        return this;
    }

    public final t67 b(kd3 kd3Var) {
        c(ns4.a, kd3Var);
        return this;
    }

    public final t67 c(Executor executor, kd3 kd3Var) {
        this.b.a(new pk6(executor, kd3Var));
        p();
        return this;
    }

    public final t67 d(Executor executor, td3 td3Var) {
        this.b.a(new pk6(executor, td3Var));
        p();
        return this;
    }

    public final t67 e(Executor executor, oe0 oe0Var) {
        t67 t67Var = new t67();
        this.b.a(new f36(executor, oe0Var, t67Var, (byte) 0));
        p();
        return t67Var;
    }

    public final t67 f(Executor executor, oe0 oe0Var) {
        t67 t67Var = new t67();
        this.b.a(new f36(executor, oe0Var, t67Var, (byte) 1));
        p();
        return t67Var;
    }

    public final Exception g() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    public final Object h() {
        Object obj;
        synchronized (this.a) {
            try {
                o35.z("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new a54(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    public final boolean j() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } finally {
            }
        }
        return z;
    }

    public final t67 k(Executor executor, vp4 vp4Var) {
        t67 t67Var = new t67();
        this.b.a(new me6(executor, vp4Var, t67Var));
        p();
        return t67Var;
    }

    public final void l(Object obj) {
        synchronized (this.a) {
            if (this.c) {
                throw l70.a(this);
            }
            this.c = true;
            this.e = obj;
        }
        this.b.b(this);
    }

    public final boolean m(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(Exception exc) {
        o35.u(exc, "Exception must not be null");
        synchronized (this.a) {
            if (this.c) {
                throw l70.a(this);
            }
            this.c = true;
            this.f = exc;
        }
        this.b.b(this);
    }

    public final void o() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.d = true;
                this.b.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
