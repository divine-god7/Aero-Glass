package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x94 implements t30, c95 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater t = AtomicReferenceFieldUpdater.newUpdater(x94.class, Object.class, "state$volatile");
    public static final /* synthetic */ long u = cq.a.objectFieldOffset(x94.class.getDeclaredField("state$volatile"));
    public final rh0 o;
    public Object q;
    private volatile /* synthetic */ Object state$volatile = d7.j;
    public ArrayList p = new ArrayList(2);
    public int r = -1;
    public Object s = d7.m;

    public x94(rh0 rh0Var) {
        this.o = rh0Var;
    }

    @Override // defpackage.c95
    public final void a(u94 u94Var, int i) {
        this.q = u94Var;
        this.r = i;
    }

    @Override // defpackage.t30
    public final void b(Throwable th) {
        Object objectVolatile;
        do {
            objectVolatile = cq.a.getObjectVolatile(this, u);
            if (objectVolatile == d7.k) {
                return;
            }
        } while (!yk2.t(this, objectVolatile));
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((v94) obj).a();
        }
        this.s = d7.m;
        this.p = null;
    }

    public final Object c(pe0 pe0Var) {
        Unsafe unsafe = cq.a;
        long j = u;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        objectVolatile.getClass();
        v94 v94Var = (v94) objectVolatile;
        Object obj = v94Var.d;
        Object obj2 = this.s;
        ArrayList arrayList = this.p;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                v94 v94Var2 = (v94) obj3;
                if (v94Var2 != v94Var) {
                    v94Var2.a();
                }
            }
            cq.a.putObjectVolatile(this, j, d7.k);
            this.s = d7.m;
            this.p = null;
        }
        Object e = v94Var.c.e(v94Var.a, obj, obj2);
        zg1 zg1Var = v94Var.e;
        return obj == d7.n ? ((bg1) zg1Var).k(pe0Var) : ((pg1) zg1Var).f(e, pe0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cb, code lost:
    
        if (r13 == r8) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.pe0 r16) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x94.d(pe0):java.lang.Object");
    }

    public final v94 e(Object obj) {
        ArrayList arrayList = this.p;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj3 = arrayList.get(i);
            i++;
            if (((v94) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        v94 v94Var = (v94) obj2;
        if (v94Var != null) {
            return v94Var;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final void f(v94 v94Var, boolean z) {
        Object obj = v94Var.a;
        Unsafe unsafe = cq.a;
        long j = u;
        if (unsafe.getObjectVolatile(this, j) instanceof v94) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.p;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((v94) obj2).a == obj) {
                        kp.v(obj, "Cannot use select clauses on the same object: ");
                        return;
                    }
                }
            }
        }
        v94Var.b.e(obj, this, v94Var.d);
        if (this.s != d7.m) {
            cq.a.putObjectVolatile(this, j, v94Var);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.p;
            arrayList2.getClass();
            arrayList2.add(v94Var);
        }
        v94Var.g = this.q;
        v94Var.h = this.r;
        this.q = null;
        this.r = -1;
    }

    public final int g(Object obj, Object obj2) {
        x94 x94Var;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            Unsafe unsafe3 = cq.a;
            long j = u;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (objectVolatile instanceof w30) {
                v94 e = this.e(obj);
                if (e != null) {
                    qg1 qg1Var = e.f;
                    qg1 qg1Var2 = qg1Var != null ? (qg1) qg1Var.e(this, e.d, obj2) : null;
                    while (true) {
                        Unsafe unsafe4 = cq.a;
                        x94Var = this;
                        if (unsafe4.compareAndSwapObject(x94Var, u, objectVolatile, e)) {
                            w30 w30Var = (w30) objectVolatile;
                            x94Var.s = obj2;
                            m04 o = w30Var.o(t45.a, qg1Var2);
                            if (o == null) {
                                x94Var.s = d7.m;
                                return 2;
                            }
                            w30Var.F(o);
                            return 0;
                        }
                        if (unsafe4.getObjectVolatile(x94Var, j) != objectVolatile) {
                            break;
                        }
                        this = x94Var;
                    }
                } else {
                    continue;
                }
            } else {
                x94Var = this;
                if (x92.j(objectVolatile, d7.k) || (objectVolatile instanceof v94)) {
                    return 3;
                }
                if (x92.j(objectVolatile, d7.l)) {
                    return 2;
                }
                if (x92.j(objectVolatile, d7.j)) {
                    List Q = w70.Q(obj);
                    do {
                        unsafe2 = cq.a;
                        if (unsafe2.compareAndSwapObject(x94Var, u, objectVolatile, Q)) {
                            return 1;
                        }
                    } while (unsafe2.getObjectVolatile(x94Var, j) == objectVolatile);
                } else {
                    if (!(objectVolatile instanceof List)) {
                        kp.l(objectVolatile, "Unexpected state: ");
                        return 0;
                    }
                    ArrayList G0 = v70.G0((Collection) objectVolatile, obj);
                    do {
                        unsafe = cq.a;
                        if (unsafe.compareAndSwapObject(x94Var, u, objectVolatile, G0)) {
                            return 1;
                        }
                    } while (unsafe.getObjectVolatile(x94Var, j) == objectVolatile);
                }
            }
            this = x94Var;
        }
    }
}
