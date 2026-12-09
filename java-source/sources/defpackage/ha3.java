package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ha3 extends f53 implements l25, aa3 {
    public aa3 C;
    public da3 D;
    public ha3 E;
    public final String F;

    public ha3(aa3 aa3Var, da3 da3Var) {
        this.C = aa3Var;
        this.D = da3Var == null ? new da3() : da3Var;
        this.F = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // defpackage.aa3
    public final long F0(int i, long j) {
        ha3 f1 = this.B ? f1() : null;
        long F0 = f1 != null ? f1.F0(i, j) : 0L;
        return qc3.f(F0, this.C.F0(i, qc3.e(j, F0)));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    @Override // defpackage.aa3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V(long r13, long r15, defpackage.ne0 r17) {
        /*
            r12 = this;
            r1 = r17
            boolean r2 = r1 instanceof defpackage.fa3
            if (r2 == 0) goto L16
            r2 = r1
            fa3 r2 = (defpackage.fa3) r2
            int r3 = r2.v
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.v = r3
        L14:
            r8 = r2
            goto L1e
        L16:
            fa3 r2 = new fa3
            pe0 r1 = (defpackage.pe0) r1
            r2.<init>(r12, r1)
            goto L14
        L1e:
            java.lang.Object r1 = r8.t
            int r2 = r8.v
            r9 = 0
            r10 = 2
            r3 = 1
            bi0 r11 = defpackage.bi0.o
            if (r2 == 0) goto L41
            if (r2 == r3) goto L39
            if (r2 != r10) goto L33
            long r2 = r8.r
            defpackage.u42.R(r1)
            goto L86
        L33:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            return r9
        L39:
            long r2 = r8.s
            long r4 = r8.r
            defpackage.u42.R(r1)
            goto L58
        L41:
            defpackage.u42.R(r1)
            aa3 r1 = r12.C
            r8.r = r13
            r6 = r15
            r8.s = r6
            r8.v = r3
            r4 = r13
            r3 = r1
            java.lang.Object r1 = r3.V(r4, r6, r8)
            if (r1 != r11) goto L56
            goto L84
        L56:
            r4 = r13
            r2 = r15
        L58:
            z65 r1 = (defpackage.z65) r1
            long r6 = r1.i()
            boolean r1 = r12.B
            if (r1 == 0) goto L69
            if (r1 == 0) goto L6b
            ha3 r9 = r12.f1()
            goto L6b
        L69:
            ha3 r9 = r12.E
        L6b:
            if (r9 == 0) goto L8e
            long r0 = defpackage.z65.g(r4, r6)
            long r2 = defpackage.z65.f(r2, r6)
            r8.r = r6
            r8.v = r10
            r13 = r0
            r15 = r2
            r17 = r8
            r12 = r9
            java.lang.Object r1 = r12.V(r13, r15, r17)
            if (r1 != r11) goto L85
        L84:
            return r11
        L85:
            r2 = r6
        L86:
            z65 r1 = (defpackage.z65) r1
            long r0 = r1.i()
            r6 = r2
            goto L90
        L8e:
            r0 = 0
        L90:
            long r0 = defpackage.z65.g(r6, r0)
            z65 r0 = defpackage.z65.a(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha3.V(long, long, ne0):java.lang.Object");
    }

    @Override // defpackage.f53
    public final void W0() {
        da3 da3Var = this.D;
        da3Var.a = this;
        da3Var.b = null;
        this.E = null;
        da3Var.c = new e9(this, (byte) 18);
        da3Var.d = S0();
    }

    @Override // defpackage.aa3
    public final long X(int i, long j, long j2) {
        long X = this.C.X(i, j, j2);
        ha3 f1 = this.B ? f1() : null;
        return qc3.f(X, f1 != null ? f1.X(i, qc3.f(j, X), qc3.e(j2, X)) : 0L);
    }

    @Override // defpackage.f53
    public final void X0() {
        ez3 ez3Var = new ez3();
        im4.f(this, new t5(ez3Var, (byte) 3));
        ha3 ha3Var = (ha3) ((l25) ez3Var.o);
        this.E = ha3Var;
        da3 da3Var = this.D;
        da3Var.b = ha3Var;
        if (da3Var.a == this) {
            da3Var.a = null;
            da3Var.d = null;
            da3Var.c = or4.c;
        }
    }

    public final ai0 e1() {
        ha3 f1 = f1();
        ai0 e1 = f1 != null ? f1.e1() : null;
        if (e1 != null && n63.H(e1)) {
            return e1;
        }
        ai0 ai0Var = this.D.d;
        if (ai0Var != null) {
            return ai0Var;
        }
        kp.w("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    public final ha3 f1() {
        wa3 wa3Var;
        l25 l25Var = null;
        if (!this.B) {
            return null;
        }
        if (!this.o.B) {
            h72.b("visitAncestors called on an unattached node");
        }
        f53 f53Var = this.o.s;
        gl2 X = x92.X(this);
        loop0: while (true) {
            if (X == null) {
                break;
            }
            if ((X.T.f.r & 262144) != 0) {
                while (f53Var != null) {
                    if ((f53Var.q & 262144) != 0) {
                        f53 f53Var2 = f53Var;
                        z83 z83Var = null;
                        while (f53Var2 != null) {
                            if (f53Var2 instanceof l25) {
                                l25 l25Var2 = (l25) f53Var2;
                                if (x92.j(this.F, l25Var2.r()) && ha3.class == l25Var2.getClass()) {
                                    l25Var = l25Var2;
                                    break loop0;
                                }
                            }
                            if ((f53Var2.q & 262144) != 0 && (f53Var2 instanceof gr0)) {
                                int i = 0;
                                for (f53 f53Var3 = ((gr0) f53Var2).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                    if ((f53Var3.q & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            f53Var2 = f53Var3;
                                        } else {
                                            if (z83Var == null) {
                                                z83Var = new z83(new f53[16]);
                                            }
                                            if (f53Var2 != null) {
                                                z83Var.b(f53Var2);
                                                f53Var2 = null;
                                            }
                                            z83Var.b(f53Var3);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            f53Var2 = x92.O(z83Var);
                        }
                    }
                    f53Var = f53Var.s;
                }
            }
            X = X.u();
            f53Var = (X == null || (wa3Var = X.T) == null) ? null : wa3Var.e;
        }
        return (ha3) l25Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r9 == r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // defpackage.aa3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n0(long r7, defpackage.ne0 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.ga3
            if (r0 == 0) goto L13
            r0 = r9
            ga3 r0 = (defpackage.ga3) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L1a
        L13:
            ga3 r0 = new ga3
            pe0 r9 = (defpackage.pe0) r9
            r0.<init>(r6, r9)
        L1a:
            java.lang.Object r9 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 2
            r4 = 1
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            long r6 = r0.r
            defpackage.u42.R(r9)
            goto L6e
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r2
        L35:
            long r7 = r0.r
            defpackage.u42.R(r9)
            goto L53
        L3b:
            defpackage.u42.R(r9)
            boolean r9 = r6.B
            if (r9 == 0) goto L46
            ha3 r2 = r6.f1()
        L46:
            if (r2 == 0) goto L5a
            r0.r = r7
            r0.u = r4
            java.lang.Object r9 = r2.n0(r7, r0)
            if (r9 != r5) goto L53
            goto L6c
        L53:
            z65 r9 = (defpackage.z65) r9
            long r1 = r9.i()
            goto L5c
        L5a:
            r1 = 0
        L5c:
            aa3 r6 = r6.C
            long r7 = defpackage.z65.f(r7, r1)
            r0.r = r1
            r0.u = r3
            java.lang.Object r9 = r6.n0(r7, r0)
            if (r9 != r5) goto L6d
        L6c:
            return r5
        L6d:
            r6 = r1
        L6e:
            z65 r9 = (defpackage.z65) r9
            long r8 = r9.i()
            long r6 = defpackage.z65.g(r6, r8)
            z65 r6 = defpackage.z65.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha3.n0(long, ne0):java.lang.Object");
    }

    @Override // defpackage.l25
    public final Object r() {
        return this.F;
    }
}
