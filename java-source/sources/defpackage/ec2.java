package defpackage;

import java.util.ArrayList;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ec2 implements d62 {
    public static final /* synthetic */ long p;
    public static final /* synthetic */ long q;
    public static final /* synthetic */ long r;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    public final eb3 o;

    static {
        Unsafe unsafe = cq.a;
        q = unsafe.objectFieldOffset(ec2.class.getDeclaredField("_isCompleting$volatile"));
        r = unsafe.objectFieldOffset(ec2.class.getDeclaredField("_rootCause$volatile"));
        p = unsafe.objectFieldOffset(ec2.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public ec2(eb3 eb3Var, Throwable th) {
        this.o = eb3Var;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable c = c();
        if (c == null) {
            cq.a.putObjectVolatile(this, r, th);
            return;
        }
        if (th == c) {
            return;
        }
        Unsafe unsafe = cq.a;
        long j = p;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            unsafe.putObjectVolatile(this, j, th);
            return;
        }
        if (!(objectVolatile instanceof Throwable)) {
            if (objectVolatile instanceof ArrayList) {
                ((ArrayList) objectVolatile).add(th);
                return;
            } else {
                kp.l(objectVolatile, "State is ");
                return;
            }
        }
        if (th == objectVolatile) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(objectVolatile);
        arrayList.add(th);
        unsafe.putObjectVolatile(this, j, arrayList);
    }

    @Override // defpackage.d62
    public final boolean b() {
        return c() == null;
    }

    public final Throwable c() {
        return (Throwable) cq.a.getObjectVolatile(this, r);
    }

    @Override // defpackage.d62
    public final eb3 d() {
        return this.o;
    }

    public final boolean e() {
        return c() != null;
    }

    public final boolean f() {
        return cq.a.getIntVolatile(this, q) == 1;
    }

    public final ArrayList g(Throwable th) {
        ArrayList arrayList;
        Unsafe unsafe = cq.a;
        long j = p;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            arrayList = new ArrayList(4);
        } else if (objectVolatile instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objectVolatile);
            arrayList = arrayList2;
        } else {
            if (!(objectVolatile instanceof ArrayList)) {
                kp.l(objectVolatile, "State is ");
                return null;
            }
            arrayList = (ArrayList) objectVolatile;
        }
        Throwable c = c();
        if (c != null) {
            arrayList.add(0, c);
        }
        if (th != null && !th.equals(c)) {
            arrayList.add(th);
        }
        unsafe.putObjectVolatile(this, j, d7.g);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + e() + ", completing=" + f() + ", rootCause=" + c() + ", exceptions=" + cq.a.getObjectVolatile(this, p) + ", list=" + this.o + ']';
    }
}
