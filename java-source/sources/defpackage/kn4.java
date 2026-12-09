package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kn4 extends l1 implements ha1, bh1, in4, u83 {
    public static final /* synthetic */ long t = cq.a.objectFieldOffset(kn4.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int s;

    public kn4(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.bh1
    public final ha1 a(rh0 rh0Var, int i, b10 b10Var) {
        return (((i < 0 || i >= 2) && i != -2) || b10Var != b10.p) ? x92.w(this, rh0Var, i, b10Var) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0089, code lost:
    
        if (r14.equals(r15) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e9, code lost:
    
        if (r9 == r2) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006d, code lost:
    
        if (r15 != r2) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0077 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0032, B:14:0x006d, B:16:0x0077, B:19:0x007e, B:20:0x0082, B:24:0x0085, B:26:0x00a6, B:29:0x00b6, B:30:0x00d2, B:36:0x00e2, B:32:0x00d9, B:35:0x00df, B:45:0x008b, B:48:0x0092, B:56:0x0047, B:58:0x004f, B:59:0x005d), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0032, B:14:0x006d, B:16:0x0077, B:19:0x007e, B:20:0x0082, B:24:0x0085, B:26:0x00a6, B:29:0x00b6, B:30:0x00d2, B:36:0x00e2, B:32:0x00d9, B:35:0x00df, B:45:0x008b, B:48:0x0092, B:56:0x0047, B:58:0x004f, B:59:0x005d), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b5 -> B:14:0x006d). Please report as a decompilation issue!!! */
    @Override // defpackage.ha1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ia1 r14, defpackage.ne0 r15) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn4.b(ia1, ne0):java.lang.Object");
    }

    @Override // defpackage.l1
    public final m1 e() {
        return new ln4();
    }

    @Override // defpackage.l1
    public final m1[] f() {
        return new ln4[2];
    }

    @Override // defpackage.in4
    public final Object getValue() {
        m04 m04Var = o35.b;
        Object objectVolatile = cq.a.getObjectVolatile(this, t);
        if (objectVolatile == m04Var) {
            return null;
        }
        return objectVolatile;
    }

    public final boolean i(Object obj, Object obj2) {
        m04 m04Var = o35.b;
        if (obj == null) {
            obj = m04Var;
        }
        if (obj2 == null) {
            obj2 = m04Var;
        }
        return k(obj, obj2);
    }

    public final void j(Object obj) {
        if (obj == null) {
            obj = o35.b;
        }
        k(null, obj);
    }

    public final boolean k(Object obj, Object obj2) {
        int i;
        m1[] m1VarArr;
        m04 m04Var;
        synchronized (this) {
            Unsafe unsafe = cq.a;
            long j = t;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !x92.j(objectVolatile, obj)) {
                return false;
            }
            if (x92.j(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.s;
            if ((i2 & 1) != 0) {
                this.s = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.s = i3;
            m1[] m1VarArr2 = this.o;
            while (true) {
                ln4[] ln4VarArr = (ln4[]) m1VarArr2;
                if (ln4VarArr != null) {
                    for (ln4 ln4Var : ln4VarArr) {
                        if (ln4Var != null) {
                            AtomicReference atomicReference = ln4Var.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (m04Var = o35.g)) {
                                    m04 m04Var2 = o35.f;
                                    if (obj3 != m04Var2) {
                                        while (!atomicReference.compareAndSet(obj3, m04Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((x30) obj3).h(t45.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, m04Var)) {
                                        if (atomicReference.get() != obj3) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.s;
                    if (i == i3) {
                        this.s = i3 + 1;
                        return true;
                    }
                    m1VarArr = this.o;
                }
                m1VarArr2 = m1VarArr;
                i3 = i;
            }
        }
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        j(obj);
        return t45.a;
    }
}
