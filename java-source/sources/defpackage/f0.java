package defpackage;

import defpackage.e0;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
abstract class f0<V> extends l92 implements bt2 {
    static final Object o = new Object();
    static final ep2 p = new ep2(e0.class);
    static final boolean q;
    private static final a r;
    volatile e0.d listenersField;
    volatile Object valueField;
    volatile d waitersField;

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static abstract class a {
        public boolean a(f0 f0Var, e0.d dVar, e0.d dVar2) {
            Unsafe unsafe = c.a;
            long j = c.b;
            while (!unsafe.compareAndSwapObject(f0Var, j, dVar, dVar2)) {
                if (unsafe.getObject(f0Var, j) != dVar) {
                    return false;
                }
            }
            return true;
        }

        public boolean b(f0 f0Var, Object obj, Object obj2) {
            Unsafe unsafe = c.a;
            long j = c.d;
            while (!unsafe.compareAndSwapObject(f0Var, j, obj, obj2)) {
                if (unsafe.getObject(f0Var, j) != obj) {
                    return false;
                }
            }
            return true;
        }

        public boolean c(f0 f0Var, d dVar, d dVar2) {
            Unsafe unsafe = c.a;
            long j = c.c;
            while (!unsafe.compareAndSwapObject(f0Var, j, dVar, dVar2)) {
                if (unsafe.getObject(f0Var, j) != dVar) {
                    return false;
                }
            }
            return true;
        }

        public abstract e0.d d(f0 f0Var, e0.d dVar);

        public abstract d e(f0 f0Var, d dVar);

        public void f(d dVar, d dVar2) {
            c.a.putObject(dVar, c.f, dVar2);
        }

        public void g(d dVar, Thread thread) {
            c.a.putObject(dVar, c.e, thread);
        }
    }

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static final class b extends a {
        private static final AtomicReferenceFieldUpdater<d, Thread> a = AtomicReferenceFieldUpdater.newUpdater(d.class, Thread.class, "thread");
        private static final AtomicReferenceFieldUpdater<d, d> b = AtomicReferenceFieldUpdater.newUpdater(d.class, d.class, "next");
        private static final AtomicReferenceFieldUpdater<? super f0<?>, d> c = AtomicReferenceFieldUpdater.newUpdater(f0.class, d.class, "waitersField");
        private static final AtomicReferenceFieldUpdater<? super f0<?>, e0.d> d = AtomicReferenceFieldUpdater.newUpdater(f0.class, e0.d.class, "listenersField");
        private static final AtomicReferenceFieldUpdater<? super f0<?>, Object> e = AtomicReferenceFieldUpdater.newUpdater(f0.class, Object.class, "valueField");

        @Override // f0.a
        public final boolean a(f0 f0Var, e0.d dVar, e0.d dVar2) {
            AtomicReferenceFieldUpdater<? super f0<?>, e0.d> atomicReferenceFieldUpdater = d;
            while (!atomicReferenceFieldUpdater.compareAndSet(f0Var, dVar, dVar2)) {
                if (atomicReferenceFieldUpdater.get(f0Var) != dVar) {
                    return false;
                }
            }
            return true;
        }

        @Override // f0.a
        public final boolean b(f0 f0Var, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<? super f0<?>, Object> atomicReferenceFieldUpdater = e;
            while (!atomicReferenceFieldUpdater.compareAndSet(f0Var, obj, obj2)) {
                if (atomicReferenceFieldUpdater.get(f0Var) != obj) {
                    return false;
                }
            }
            return true;
        }

        @Override // f0.a
        public final boolean c(f0 f0Var, d dVar, d dVar2) {
            AtomicReferenceFieldUpdater<? super f0<?>, d> atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(f0Var, dVar, dVar2)) {
                if (atomicReferenceFieldUpdater.get(f0Var) != dVar) {
                    return false;
                }
            }
            return true;
        }

        @Override // f0.a
        public final e0.d d(f0 f0Var, e0.d dVar) {
            return d.getAndSet(f0Var, dVar);
        }

        @Override // f0.a
        public final d e(f0 f0Var, d dVar) {
            return c.getAndSet(f0Var, dVar);
        }

        @Override // f0.a
        public final void f(d dVar, d dVar2) {
            b.lazySet(dVar, dVar2);
        }

