package defpackage;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r23 extends h23 {
    public final ReferenceQueue u;

    public r23(t23 t23Var, int i) {
        super(t23Var, i);
        this.u = new ReferenceQueue();
    }

    @Override // defpackage.h23
    public final void c() {
        while (this.u.poll() != null) {
        }
    }

    @Override // defpackage.h23
    public final void d() {
        ReferenceQueue referenceQueue = this.u;
        int i = 0;
        do {
            Object poll = referenceQueue.poll();
            if (poll == null) {
                return;
            }
            f23 f23Var = (f23) poll;
            t23 t23Var = this.o;
            int b = f23Var.b();
            h23 b2 = t23Var.b(b);
            b2.lock();
            try {
                AtomicReferenceArray atomicReferenceArray = b2.s;
                int length = b & (atomicReferenceArray.length() - 1);
                f23 f23Var2 = (f23) atomicReferenceArray.get(length);
                f23 f23Var3 = f23Var2;
                while (true) {
                    if (f23Var3 == null) {
                        break;
                    }
                    if (f23Var3 == f23Var) {
                        b2.q++;
                        f23 g = b2.g(f23Var2, f23Var3);
                        int i2 = b2.p - 1;
                        atomicReferenceArray.set(length, g);
                        b2.p = i2;
                        break;
                    }
                    f23Var3 = f23Var3.a();
                }
                i++;
            } finally {
                b2.unlock();
            }
        } while (i != 16);
    }

    @Override // defpackage.h23
    public final h23 i() {
        return this;
    }
}
