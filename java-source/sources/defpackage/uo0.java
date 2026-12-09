package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class uo0 implements ia1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ uo0(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(java.util.Set r5, defpackage.ne0 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.m02
            if (r0 == 0) goto L13
            r0 = r6
            m02 r0 = (defpackage.m02) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            m02 r0 = new m02
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.u42.R(r6)
            goto L46
        L26:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r2
        L2c:
            defpackage.u42.R(r6)
            java.lang.Object r4 = r4.p
            kc5 r4 = (defpackage.kc5) r4
            r0.t = r3
            th0 r6 = r4.b
            v10 r1 = new v10
            r3 = 7
            r1.<init>(r4, r5, r2, r3)
            java.lang.Object r4 = defpackage.kp0.Z(r6, r1, r0)
            bi0 r5 = defpackage.bi0.o
            if (r4 != r5) goto L46
            return r5
        L46:
            t45 r4 = defpackage.t45.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo0.a(java.util.Set, ne0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    @Override // defpackage.ia1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.Object r9, defpackage.ne0 r10) {
        /*
            r8 = this;
            byte r0 = r8.o
            r1 = 1
            bi0 r2 = defpackage.bi0.o
            t45 r3 = defpackage.t45.a
            java.lang.Object r4 = r8.p
            switch(r0) {
                case 0: goto L81;
                case 1: goto L40;
                case 2: goto L36;
                case 3: goto L2f;
                case 4: goto L25;
                case 5: goto L19;
                default: goto Lc;
            }
        Lc:
            ra5 r9 = (defpackage.ra5) r9
            ya5 r4 = (defpackage.ya5) r4
            r8 = 0
            java.lang.Object r8 = r4.a(r8, r10)
            if (r8 != r2) goto L18
            r3 = r8
        L18:
            return r3
        L19:
            t45 r9 = (defpackage.t45) r9
            la5 r4 = (defpackage.la5) r4
            java.lang.Object r8 = r4.j(r10)
            if (r8 != r2) goto L24
            r3 = r8
        L24:
            return r3
        L25:
            n42 r9 = (defpackage.n42) r9
            l14 r4 = (defpackage.l14) r4
            tm3 r8 = r4.u
            r8.setValue(r9)
            return r3
        L2f:
            java.util.Set r9 = (java.util.Set) r9
            java.lang.Object r8 = r8.a(r9, r10)
            return r8
        L36:
            ez3 r4 = (defpackage.ez3) r4
            r4.o = r9
            a r9 = new a
            r9.<init>(r8)
            throw r9
        L40:
            boolean r0 = r10 instanceof defpackage.na1
            if (r0 == 0) goto L53
            r0 = r10
            na1 r0 = (defpackage.na1) r0
            int r5 = r0.t
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L53
            int r5 = r5 - r6
            r0.t = r5
            goto L58
        L53:
            na1 r0 = new na1
            r0.<init>(r8, r10)
        L58:
            java.lang.Object r8 = r0.r
            int r10 = r0.t
            if (r10 == 0) goto L6b
            if (r10 != r1) goto L64
            defpackage.u42.R(r8)
            goto L7f
        L64:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r8)
            r2 = 0
            goto L80
        L6b:
            defpackage.u42.R(r8)
            zv3 r4 = (defpackage.zv3) r4
            if (r9 != 0) goto L74
            m04 r9 = defpackage.o35.b
        L74:
            r0.t = r1
            i10 r8 = r4.s
            java.lang.Object r8 = r8.a(r0, r9)
            if (r8 != r2) goto L7f
            goto L80
        L7f:
            r2 = r3
        L80:
            return r2
        L81:
            t45 r9 = (defpackage.t45) r9
            ep0 r4 = (defpackage.ep0) r4
            m04 r8 = r4.h
            gn4 r8 = r8.l()
            boolean r8 = r8 instanceof defpackage.h81
            if (r8 != 0) goto L96
            java.lang.Object r8 = r4.h(r1, r10)
            if (r8 != r2) goto L96
            r3 = r8
        L96:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo0.m(java.lang.Object, ne0):java.lang.Object");
    }
}