        @Override // f0.a
        public final void g(d dVar, Thread thread) {
            a.lazySet(dVar, thread);
        }
    }

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static final class c extends a {
        static final Unsafe a;
        static final long b;
        static final long c;
        static final long d;
        static final long e;
        static final long f;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    g0 g0Var = new g0();
                    try {
                        unsafe = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, g0Var);
                    } catch (Exception unused2) {
                        unsafe = (Unsafe) g0Var.run();
                    }
                }
                try {
                    c = unsafe.objectFieldOffset(f0.class.getDeclaredField("waitersField"));
                    b = unsafe.objectFieldOffset(f0.class.getDeclaredField("listenersField"));
                    d = unsafe.objectFieldOffset(f0.class.getDeclaredField("valueField"));
                    e = unsafe.objectFieldOffset(d.class.getDeclaredField("thread"));
                    f = unsafe.objectFieldOffset(d.class.getDeclaredField("next"));
                    a = unsafe;
                } catch (NoSuchFieldException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (Exception e3) {
                throw new RuntimeException("Could not initialize intrinsics", e3);
            }
        }

        @Override // f0.a
        public final e0.d d(f0 f0Var, e0.d dVar) {
            e0.d dVar2;
            do {
                dVar2 = f0Var.listenersField;
                if (dVar == dVar2) {
                    break;
                }
            } while (!a(f0Var, dVar2, dVar));
            return dVar2;
        }

        @Override // f0.a
        public final d e(f0 f0Var, d dVar) {
            d dVar2;
            do {
                dVar2 = f0Var.waitersField;
                if (dVar == dVar2) {
                    break;
                }
            } while (!c(f0Var, dVar2, dVar));
            return dVar2;
        }
    }

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static final class d {
        static final d a = new d();
        volatile d next;
        volatile Thread thread;

        public d() {
            f0.c(this, Thread.currentThread());
        }
    }

    static {
        boolean z;
        a bVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        q = z;
        String property = System.getProperty("java.runtime.name", "");
        if (property == null || property.contains("Android")) {
            try {
                bVar = new c();
            } catch (Error | Exception unused2) {
                bVar = new b();
            }
        } else {
            bVar = new b();
        }
        r = bVar;
    }

    public static void c(d dVar, Thread thread) {
        r.g(dVar, thread);
    }

    public static void d(d dVar, d dVar2) {
        r.f(dVar, dVar2);
    }

    public static boolean h(f0 f0Var, Object obj, Object obj2) {
        return r.b(f0Var, obj, obj2);
    }

    public final Object e() {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.valueField;
        if ((obj2 != null) && (!(obj2 instanceof e0.b))) {
            return e0.q(obj2);
        }
        d dVar = this.waitersField;
        if (dVar != d.a) {
            d dVar2 = new d();
            do {
                d(dVar2, dVar);
                if (r.c(this, dVar, dVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            k(dVar2);
                            throw new InterruptedException();
                        }
                        obj = this.valueField;
                    } while (!((obj != null) & (!(obj instanceof e0.b))));
                    return e0.q(obj);
                }
                dVar = this.waitersField;
            } while (dVar != d.a);
        }
        Object obj3 = this.valueField;
        Objects.requireNonNull(obj3);
        return e0.q(obj3);
    }

    public final Object f(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.valueField;
        if ((obj != null) && (!(obj instanceof e0.b))) {
            return e0.q(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            d dVar = this.waitersField;
            if (dVar != d.a) {
                d dVar2 = new d();
                do {
                    d(dVar2, dVar);
                    if (r.c(this, dVar, dVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                k(dVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.valueField;
                            if ((obj2 != null) && (!(obj2 instanceof e0.b))) {
                                return e0.q(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        k(dVar2);
                    } else {
                        dVar = this.waitersField;
                    }
                } while (dVar != d.a);
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return e0.q(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.valueField;
            if ((obj4 != null) && (!(obj4 instanceof e0.b))) {
                return e0.q(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String obj5 = toString();
        String obj6 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj6.toLowerCase(locale);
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
        throw new TimeoutException(ru3.o(str, " for ", obj5));
    }

    public final boolean g(e0.d dVar, e0.d dVar2) {
        return r.a(this, dVar, dVar2);
    }

    public Object get() {
        return e();
    }

    public final e0.d i(e0.d dVar) {
        return r.d(this, dVar);
    }

    public final void j() {
        for (d e = r.e(this, d.a); e != null; e = e.next) {
            Thread thread = e.thread;
            if (thread != null) {
                e.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final void k(d dVar) {
        dVar.thread = null;
        while (true) {
            d dVar2 = this.waitersField;
            if (dVar2 == d.a) {
                return;
            }
            d dVar3 = null;
            while (dVar2 != null) {
                d dVar4 = dVar2.next;
                if (dVar2.thread != null) {
                    dVar3 = dVar2;
                } else if (dVar3 != null) {
                    dVar3.next = dVar4;
                    if (dVar3.thread == null) {
                        break;
                    }
                } else if (!r.c(this, dVar2, dVar4)) {
                    break;
                }
                dVar2 = dVar4;
            }
            return;
        }
    }

    public Object get(long j, TimeUnit timeUnit) {
        return f(j, timeUnit);
    }
}
