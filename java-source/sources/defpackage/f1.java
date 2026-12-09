package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class f1 implements bt2 {
    public static final boolean r = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger s = Logger.getLogger(f1.class.getName());
    public static final wj6 t;
    public static final Object u;
    public volatile Object o;
    public volatile b1 p;
    public volatile e1 q;

    static {
        wj6 d1Var;
        try {
            d1Var = new c1(AtomicReferenceFieldUpdater.newUpdater(e1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(e1.class, e1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(f1.class, e1.class, "q"), AtomicReferenceFieldUpdater.newUpdater(f1.class, b1.class, "p"), AtomicReferenceFieldUpdater.newUpdater(f1.class, Object.class, "o"));
            th = null;
        } catch (Throwable th) {
            th = th;
            d1Var = new d1();
        }
        t = d1Var;
        if (th != null) {
            s.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        u = new Object();
    }

    public static void d(f1 f1Var) {
        e1 e1Var;
        b1 b1Var;
        b1 b1Var2;
        b1 b1Var3;
        do {
            e1Var = f1Var.q;
        } while (!t.c(f1Var, e1Var, e1.c));
        while (true) {
            b1Var = null;
            if (e1Var == null) {
                break;
            }
            Thread thread = e1Var.a;
            if (thread != null) {
                e1Var.a = null;
                LockSupport.unpark(thread);
            }
            e1Var = e1Var.b;
        }
        f1Var.c();
        do {
            b1Var2 = f1Var.p;
        } while (!t.a(f1Var, b1Var2, b1.d));
        while (true) {
            b1Var3 = b1Var;
            b1Var = b1Var2;
            if (b1Var == null) {
                break;
            }
            b1Var2 = b1Var.c;
            b1Var.c = b1Var3;
        }
        while (b1Var3 != null) {
            b1 b1Var4 = b1Var3.c;
            e(b1Var3.a, b1Var3.b);
            b1Var3 = b1Var4;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            s.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object f(Object obj) {
        if (obj instanceof y0) {
            Throwable th = ((y0) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof a1) {
            throw new ExecutionException(((a1) obj).a);
        }
        if (obj == u) {
            return null;
        }
        return obj;
    }

    public static Object g(f1 f1Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = f1Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // defpackage.bt2
    public final void a(Runnable runnable, Executor executor) {
        b1 b1Var = this.p;
        b1 b1Var2 = b1.d;
        if (b1Var != b1Var2) {
            b1 b1Var3 = new b1(runnable, executor);
            do {
                b1Var3.c = b1Var;
                if (t.a(this, b1Var, b1Var3)) {
                    return;
                } else {
                    b1Var = this.p;
                }
            } while (b1Var != b1Var2);
        }
        e(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object g = g(this);
            sb.append("SUCCESS, result=[");
            sb.append(g == this ? "this future" : String.valueOf(g));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.o;
        if (obj == null) {
            if (t.b(this, obj, r ? new y0(new CancellationException("Future.cancel() was called."), z) : z ? y0.c : y0.d)) {
                d(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        e1 e1Var = e1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.o;
        if (obj != null) {
            return f(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            e1 e1Var2 = this.q;
            if (e1Var2 != e1Var) {
                e1 e1Var3 = new e1();
                do {
                    wj6 wj6Var = t;
                    wj6Var.d(e1Var3, e1Var2);
                    if (wj6Var.c(this, e1Var2, e1Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(e1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.o;
                            if (obj2 != null) {
                                return f(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(e1Var3);
                    } else {
                        e1Var2 = this.q;
                    }
                } while (e1Var2 != e1Var);
            }
            return f(this.o);
        }
        while (nanos > 0) {
            Object obj3 = this.o;
            if (obj3 != null) {
                return f(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String f1Var = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String concat = str.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                String str2 = concat + convert + " " + lowerCase;
                if (z) {
                    str2 = str2.concat(",");
                }
                concat = str2.concat(" ");
            }
            if (z) {
                concat = concat + nanos2 + " nanoseconds ";
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ru3.o(str, " for ", f1Var));
    }

    public final void h(e1 e1Var) {
        e1Var.a = null;
        while (true) {
            e1 e1Var2 = this.q;
            if (e1Var2 == e1.c) {
                return;
            }
            e1 e1Var3 = null;
            while (e1Var2 != null) {
                e1 e1Var4 = e1Var2.b;
                if (e1Var2.a != null) {
                    e1Var3 = e1Var2;
                } else if (e1Var3 != null) {
                    e1Var3.b = e1Var4;
                    if (e1Var3.a == null) {
                        break;
                    }
                } else if (!t.c(this, e1Var2, e1Var4)) {
                    break;
                }
                e1Var2 = e1Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.o instanceof y0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.o != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.o instanceof y0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        e1 e1Var = e1.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.o;
            if (obj2 != null) {
                return f(obj2);
            }
            e1 e1Var2 = this.q;
            if (e1Var2 != e1Var) {
                e1 e1Var3 = new e1();
                do {
                    wj6 wj6Var = t;
                    wj6Var.d(e1Var3, e1Var2);
                    if (wj6Var.c(this, e1Var2, e1Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.o;
                            } else {
                                h(e1Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return f(obj);
                    }
                    e1Var2 = this.q;
                } while (e1Var2 != e1Var);
            }
            return f(this.o);
        }
        throw new InterruptedException();
    }

    public void c() {
    }
}
