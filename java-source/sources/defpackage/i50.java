package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class i50 extends u94 {
    public final i10 v;
    public final /* synthetic */ AtomicReferenceArray w;

    public i50(long j, i50 i50Var, i10 i10Var, int i) {
        super(j, i50Var, i);
        this.v = i10Var;
        this.w = new AtomicReferenceArray(k10.b * 2);
    }

    @Override // defpackage.u94
    public final int g() {
        return k10.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0047, code lost:
    
        n(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x004a, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x004c, code lost:
    
        r2.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // defpackage.u94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(int r5, defpackage.rh0 r6) {
        /*
            r4 = this;
            int r6 = defpackage.k10.b
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            int r6 = r5 * 2
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r4.w
            r1.get(r6)
        L11:
            java.lang.Object r6 = r4.l(r5)
            boolean r1 = r6 instanceof defpackage.c95
            i10 r2 = r4.v
            r3 = 0
            if (r1 != 0) goto L50
            boolean r1 = r6 instanceof defpackage.d95
            if (r1 == 0) goto L21
            goto L50
        L21:
            m04 r1 = defpackage.k10.j
            if (r6 == r1) goto L47
            m04 r1 = defpackage.k10.k
            if (r6 != r1) goto L2a
            goto L47
        L2a:
            m04 r1 = defpackage.k10.g
            if (r6 == r1) goto L11
            m04 r1 = defpackage.k10.f
            if (r6 != r1) goto L33
            goto L11
        L33:
            m04 r4 = defpackage.k10.i
            if (r6 == r4) goto L6a
            m04 r4 = defpackage.k10.d
            if (r6 != r4) goto L3c
            goto L6a
        L3c:
            m04 r4 = defpackage.k10.l
            if (r6 != r4) goto L41
            goto L6a
        L41:
            java.lang.String r4 = "unexpected state: "
            defpackage.kp.l(r6, r4)
            return
        L47:
            r4.n(r5, r3)
            if (r0 == 0) goto L6a
            r2.getClass()
            return
        L50:
            if (r0 == 0) goto L55
            m04 r1 = defpackage.k10.j
            goto L57
        L55:
            m04 r1 = defpackage.k10.k
        L57:
            boolean r6 = r4.k(r5, r6, r1)
            if (r6 == 0) goto L11
            r4.n(r5, r3)
            r6 = r0 ^ 1
            r4.m(r5, r6)
            if (r0 == 0) goto L6a
            r2.getClass()
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i50.h(int, rh0):void");
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.w;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.w.get((i * 2) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            i10 i10Var = this.v;
            i10Var.getClass();
            i10Var.N((this.s * k10.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.w.set(i * 2, obj);
    }

    public final void o(int i, Object obj) {
        this.w.set((i * 2) + 1, obj);
    }
}
