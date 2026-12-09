package defpackage;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class e0<V> extends f0<V> {

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static final class a {
        static final a c;
        static final a d;
        final boolean a;
        final Throwable b;

        static {
            if (f0.q) {
                d = null;
                c = null;
            } else {
                d = new a(null, false);
                c = new a(null, true);
            }
        }

        public a(Throwable th, boolean z) {
            this.a = z;
            this.b = th;
        }
    }

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static final class b<V> implements Runnable {
        final e0<V> o;
        final bt2 p;

        public b(e0 e0Var, bt2 bt2Var) {
            this.o = e0Var;
            this.p = bt2Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.o.valueField != this) {
                return;
            }
            if (f0.h(this.o, this, e0.r(this.p))) {
                e0.o(this.o, false);
            }
        }
    }

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public interface e<V> extends bt2 {
    }

    public static void o(e0 e0Var, boolean z) {
        d dVar = null;
        while (true) {
            e0Var.j();
            if (z) {
                z = false;
            }
            e0Var.m();
            d dVar2 = dVar;
            d i = e0Var.i(d.c);
            d dVar3 = dVar2;
            while (i != null) {
                d dVar4 = i.next;
                i.next = dVar3;
                dVar3 = i;
                i = dVar4;
            }
            while (dVar3 != null) {
                dVar = dVar3.next;
                Runnable runnable = dVar3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof b) {
                    b bVar = (b) runnable;
                    e0Var = bVar.o;
                    if (e0Var.valueField == bVar && f0.h(e0Var, bVar, r(bVar.p))) {
                        break;
                    }
                } else {
                    Executor executor = dVar3.b;
                    Objects.requireNonNull(executor);
                    p(runnable, executor);
                }
                dVar3 = dVar;
            }
            return;
        }
    }

    public static void p(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            f0.p.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object q(Object obj) {
        if (obj instanceof a) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((a) obj).b);
            throw cancellationException;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).a);
        }
        if (obj == f0.o) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object r(bt2 bt2Var) {
        Object obj;
        Throwable b2;
        if (bt2Var instanceof e) {
            Object obj2 = ((e0) bt2Var).valueField;
            if (obj2 instanceof a) {
                a aVar = (a) obj2;
                if (aVar.a) {
                    obj2 = aVar.b != null ? new a(aVar.b, false) : a.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((bt2Var instanceof l92) && (b2 = ((l92) bt2Var).b()) != null) {
            return new c(b2);
        }
        boolean isCancelled = bt2Var.isCancelled();
        boolean z = true;
        if ((!f0.q) && isCancelled) {
            a aVar2 = a.d;
            Objects.requireNonNull(aVar2);
            return aVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = bt2Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error | Exception e2) {
                return new c(e2);
            } catch (CancellationException e3) {
                if (isCancelled) {
                    return new a(e3, false);
                }
                return new c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + bt2Var, e3));
            } catch (ExecutionException e4) {
                if (!isCancelled) {
                    return new c(e4.getCause());
                }
                return new a(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + bt2Var, e4), false);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!isCancelled) {
            return obj == null ? f0.o : obj;
        }
        return new a(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + bt2Var), false);
    }

    @Override // defpackage.bt2
    public void a(Runnable runnable, Executor executor) {
        d dVar;
        if (executor == null) {
            kp.t("Executor was null.");
        }
        if (!isDone() && (dVar = this.listenersField) != d.c) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.next = dVar;
                if (g(dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.listenersField;
                }
            } while (dVar != d.c);
        }
        p(runnable, executor);
    }

    @Override // defpackage.l92
    public final Throwable b() {
        if (!(this instanceof e)) {
            return null;
        }
        Object obj = this.valueField;
        if (obj instanceof c) {
            return ((c) obj).a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        a aVar;
        Object obj = this.valueField;
        if (!(obj == null) && !(obj instanceof b)) {
            return false;
        }
        if (f0.q) {
            aVar = new a(new CancellationException("Future.cancel() was called."), z);
        } else {
            aVar = z ? a.c : a.d;
            Objects.requireNonNull(aVar);
        }
        boolean z2 = false;
        while (true) {
            if (f0.h(this, obj, aVar)) {
                o(this, z);
                if (!(obj instanceof b)) {
                    break;
                }
                bt2 bt2Var = ((b) obj).p;
                if (!(bt2Var instanceof e)) {
                    bt2Var.cancel(z);
                    break;
                }
                this = (e0) bt2Var;
                obj = this.valueField;
                if (!(obj == null) && !(obj instanceof b)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.valueField;
                if (!(obj instanceof b)) {
                    return z2;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.valueField instanceof a;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r2 instanceof b)) & (this.valueField != null);
    }

    public final void l(StringBuilder sb) {
        V v;
        boolean z = false;
        while (true) {
            try {
                try {
                    v = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            } catch (Exception e3) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e3.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        n(sb, v);
        sb.append("]");
    }

    public final void n(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String t() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L21
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L2c
        L21:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L2c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            boolean r1 = r6.isCancelled()
            java.lang.String r2 = "]"
            if (r1 == 0) goto L50
            java.lang.String r6 = "CANCELLED"
            r0.append(r6)
            goto Lec
        L50:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L5b
            r6.l(r0)
            goto Lec
        L5b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.valueField
            boolean r4 = r3 instanceof e0.b
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L9d
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            e0$b r3 = (e0.b) r3
            bt2 r3 = r3.p
            if (r3 != r6) goto L7f
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            goto L99
        L7d:
            r3 = move-exception
            goto L83
        L7f:
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            goto L99
        L83:
            boolean r4 = r3 instanceof java.lang.Error
            if (r4 == 0) goto L8f
            boolean r4 = r3 instanceof java.lang.StackOverflowError
            if (r4 == 0) goto L8c
            goto L8f
        L8c:
            java.lang.Error r3 = (java.lang.Error) r3
            throw r3
        L8f:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L99:
            r0.append(r2)
            goto Ldc
        L9d:
            java.lang.String r3 = r6.t()     // Catch: java.lang.Throwable -> Lac
            if (r3 == 0) goto Lae
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Throwable -> Lac
            if (r4 == 0) goto Laa
            goto Lae
        Laa:
            r4 = 0
            goto Laf
        Lac:
            r3 = move-exception
            goto Lb3
        Lae:
            r4 = 1
        Laf:
            if (r4 == 0) goto Lcf
            r3 = 0
            goto Lcf
        Lb3:
            boolean r4 = r3 instanceof java.lang.Error
            if (r4 == 0) goto Lbf
            boolean r4 = r3 instanceof java.lang.StackOverflowError
            if (r4 == 0) goto Lbc
            goto Lbf
        Lbc:
            java.lang.Error r3 = (java.lang.Error) r3
            throw r3
        Lbf:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
        Lcf:
            if (r3 == 0) goto Ldc
            java.lang.String r4 = ", info=["
            r0.append(r4)
            r0.append(r3)
            r0.append(r2)
        Ldc:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto Lec
            int r3 = r0.length()
            r0.delete(r1, r3)
            r6.l(r0)
        Lec:
            r0.append(r2)
            java.lang.String r6 = r0.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0.toString():java.lang.String");
    }

    public boolean u(Object obj) {
        if (obj == null) {
            obj = f0.o;
        }
        if (!f0.h(this, null, obj)) {
            return false;
        }
        o(this, false);
        return true;
    }

    public boolean v(Throwable th) {
        if (!f0.h(this, null, new c(th))) {
            return false;
        }
        o(this, false);
        return true;
    }

    public boolean w(bt2 bt2Var) {
        c cVar;
        bt2Var.getClass();
        Object obj = this.valueField;
        if (obj == null) {
            if (bt2Var.isDone()) {
                if (f0.h(this, null, r(bt2Var))) {
                    o(this, false);
                    return true;
                }
                return false;
            }
            b bVar = new b(this, bt2Var);
            if (f0.h(this, null, bVar)) {
                try {
                    bt2Var.a(bVar, kw0.o);
                    return true;
                } catch (Throwable th) {
                    try {
                        cVar = new c(th);
                    } catch (Error | Exception unused) {
                        cVar = c.b;
                    }
                    f0.h(this, bVar, cVar);
                    return true;
                }
            }
            obj = this.valueField;
        }
        if (obj instanceof a) {
            bt2Var.cancel(((a) obj).a);
        }
        return false;
    }

    public final boolean x() {
        Object obj = this.valueField;
        return (obj instanceof a) && ((a) obj).a;
    }

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static abstract class f<V> extends e0<V> implements e<V> {
        @Override // defpackage.f0, java.util.concurrent.Future
        public final Object get() {
            return e();
        }

        @Override // defpackage.e0, java.util.concurrent.Future
        public boolean isCancelled() {
            return this.valueField instanceof a;
        }

        @Override // defpackage.f0, java.util.concurrent.Future
        public final Object get(long j, TimeUnit timeUnit) {
            return f(j, timeUnit);
        }
    }

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static final class d {
        static final d c = new d();
        final Runnable a;
        final Executor b;
        d next;

        public d() {
            this.a = null;
            this.b = null;
        }

        public d(Runnable runnable, Executor executor) {
            this.a = runnable;
            this.b = executor;
        }
    }

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static final class c {
        static final c b = new c(new a("Failure occurred while trying to finish a future."));
        final Throwable a;

        public c(Throwable th) {
            th.getClass();
            this.a = th;
        }

        /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
        public class a extends Throwable {
            @Override // java.lang.Throwable
            public final Throwable fillInStackTrace() {
                return this;
            }
        }
    }

    public void m() {
    }

    public void s() {
    }
}
