package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wq4 implements tu0, ne0 {
    public final /* synthetic */ xq4 o;
    public final x30 p;
    public x30 q;
    public rs3 r = rs3.p;
    public final /* synthetic */ xq4 s;

    public wq4(xq4 xq4Var, x30 x30Var) {
        this.s = xq4Var;
        this.o = xq4Var;
        this.p = x30Var;
    }

    @Override // defpackage.tu0
    public final long A(long j) {
        return this.o.A(j);
    }

    @Override // defpackage.tu0
    public final long B0(float f) {
        return this.o.B0(f);
    }

    @Override // defpackage.tu0
    public final float D(float f) {
        return this.o.b() * f;
    }

    @Override // defpackage.tu0
    public final float L0(int i) {
        return this.o.L0(i);
    }

    @Override // defpackage.tu0
    public final float O0(float f) {
        return f / this.o.b();
    }

    @Override // defpackage.tu0
    public final int P(long j) {
        return this.o.P(j);
    }

    @Override // defpackage.tu0
    public final float T(long j) {
        return this.o.T(j);
    }

    public final Object a(rs3 rs3Var, ne0 ne0Var) {
        x30 x30Var = new x30(1, n63.E(ne0Var));
        x30Var.u();
        this.r = rs3Var;
        this.q = x30Var;
        return x30Var.t();
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.o.b();
    }

    @Override // defpackage.tu0
    public final int d0(float f) {
        return this.o.d0(f);
    }

    public final long e() {
        xq4 xq4Var = this.s;
        long t0 = xq4Var.t0(x92.X(xq4Var).O.h());
        long j = xq4Var.M;
        float max = Math.max(0.0f, Float.intBitsToFloat((int) (t0 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float max2 = Math.max(0.0f, Float.intBitsToFloat((int) (t0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }

    @Override // defpackage.ne0
    public final rh0 g() {
        return p31.o;
    }

    @Override // defpackage.ne0
    public final void h(Object obj) {
        xq4 xq4Var = this.s;
        synchronized (xq4Var.J) {
            xq4Var.I.j(this);
        }
        this.p.h(obj);
    }

    public final x75 j() {
        return x92.X(this.s).O;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(long r8, defpackage.pg1 r10, defpackage.pe0 r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof defpackage.uq4
            if (r0 == 0) goto L13
            r0 = r11
            uq4 r0 = (defpackage.uq4) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            uq4 r0 = new uq4
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            zm4 r7 = r0.r
            defpackage.u42.R(r11)     // Catch: java.lang.Throwable -> L28
            goto L68
        L28:
            r8 = move-exception
            goto L72
        L2a:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r2
        L30:
            defpackage.u42.R(r11)
            r4 = 0
            int r11 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r11 > 0) goto L4a
            x30 r11 = r7.q
            if (r11 == 0) goto L4a
            ss3 r1 = new ss3
            r1.<init>(r8)
            k24 r4 = new k24
            r4.<init>(r1)
            r11.h(r4)
        L4a:
            xq4 r11 = r7.s
            ai0 r11 = r11.S0()
            dy1 r1 = new dy1
            r1.<init>(r8, r7, r2)
            r8 = 3
            zm4 r8 = defpackage.kp0.M(r11, r2, r1, r8)
            r0.r = r8     // Catch: java.lang.Throwable -> L6e
            r0.u = r3     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r11 = r10.f(r7, r0)     // Catch: java.lang.Throwable -> L6e
            bi0 r7 = defpackage.bi0.o
            if (r11 != r7) goto L67
            return r7
        L67:
            r7 = r8
        L68:
            v30 r8 = defpackage.v30.p
            r7.e(r8)
            return r11
        L6e:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L72:
            v30 r9 = defpackage.v30.p
            r7.e(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq4.k(long, pg1, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(long r5, defpackage.pg1 r7, defpackage.ax r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof defpackage.vq4
            if (r0 == 0) goto L13
            r0 = r8
            vq4 r0 = (defpackage.vq4) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            vq4 r0 = new vq4
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.u42.R(r8)     // Catch: defpackage.ss3 -> L3b
            return r8
        L26:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r2
        L2c:
            defpackage.u42.R(r8)
            r0.t = r3     // Catch: defpackage.ss3 -> L3b
            java.lang.Object r4 = r4.k(r5, r7, r0)     // Catch: defpackage.ss3 -> L3b
            bi0 r5 = defpackage.bi0.o
            if (r4 != r5) goto L3a
            return r5
        L3a:
            return r4
        L3b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq4.l(long, pg1, ax):java.lang.Object");
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.o.n();
    }

    @Override // defpackage.tu0
    public final long t0(long j) {
        return this.o.t0(j);
    }

    @Override // defpackage.tu0
    public final float v0(long j) {
        return this.o.v0(j);
    }

    @Override // defpackage.tu0
    public final long z(float f) {
        return this.o.z(f);
    }
}
