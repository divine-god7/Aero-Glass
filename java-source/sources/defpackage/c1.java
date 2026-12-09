package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class c1 extends wj6 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public c1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.wj6
    public final boolean a(f1 f1Var, b1 b1Var, b1 b1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(f1Var, b1Var, b1Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(f1Var) == b1Var);
        return false;
    }

    @Override // defpackage.wj6
    public final boolean b(f1 f1Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(f1Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(f1Var) == obj);
        return false;
    }

    @Override // defpackage.wj6
    public final boolean c(f1 f1Var, e1 e1Var, e1 e1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(f1Var, e1Var, e1Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(f1Var) == e1Var);
        return false;
    }

    @Override // defpackage.wj6
    public final void d(e1 e1Var, e1 e1Var2) {
        this.b.lazySet(e1Var, e1Var2);
    }

    @Override // defpackage.wj6
    public final void e(e1 e1Var, Thread thread) {
        this.a.lazySet(e1Var, thread);
    }
}
