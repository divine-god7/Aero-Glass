package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class n45 extends d74 {
    public final ThreadLocal t;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n45(defpackage.ne0 r3, defpackage.rh0 r4) {
        /*
            r2 = this;
            a40 r0 = defpackage.a40.r
            ph0 r1 = r4.q(r0)
            if (r1 != 0) goto Ld
            rh0 r0 = r4.l(r0)
            goto Le
        Ld:
            r0 = r4
        Le:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.t = r0
            rh0 r3 = r3.g()
            za6 r0 = defpackage.za6.p
            ph0 r3 = r3.q(r0)
            boolean r3 = r3 instanceof defpackage.th0
            if (r3 != 0) goto L31
            r3 = 0
            java.lang.Object r3 = defpackage.u42.W(r4, r3)
            defpackage.u42.L(r4, r3)
            r2.p0(r4, r3)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n45.<init>(ne0, rh0):void");
    }

    @Override // defpackage.d74, defpackage.fc2
    public final void C(Object obj) {
        o0();
        Object B = ux5.B(obj);
        ne0 ne0Var = this.s;
        rh0 g = ne0Var.g();
        Object W = u42.W(g, null);
        n45 k0 = W != u42.o ? x92.k0(ne0Var, g, W) : null;
        try {
            ne0Var.h(B);
            if (k0 == null || k0.n0()) {
                u42.L(g, W);
            }
        } catch (Throwable th) {
            if (k0 == null || k0.n0()) {
                u42.L(g, W);
            }
            throw th;
        }
    }

    @Override // defpackage.d74
    public final void m0() {
        o0();
    }

    public final boolean n0() {
        boolean z = this.threadLocalIsSet && this.t.get() == null;
        this.t.remove();
        return !z;
    }

    public final void o0() {
        if (this.threadLocalIsSet) {
            dm3 dm3Var = (dm3) this.t.get();
            if (dm3Var != null) {
                u42.L((rh0) dm3Var.o, dm3Var.p);
            }
            this.t.remove();
        }
    }

    public final void p0(rh0 rh0Var, Object obj) {
        this.threadLocalIsSet = true;
        this.t.set(new dm3(rh0Var, obj));
    }
}
