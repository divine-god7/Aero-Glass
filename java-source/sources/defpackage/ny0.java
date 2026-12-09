package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ny0 extends f53 implements l25, mk2 {
    public ny0 C;
    public ny0 D;
    public long E;

    @Override // defpackage.f53
    public final void X0() {
        this.D = null;
        this.C = null;
    }

    @Override // defpackage.mk2, defpackage.n33
    public final void c(long j) {
        this.E = j;
    }

    public final boolean e1() {
        ny0 ny0Var = this.C;
        if (ny0Var != null) {
            return ny0Var.e1();
        }
        ny0 ny0Var2 = this.D;
        if (ny0Var2 != null) {
            return ny0Var2.e1();
        }
        return false;
    }

    public final void f1() {
        ny0 ny0Var = this.D;
        if (ny0Var != null) {
            ny0Var.f1();
            return;
        }
        ny0 ny0Var2 = this.C;
        if (ny0Var2 != null) {
            ny0Var2.f1();
        }
    }

    public final void g1() {
        ny0 ny0Var = this.D;
        if (ny0Var != null) {
            ny0Var.g1();
        }
        ny0 ny0Var2 = this.C;
        if (ny0Var2 != null) {
            ny0Var2.g1();
        }
        this.C = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h1(defpackage.k44 r4) {
        /*
            r3 = this;
            ny0 r0 = r3.C
            if (r0 == 0) goto L11
            long r1 = defpackage.lu6.a(r4)
            boolean r1 = defpackage.ku6.a(r0, r1)
            r2 = 1
            if (r1 != r2) goto L11
            r1 = r0
            goto L2c
        L11:
            f53 r1 = r3.o
            boolean r1 = r1.B
            if (r1 != 0) goto L19
            r1 = 0
            goto L2a
        L19:
            ez3 r1 = new ez3
            r1.<init>()
            my0 r2 = new my0
            r2.<init>(r1, r3, r4)
            defpackage.im4.h(r3, r2)
            java.lang.Object r1 = r1.o
            l25 r1 = (defpackage.l25) r1
        L2a:
            ny0 r1 = (defpackage.ny0) r1
        L2c:
            if (r1 == 0) goto L3b
            if (r0 != 0) goto L3b
            defpackage.ku6.b(r1, r4)
            ny0 r4 = r3.D
            if (r4 == 0) goto L68
            r4.g1()
            goto L68
        L3b:
            if (r1 != 0) goto L4a
            if (r0 == 0) goto L4a
            ny0 r2 = r3.D
            if (r2 == 0) goto L46
            defpackage.ku6.b(r2, r4)
        L46:
            r0.g1()
            goto L68
        L4a:
            boolean r2 = defpackage.x92.j(r1, r0)
            if (r2 != 0) goto L5b
            if (r1 == 0) goto L55
            defpackage.ku6.b(r1, r4)
        L55:
            if (r0 == 0) goto L68
            r0.g1()
            goto L68
        L5b:
            if (r1 == 0) goto L61
            r1.h1(r4)
            goto L68
        L61:
            ny0 r0 = r3.D
            if (r0 == 0) goto L68
            r0.h1(r4)
        L68:
            r3.C = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny0.h1(k44):void");
    }

    public final void i1() {
        ny0 ny0Var = this.D;
        if (ny0Var != null) {
            ny0Var.i1();
            return;
        }
        ny0 ny0Var2 = this.C;
        if (ny0Var2 != null) {
            ny0Var2.i1();
        }
    }

    @Override // defpackage.l25
    public final Object r() {
        return c53.w;
    }
}
