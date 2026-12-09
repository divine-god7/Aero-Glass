package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m54 implements ne0, ci0 {
    public static final AtomicReferenceFieldUpdater p = AtomicReferenceFieldUpdater.newUpdater(m54.class, Object.class, "result");
    public final ne0 o;
    private volatile Object result;

    public m54(ne0 ne0Var) {
        bi0 bi0Var = bi0.o;
        this.o = ne0Var;
        this.result = bi0Var;
    }

    @Override // defpackage.ci0
    public final ci0 d() {
        ne0 ne0Var = this.o;
        if (ne0Var instanceof ci0) {
            return (ci0) ne0Var;
        }
        return null;
    }

    @Override // defpackage.ne0
    public final rh0 g() {
        return this.o.g();
    }

    @Override // defpackage.ne0
    public final void h(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
        while (true) {
            Object obj2 = this.result;
            bi0 bi0Var = bi0.p;
            if (obj2 == bi0Var) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, bi0Var, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != bi0Var) {
                        break;
                    }
                }
                return;
            }
            bi0 bi0Var2 = bi0.o;
            if (obj2 != bi0Var2) {
                kp.w("Already resumed");
                return;
            }
            bi0 bi0Var3 = bi0.q;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, bi0Var2, bi0Var3)) {
                if (atomicReferenceFieldUpdater.get(this) != bi0Var2) {
                    break;
                }
            }
            this.o.h(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.o;
    }
}
