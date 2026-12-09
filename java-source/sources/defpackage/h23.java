package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class h23 extends ReentrantLock {
    public final t23 o;
    public volatile int p;
    public int q;
    public int r;
    public volatile AtomicReferenceArray s;
    public final AtomicInteger t = new AtomicInteger();

    public h23(t23 t23Var, int i) {
        this.o = t23Var;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(i);
        this.r = (atomicReferenceArray.length() * 3) / 4;
        this.s = atomicReferenceArray;
    }

    public final void a() {
        AtomicReferenceArray atomicReferenceArray = this.s;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i = this.p;
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length << 1);
        this.r = (atomicReferenceArray2.length() * 3) / 4;
        int length2 = atomicReferenceArray2.length() - 1;
        for (int i2 = 0; i2 < length; i2++) {
            f23 f23Var = (f23) atomicReferenceArray.get(i2);
            if (f23Var != null) {
                f23 a = f23Var.a();
                int b = f23Var.b() & length2;
                if (a == null) {
                    atomicReferenceArray2.set(b, f23Var);
                } else {
                    f23 f23Var2 = f23Var;
                    while (a != null) {
                        int b2 = a.b() & length2;
                        if (b2 != b) {
                            f23Var2 = a;
                            b = b2;
                        }
                        a = a.a();
                    }
                    atomicReferenceArray2.set(b, f23Var2);
                    while (f23Var != f23Var2) {
                        int b3 = f23Var.b() & length2;
                        f23 u = this.o.t.u(i(), f23Var, (f23) atomicReferenceArray2.get(b3));
                        if (u != null) {
                            atomicReferenceArray2.set(b3, u);
                        } else {
                            i--;
                        }
                        f23Var = f23Var.a();
                    }
                }
            }
        }
        this.s = atomicReferenceArray2;
        this.p = i;
    }

    public final f23 b(int i, Object obj) {
        if (this.p == 0) {
            return null;
        }
        for (f23 f23Var = (f23) this.s.get((r0.length() - 1) & i); f23Var != null; f23Var = f23Var.a()) {
            if (f23Var.b() == i) {
                Object key = f23Var.getKey();
                if (key == null) {
                    k();
                } else if (this.o.s.c(obj, key)) {
                    return f23Var;
                }
            }
        }
        return null;
    }

    public final void e() {
        if ((this.t.incrementAndGet() & 63) == 0) {
            h();
        }
    }

    public final Object f(int i, Object obj, Object obj2, boolean z) {
        lock();
        try {
            h();
            int i2 = this.p + 1;
            if (i2 > this.r) {
                a();
                i2 = this.p + 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.s;
            int length = (atomicReferenceArray.length() - 1) & i;
            f23 f23Var = (f23) atomicReferenceArray.get(length);
            for (f23 f23Var2 = f23Var; f23Var2 != null; f23Var2 = f23Var2.a()) {
                Object key = f23Var2.getKey();
                if (f23Var2.b() == i && key != null && this.o.s.c(obj, key)) {
                    b23 b23Var = b23.o;
                    if (z) {
                        unlock();
                        return b23Var;
                    }
                    this.q++;
                    j(f23Var2, obj2);
                    unlock();
                    return b23Var;
                }
            }
            this.q++;
            f23 m = this.o.t.m(i(), obj, i, f23Var);
            j(m, obj2);
            atomicReferenceArray.set(length, m);
            this.p = i2;
            unlock();
            return null;
        } catch (Throwable th) {
            unlock();
            throw th;
        }
    }

    public final f23 g(f23 f23Var, f23 f23Var2) {
        int i = this.p;
        f23 a = f23Var2.a();
        while (f23Var != f23Var2) {
            f23 u = this.o.t.u(i(), f23Var, a);
            if (u != null) {
                a = u;
            } else {
                i--;
            }
            f23Var = f23Var.a();
        }
        this.p = i;
        return a;
    }

    public final void h() {
        if (tryLock()) {
            try {
                d();
                this.t.set(0);
            } finally {
                unlock();
            }
        }
    }

    public final void j(f23 f23Var, Object obj) {
        this.o.t.h(i(), f23Var, obj);
    }

    public final void k() {
        if (tryLock()) {
            try {
                d();
            } finally {
                unlock();
            }
        }
    }

    public void c() {
    }

    public void d() {
    }

    public h23 i() {
        return this;
    }
}
