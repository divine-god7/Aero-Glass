package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class uu2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(uu2.class, Object.class, "_next$volatile");
    public static final m04 f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    static {
        Unsafe unsafe = cq.a;
        g = unsafe.objectFieldOffset(uu2.class.getDeclaredField("_next$volatile"));
        h = unsafe.objectFieldOffset(uu2.class.getDeclaredField("_state$volatile"));
        f = new m04((Object) "REMOVE_FROZEN", (byte) 23);
    }

    public uu2(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            kp.w("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        kp.w("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        uu2 uu2Var = this;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = h;
            long longVolatile = unsafe.getLongVolatile(uu2Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (2305843009213693952L & longVolatile) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = uu2Var.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = uu2Var.b;
            AtomicReferenceArray atomicReferenceArray = uu2Var.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(uu2Var, h, longVolatile, ((-1152921503533105153L) & longVolatile) | (((i2 + 1) & 1073741823) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    uu2 uu2Var2 = this;
                    while ((cq.a.getLongVolatile(uu2Var2, j) & 1152921504606846976L) != 0) {
                        uu2Var2 = uu2Var2.c();
                        AtomicReferenceArray atomicReferenceArray2 = uu2Var2.d;
                        int i4 = uu2Var2.c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof tu2) && ((tu2) obj2).a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            uu2Var2 = null;
                        }
                        if (uu2Var2 == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                uu2Var = this;
            } else {
                int i5 = uu2Var.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = cq.a.getLongVolatile(this, h);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            uu2 uu2Var = this;
            if (cq.a.compareAndSwapLong(uu2Var, h, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = uu2Var;
        }
    }

    public final uu2 c() {
        long longVolatile;
        uu2 uu2Var;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = h;
            longVolatile = unsafe.getLongVolatile(this, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                uu2Var = this;
                break;
            }
            long j2 = 1152921504606846976L | longVolatile;
            uu2Var = this;
            if (unsafe.compareAndSwapLong(uu2Var, j, longVolatile, j2)) {
                longVolatile = j2;
                break;
            }
            this = uu2Var;
        }
        while (true) {
            uu2 uu2Var2 = (uu2) cq.a.getObjectVolatile(uu2Var, g);
            if (uu2Var2 != null) {
                return uu2Var2;
            }
            uu2 uu2Var3 = new uu2(uu2Var.a * 2, uu2Var.b);
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            while (true) {
                int i3 = uu2Var.c;
                int i4 = i & i3;
                if (i4 != (i3 & i2)) {
                    Object obj = uu2Var.d.get(i4);
                    if (obj == null) {
                        obj = new tu2(i);
                    }
                    uu2Var3.d.set(uu2Var3.c & i, obj);
                    i++;
                }
            }
            cq.a.putLongVolatile(uu2Var3, h, longVolatile & (-1152921504606846977L));
            yk2.l(uu2Var, uu2Var3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0044, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d() {
        /*
            r34 = this;
            r1 = r34
        L2:
            sun.misc.Unsafe r0 = defpackage.cq.a
            long r2 = defpackage.uu2.h
            long r4 = r0.getLongVolatile(r1, r2)
            r8 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r6 = r4 & r8
            r10 = 0
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r6 == 0) goto L17
            m04 r0 = defpackage.uu2.f
            return r0
        L17:
            r12 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r6 = r4 & r12
            int r6 = (int) r6
            r14 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r14 = r14 & r4
            r7 = 30
            long r14 = r14 >> r7
            int r7 = (int) r14
            int r14 = r1.c
            r7 = r7 & r14
            r14 = r14 & r6
            r15 = 0
            if (r7 != r14) goto L2f
            goto L44
        L2f:
            java.util.concurrent.atomic.AtomicReferenceArray r7 = r1.d
            r16 = r8
            java.lang.Object r8 = r7.get(r14)
            boolean r9 = r1.b
            if (r8 != 0) goto L3e
            if (r9 == 0) goto L2
            goto L44
        L3e:
            r18 = r10
            boolean r10 = r8 instanceof defpackage.tu2
            if (r10 == 0) goto L45
        L44:
            return r15
        L45:
            int r6 = r6 + 1
            r10 = 1073741823(0x3fffffff, float:1.9999999)
            r6 = r6 & r10
            r10 = -1073741824(0xffffffffc0000000, double:NaN)
            long r20 = r4 & r10
            r22 = r10
            long r10 = (long) r6
            long r20 = r20 | r10
            r24 = r12
            r12 = r7
            r6 = r20
            boolean r0 = r0.compareAndSwapLong(r1, r2, r4, r6)
            if (r0 == 0) goto L64
            r12.set(r14, r15)
            return r8
        L64:
            r1 = r34
            if (r9 == 0) goto L2
        L68:
            sun.misc.Unsafe r0 = defpackage.cq.a
            long r2 = defpackage.uu2.h
            long r30 = r0.getLongVolatile(r1, r2)
            long r4 = r30 & r24
            int r4 = (int) r4
            long r5 = r30 & r16
            int r5 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r5 == 0) goto L7f
            uu2 r0 = r1.c()
            r1 = r0
            goto L98
        L7f:
            long r5 = r30 & r22
            long r32 = r5 | r10
            r26 = r0
            r27 = r1
            r28 = r2
            boolean r0 = r26.compareAndSwapLong(r27, r28, r30, r32)
            if (r0 == 0) goto L68
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r1.d
            int r1 = r1.c
            r1 = r1 & r4
            r0.set(r1, r15)
            r1 = r15
        L98:
            if (r1 != 0) goto L68
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu2.d():java.lang.Object");
    }
}
