package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class hw4 extends f53 implements xk2, g01, wa4 {
    public String C;
    public iw4 D;
    public od1 E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public HashMap J;
    public km3 K;
    public fw4 L;
    public gw4 M;

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        if (r3 != null) goto L12;
     */
    @Override // defpackage.xk2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int K(defpackage.u03 r2, defpackage.d33 r3, int r4) {
        /*
            r1 = this;
            gw4 r3 = r1.M
            if (r3 == 0) goto L14
            boolean r0 = r3.c()
            if (r0 == 0) goto Lb
            goto Lc
        Lb:
            r3 = 0
        Lc:
            if (r3 == 0) goto L14
            km3 r3 = r3.a()
            if (r3 != 0) goto L18
        L14:
            km3 r3 = r1.e1()
        L18:
            r3.d(r2)
            pk2 r1 = r2.getLayoutDirection()
            int r1 = r3.a(r4, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw4.K(u03, d33, int):int");
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0018, code lost:
    
        if (r0 != null) goto L15;
     */
    @Override // defpackage.g01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(defpackage.il2 r11) {
        /*
            r10 = this;
            boolean r0 = r10.B
            if (r0 != 0) goto L6
            goto L98
        L6:
            gw4 r0 = r10.M
            if (r0 == 0) goto L1a
            boolean r1 = r0.c()
            if (r1 == 0) goto L11
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L1a
            km3 r0 = r0.a()
            if (r0 != 0) goto L1e
        L1a:
            km3 r0 = r10.e1()
        L1e:
            ca r1 = r0.j
            if (r1 == 0) goto L9f
            d40 r11 = r11.o
            sk r11 = r11.p
            b40 r2 = r11.i()
            boolean r11 = r0.k
            if (r11 == 0) goto L47
            long r3 = r0.l
            r0 = 32
            long r5 = r3 >> r0
            int r0 = (int) r5
            float r5 = (float) r0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            int r0 = (int) r3
            float r6 = (float) r0
            r2.o()
            r4 = 0
            r7 = 1
            r3 = 0
            r2.g(r3, r4, r5, r6, r7)
        L47:
            iw4 r10 = r10.D     // Catch: java.lang.Throwable -> L53
            kk4 r0 = r10.a     // Catch: java.lang.Throwable -> L53
            yt4 r3 = r0.m     // Catch: java.lang.Throwable -> L53
            if (r3 != 0) goto L51
            yt4 r3 = defpackage.yt4.b     // Catch: java.lang.Throwable -> L53
        L51:
            r6 = r3
            goto L56
        L53:
            r0 = move-exception
            r10 = r0
            goto L99
        L56:
            mf4 r3 = r0.n     // Catch: java.lang.Throwable -> L53
            if (r3 != 0) goto L5c
            mf4 r3 = defpackage.mf4.d     // Catch: java.lang.Throwable -> L53
        L5c:
            r5 = r3
            ux5 r3 = r0.o     // Catch: java.lang.Throwable -> L53
            if (r3 != 0) goto L63
            b81 r3 = defpackage.b81.k     // Catch: java.lang.Throwable -> L53
        L63:
            r7 = r3
            cv4 r0 = r0.a     // Catch: java.lang.Throwable -> L53
            w00 r3 = r0.j()     // Catch: java.lang.Throwable -> L53
            if (r3 == 0) goto L78
            kk4 r10 = r10.a     // Catch: java.lang.Throwable -> L53
            cv4 r10 = r10.a     // Catch: java.lang.Throwable -> L53
            float r4 = r10.l()     // Catch: java.lang.Throwable -> L53
            r1.f(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L53
            goto L93
        L78:
            long r3 = defpackage.b80.l     // Catch: java.lang.Throwable -> L53
            r8 = 16
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 == 0) goto L81
            goto L90
        L81:
            long r3 = r10.b()     // Catch: java.lang.Throwable -> L53
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 == 0) goto L8e
            long r3 = r10.b()     // Catch: java.lang.Throwable -> L53
            goto L90
        L8e:
            long r3 = defpackage.b80.b     // Catch: java.lang.Throwable -> L53
        L90:
            r1.e(r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L53
        L93:
            if (r11 == 0) goto L98
            r2.l()
        L98:
            return
        L99:
            if (r11 == 0) goto L9e
            r2.l()
        L9e:
            throw r10
        L9f:
            km3 r11 = r10.K
            gw4 r10 = r10.M
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache="
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r11 = ", textSubstitution="
            r0.append(r11)
            r0.append(r10)
            java.lang.String r10 = ")"
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            defpackage.k72.b(r10)
            defpackage.kp.o()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw4.Y(il2):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r0 != null) goto L13;
     */
    @Override // defpackage.xk2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.j33 e(defpackage.k33 r8, defpackage.d33 r9, long r10) {
        /*
            r7 = this;
            java.lang.String r0 = "TextStringSimpleNode::measure"
            android.os.Trace.beginSection(r0)
            gw4 r0 = r7.M     // Catch: java.lang.Throwable -> Lcc
            if (r0 == 0) goto L19
            boolean r1 = r0.c()     // Catch: java.lang.Throwable -> Lcc
            if (r1 == 0) goto L10
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 == 0) goto L19
            km3 r0 = r0.a()     // Catch: java.lang.Throwable -> Lcc
            if (r0 != 0) goto L1d
        L19:
            km3 r0 = r7.e1()     // Catch: java.lang.Throwable -> Lcc
        L1d:
            r0.d(r8)     // Catch: java.lang.Throwable -> Lcc
            pk2 r1 = r8.getLayoutDirection()     // Catch: java.lang.Throwable -> Lcc
            boolean r10 = r0.b(r10, r1)     // Catch: java.lang.Throwable -> Lcc
            jm3 r11 = r0.n     // Catch: java.lang.Throwable -> Lcc
            if (r11 == 0) goto L2f
            r11.b()     // Catch: java.lang.Throwable -> Lcc
        L2f:
            ca r11 = r0.j     // Catch: java.lang.Throwable -> Lcc
            r11.getClass()     // Catch: java.lang.Throwable -> Lcc
            ov4 r11 = r11.d     // Catch: java.lang.Throwable -> Lcc
            long r0 = r0.l     // Catch: java.lang.Throwable -> Lcc
            if (r10 == 0) goto La5
            r10 = 2
            cb3 r2 = defpackage.x92.U(r7, r10)     // Catch: java.lang.Throwable -> Lcc
            r2.s1()     // Catch: java.lang.Throwable -> Lcc
            java.util.HashMap r2 = r7.J     // Catch: java.lang.Throwable -> Lcc
            if (r2 != 0) goto L4d
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> Lcc
            r2.<init>(r10)     // Catch: java.lang.Throwable -> Lcc
            r7.J = r2     // Catch: java.lang.Throwable -> Lcc
        L4d:
            b22 r10 = defpackage.l4.a     // Catch: java.lang.Throwable -> Lcc
            android.graphics.Paint$FontMetricsInt r3 = r11.l     // Catch: java.lang.Throwable -> Lcc
            int r4 = r11.h     // Catch: java.lang.Throwable -> Lcc
            float r4 = (float) r4     // Catch: java.lang.Throwable -> Lcc
            int r5 = r11.g     // Catch: java.lang.Throwable -> Lcc
            int r5 = r5 + (-1)
            r6 = 0
            if (r5 != 0) goto L66
            if (r3 == 0) goto L66
            float r5 = r11.h(r6)     // Catch: java.lang.Throwable -> Lcc
            int r3 = r3.ascent     // Catch: java.lang.Throwable -> Lcc
            float r3 = (float) r3     // Catch: java.lang.Throwable -> Lcc
            float r5 = r5 - r3
            goto L6d
        L66:
            android.text.Layout r3 = r11.f     // Catch: java.lang.Throwable -> Lcc
            int r3 = r3.getLineBaseline(r6)     // Catch: java.lang.Throwable -> Lcc
            float r5 = (float) r3     // Catch: java.lang.Throwable -> Lcc
        L6d:
            float r4 = r4 + r5
            r3 = 0
            float r4 = r4 + r3
            int r4 = java.lang.Math.round(r4)     // Catch: java.lang.Throwable -> Lcc
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lcc
            r2.put(r10, r4)     // Catch: java.lang.Throwable -> Lcc
            b22 r10 = defpackage.l4.b     // Catch: java.lang.Throwable -> Lcc
            int r4 = r11.g     // Catch: java.lang.Throwable -> Lcc
            int r4 = r4 + (-1)
            android.graphics.Paint$FontMetricsInt r5 = r11.l     // Catch: java.lang.Throwable -> Lcc
            int r6 = r11.h     // Catch: java.lang.Throwable -> Lcc
            float r6 = (float) r6     // Catch: java.lang.Throwable -> Lcc
            if (r5 == 0) goto L91
            float r11 = r11.h(r4)     // Catch: java.lang.Throwable -> Lcc
            int r4 = r5.ascent     // Catch: java.lang.Throwable -> Lcc
            float r4 = (float) r4     // Catch: java.lang.Throwable -> Lcc
            float r11 = r11 - r4
            goto L98
        L91:
            android.text.Layout r11 = r11.f     // Catch: java.lang.Throwable -> Lcc
            int r11 = r11.getLineBaseline(r4)     // Catch: java.lang.Throwable -> Lcc
            float r11 = (float) r11     // Catch: java.lang.Throwable -> Lcc
        L98:
            float r6 = r6 + r11
            float r6 = r6 + r3
            int r11 = java.lang.Math.round(r6)     // Catch: java.lang.Throwable -> Lcc
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Throwable -> Lcc
            r2.put(r10, r11)     // Catch: java.lang.Throwable -> Lcc
        La5:
            r10 = 32
            long r10 = r0 >> r10
            int r10 = (int) r10     // Catch: java.lang.Throwable -> Lcc
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r11 = (int) r0     // Catch: java.lang.Throwable -> Lcc
            long r0 = defpackage.e44.E(r10, r10, r11, r11)     // Catch: java.lang.Throwable -> Lcc
            ar3 r9 = r9.e(r0)     // Catch: java.lang.Throwable -> Lcc
            java.util.HashMap r7 = r7.J     // Catch: java.lang.Throwable -> Lcc
            r7.getClass()     // Catch: java.lang.Throwable -> Lcc
            f6 r0 = new f6     // Catch: java.lang.Throwable -> Lcc
            r1 = 7
            r0.<init>(r9, r1)     // Catch: java.lang.Throwable -> Lcc
            j33 r7 = r8.z0(r10, r11, r7, r0)     // Catch: java.lang.Throwable -> Lcc
            android.os.Trace.endSection()
            return r7
        Lcc:
            r7 = move-exception
            android.os.Trace.endSection()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw4.e(k33, d33, long):j33");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        if (r2 != null) goto L12;
     */
    @Override // defpackage.xk2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int e0(defpackage.u03 r1, defpackage.d33 r2, int r3) {
        /*
            r0 = this;
            gw4 r2 = r0.M
            if (r2 == 0) goto L14
            boolean r3 = r2.c()
            if (r3 == 0) goto Lb
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 == 0) goto L14
            km3 r2 = r2.a()
            if (r2 != 0) goto L18
        L14:
            km3 r2 = r0.e1()
        L18:
            r2.d(r1)
            pk2 r0 = r1.getLayoutDirection()
            jm3 r0 = r2.e(r0)
            float r0 = r0.a()
            int r0 = defpackage.ok4.c(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw4.e0(u03, d33, int):int");
    }

    public final km3 e1() {
        iw4 iw4Var = this.D;
        km3 km3Var = this.K;
        if (km3Var != null) {
            return km3Var;
        }
        km3 km3Var2 = new km3(this.C, iw4Var, this.E, this.F, this.G, this.H, this.I);
        this.K = km3Var2;
        return km3Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        if (r2 != null) goto L12;
     */
    @Override // defpackage.xk2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(defpackage.u03 r1, defpackage.d33 r2, int r3) {
        /*
            r0 = this;
            gw4 r2 = r0.M
            if (r2 == 0) goto L14
            boolean r3 = r2.c()
            if (r3 == 0) goto Lb
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 == 0) goto L14
            km3 r2 = r2.a()
            if (r2 != 0) goto L18
        L14:
            km3 r2 = r0.e1()
        L18:
            r2.d(r1)
            pk2 r0 = r1.getLayoutDirection()
            jm3 r0 = r2.e(r0)
            float r0 = r0.c()
            int r0 = defpackage.ok4.c(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw4.g(u03, d33, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        if (r3 != null) goto L12;
     */
    @Override // defpackage.xk2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int p(defpackage.u03 r2, defpackage.d33 r3, int r4) {
        /*
            r1 = this;
            gw4 r3 = r1.M
            if (r3 == 0) goto L14
            boolean r0 = r3.c()
            if (r0 == 0) goto Lb
            goto Lc
        Lb:
            r3 = 0
        Lc:
            if (r3 == 0) goto L14
            km3 r3 = r3.a()
            if (r3 != 0) goto L18
        L14:
            km3 r3 = r1.e1()
        L18:
            r3.d(r2)
            pk2 r1 = r2.getLayoutDirection()
            int r1 = r3.a(r4, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw4.p(u03, d33, int):int");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [fw4] */
    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        fw4 fw4Var = this.L;
        fw4 fw4Var2 = fw4Var;
        if (fw4Var == null) {
            final byte b = 0;
            ?? r0 = new bg1(this) { // from class: fw4
                public final /* synthetic */ hw4 p;

                {
                    this.p = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x0131  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x0138  */
                @Override // defpackage.bg1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object k(java.lang.Object r29) {
                    /*
                        Method dump skipped, instructions count: 326
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.fw4.k(java.lang.Object):java.lang.Object");
                }
            };
            this.L = r0;
            fw4Var2 = r0;
        }
        rg rgVar = new rg(this.C);
        ad2[] ad2VarArr = eb4.a;
        hb4Var.b(db4.A, w70.Q(rgVar));
        gw4 gw4Var = this.M;
        if (gw4Var != null) {
            boolean c = gw4Var.c();
            gb4 gb4Var = db4.C;
            ad2[] ad2VarArr2 = eb4.a;
            ad2 ad2Var = ad2VarArr2[17];
            Boolean valueOf = Boolean.valueOf(c);
            gb4Var.getClass();
            hb4Var.b(gb4Var, valueOf);
            rg rgVar2 = new rg(gw4Var.b());
            gb4 gb4Var2 = db4.B;
            ad2 ad2Var2 = ad2VarArr2[16];
            gb4Var2.getClass();
            hb4Var.b(gb4Var2, rgVar2);
        }
        final byte b2 = 1;
        hb4Var.b(sa4.l, new r1(null, new bg1(this) { // from class: fw4
            public final /* synthetic */ hw4 p;

            {
                this.p = this;
            }

            @Override // defpackage.bg1
            public final Object k(Object obj) {
                /*
                    Method dump skipped, instructions count: 326
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.fw4.k(java.lang.Object):java.lang.Object");
            }
        }));
        final byte b3 = 2;
        hb4Var.b(sa4.m, new r1(null, new bg1(this) { // from class: fw4
            public final /* synthetic */ hw4 p;

            {
                this.p = this;
            }

            @Override // defpackage.bg1
            public final Object k(Object obj) {
                /*
                    Method dump skipped, instructions count: 326
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.fw4.k(java.lang.Object):java.lang.Object");
            }
        }));
        hb4Var.b(sa4.n, new r1(null, new cp4(this, (byte) 3)));
        eb4.a(hb4Var, fw4Var2);
    }
}
