package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class re3 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ re3(pg1 pg1Var, vy4 vy4Var, boolean z) {
        this.o = (byte) 3;
        this.r = pg1Var;
        this.q = vy4Var;
        this.p = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        if (((java.lang.Number) r4.c.d()).floatValue() >= (r6 ? 0.1f : 1.6f)) goto L40;
     */
    @Override // defpackage.zf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a() {
        /*
            r6 = this;
            byte r0 = r6.o
            r1 = 1
            t45 r2 = defpackage.t45.a
            java.lang.Object r3 = r6.q
            java.lang.Object r4 = r6.r
            boolean r6 = r6.p
            switch(r0) {
                case 0: goto L83;
                case 1: goto L73;
                case 2: goto L4e;
                case 3: goto L3f;
                case 4: goto L24;
                default: goto Le;
            }
        Le:
            dd5 r4 = (defpackage.dd5) r4
            zf1 r3 = (defpackage.zf1) r3
            if (r6 == 0) goto L20
            kn4 r6 = r4.d
            r6.getClass()
            r0 = 0
            java.lang.String r1 = ""
            r6.k(r0, r1)
            goto L23
        L20:
            r3.a()
        L23:
            return r2
        L24:
            s85 r4 = (defpackage.s85) r4
            c23 r3 = (defpackage.c23) r3
            qm3 r0 = r4.f
            int r5 = r0.h()
            int r5 = r5 + r1
            r0.i(r5)
            if (r6 == 0) goto L3b
            java.util.LinkedHashSet r6 = r4.m
            b95 r0 = defpackage.b95.o
            r6.add(r0)
        L3b:
            r4.a(r3)
            return r2
        L3f:
            pg1 r4 = (defpackage.pg1) r4
            vy4 r3 = (defpackage.vy4) r3
            java.lang.String r0 = r3.a
            r6 = r6 ^ r1
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r4.f(r0, r6)
            return r2
        L4e:
            wd4 r4 = (defpackage.wd4) r4
            wd4 r3 = (defpackage.wd4) r3
            if (r6 == 0) goto L5d
            wd4[] r6 = new defpackage.wd4[]{r4, r3}
            java.util.ArrayList r6 = defpackage.aq.u0(r6)
            goto L6e
        L5d:
            wd4 r6 = defpackage.wd4.o
            if (r4 != r6) goto L66
            java.util.List r6 = defpackage.w70.Q(r4)
            goto L6e
        L66:
            wd4[] r6 = new defpackage.wd4[]{r6, r4}
            java.util.List r6 = defpackage.w70.R(r6)
        L6e:
            tm3 r6 = defpackage.ux5.x(r6)
            return r6
        L73:
            zf1 r3 = (defpackage.zf1) r3
            w83 r4 = (defpackage.w83) r4
            if (r6 == 0) goto L7d
            r3.a()
            goto L82
        L7d:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r4.setValue(r6)
        L82:
            return r2
        L83:
            ym4 r4 = (defpackage.ym4) r4
            zf1 r3 = (defpackage.zf1) r3
            yf3 r0 = r4.c()
            yf3 r2 = defpackage.yf3.p
            if (r0 != r2) goto La9
            re r0 = r4.c
            java.lang.Object r0 = r0.d()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            if (r6 == 0) goto La1
            r6 = 1036831949(0x3dcccccd, float:0.1)
            goto La4
        La1:
            r6 = 1070386381(0x3fcccccd, float:1.6)
        La4:
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto La9
            goto Laa
        La9:
            r1 = 0
        Laa:
            if (r1 == 0) goto Laf
            r3.a()
        Laf:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re3.a():java.lang.Object");
    }

    public /* synthetic */ re3(Object obj, boolean z, Object obj2, byte b) {
        this.o = b;
        this.r = obj;
        this.p = z;
        this.q = obj2;
    }

    public /* synthetic */ re3(boolean z, zf1 zf1Var, w83 w83Var) {
        this.o = (byte) 1;
        this.p = z;
        this.q = zf1Var;
        this.r = w83Var;
    }

    public /* synthetic */ re3(boolean z, Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = z;
        this.r = obj;
        this.q = obj2;
    }
}
