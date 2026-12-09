package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rw0 extends d74 {
    public static final /* synthetic */ long t = cq.a.objectFieldOffset(rw0.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // defpackage.d74, defpackage.fc2
    public final void A(Object obj) {
        C(obj);
    }

    @Override // defpackage.d74, defpackage.fc2
    public final void C(Object obj) {
        while (true) {
            Unsafe unsafe = cq.a;
            long j = t;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    e44.R(n63.E(this.s), ux5.B(obj));
                    return;
                } else {
                    kp.w("Already resumed");
                    return;
                }
            }
            rw0 rw0Var = this;
            if (unsafe.compareAndSwapInt(rw0Var, j, 0, 2)) {
                return;
            } else {
                this = rw0Var;
            }
        }
    }
}
