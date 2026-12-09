package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class wc0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(wc0.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater p;
    public static final /* synthetic */ long q;
    public static final /* synthetic */ long r;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = cq.a;
        q = unsafe.objectFieldOffset(wc0.class.getDeclaredField("_next$volatile"));
        p = AtomicReferenceFieldUpdater.newUpdater(wc0.class, Object.class, "_prev$volatile");
        r = unsafe.objectFieldOffset(wc0.class.getDeclaredField("_prev$volatile"));
    }

    public wc0(u94 u94Var) {
        this._prev$volatile = u94Var;
    }

    public final void a() {
        cq.a.putObjectVolatile(this, r, (Object) null);
    }

    public final wc0 c() {
        Object objectVolatile = cq.a.getObjectVolatile(this, q);
        if (objectVolatile == u42.i) {
            return null;
        }
        return (wc0) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        Unsafe unsafe;
        Object objectVolatile;
        wc0 c;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = cq.a;
            long j = r;
            wc0 wc0Var = (wc0) unsafe2.getObjectVolatile(this, j);
            while (wc0Var != null && wc0Var.d()) {
                wc0Var = (wc0) cq.a.getObjectVolatile(wc0Var, j);
            }
            wc0 c2 = c();
            c2.getClass();
            while (c2.d() && (c = c2.c()) != null) {
                c2 = c;
            }
            do {
                unsafe = cq.a;
                objectVolatile = unsafe.getObjectVolatile(c2, j);
            } while (!ge.w(c2, objectVolatile, ((wc0) objectVolatile) == null ? null : wc0Var));
            if (wc0Var != null) {
                unsafe.putObjectVolatile(wc0Var, q, c2);
            }
            if (!c2.d() || c2.c() == null) {
                if (wc0Var == null || !wc0Var.d()) {
                    return;
                }
            }
        }
    }
}
