package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class bc2 extends ru2 implements gx0, d62 {
    public fc2 r;

    @Override // defpackage.gx0
    public final void a() {
        bc2 bc2Var;
        Unsafe unsafe;
        long j;
        fc2 l = l();
        while (true) {
            Object R = l.R();
            if (R instanceof bc2) {
                if (R != this) {
                    return;
                }
                m31 m31Var = d7.i;
                do {
                    unsafe = cq.a;
                    j = fc2.q;
                    if (unsafe.compareAndSwapObject(l, j, R, m31Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(l, j) == R);
            } else {
                if (!(R instanceof d62) || ((d62) R).d() == null) {
                    return;
                }
                while (true) {
                    Object h = this.h();
                    if (h instanceof r04) {
                        return;
                    }
                    if (h == this) {
                        return;
                    }
                    h.getClass();
                    ru2 ru2Var = (ru2) h;
                    Unsafe unsafe2 = cq.a;
                    long j2 = ru2.q;
                    r04 r04Var = (r04) unsafe2.getObjectVolatile(ru2Var, j2);
                    if (r04Var == null) {
                        r04Var = new r04(ru2Var);
                        unsafe2.putObjectVolatile(ru2Var, j2, r04Var);
                    }
                    r04 r04Var2 = r04Var;
                    while (true) {
                        Unsafe unsafe3 = cq.a;
                        long j3 = ru2.o;
                        bc2Var = this;
                        if (unsafe3.compareAndSwapObject(bc2Var, j3, h, r04Var2)) {
                            ru2Var.f();
                            return;
                        } else if (unsafe3.getObjectVolatile(bc2Var, j3) != h) {
                            break;
                        } else {
                            this = bc2Var;
                        }
                    }
                    this = bc2Var;
                }
            }
        }
    }

    @Override // defpackage.d62
    public final boolean b() {
        return true;
    }

    @Override // defpackage.d62
    public final eb3 d() {
        return null;
    }

    public final fc2 l() {
        fc2 fc2Var = this.r;
        if (fc2Var != null) {
            return fc2Var;
        }
        x92.g0("job");
        throw null;
    }

    public boolean m() {
        return false;
    }

    public abstract void n(Throwable th);

    @Override // defpackage.ru2
    public final String toString() {
        return getClass().getSimpleName() + '@' + kp0.G(this) + "[job@" + kp0.G(l()) + ']';
    }
}
