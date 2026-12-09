package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dl3 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ tl3 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dl3(tl3 tl3Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = tl3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((dl3) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new dl3(this.u, ne0Var, (byte) 0);
            case 1:
                return new dl3(this.u, ne0Var, (byte) 1);
            default:
                return new dl3(this.u, ne0Var, (byte) 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        r7 = r1.f(r1.d.b.h() + 1, defpackage.or4.c0(0.0f, 0.0f, null, 7), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0096, code lost:
    
        r7 = r1.f(r1.d.b.h() - 1, defpackage.or4.c0(0.0f, 0.0f, null, 7), r7);
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.s
            tl3 r1 = r7.u
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            bi0 r3 = defpackage.bi0.o
            t45 r4 = defpackage.t45.a
            r5 = 0
            r6 = 1
            switch(r0) {
                case 0: goto L74;
                case 1: goto L3a;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r7.t
            if (r0 == 0) goto L1f
            if (r0 != r6) goto L1a
            defpackage.u42.R(r8)
        L18:
            r3 = r4
            goto L39
        L1a:
            defpackage.kp.w(r2)
            r3 = r5
            goto L39
        L1f:
            defpackage.u42.R(r8)
            r7.t = r6
            gd r8 = new gd
            r0 = 2
            r8.<init>(r0, r5, r6)
            r1.getClass()
            b93 r0 = defpackage.b93.o
            java.lang.Object r7 = defpackage.tl3.r(r1, r0, r8, r7)
            if (r7 != r3) goto L36
            goto L37
        L36:
            r7 = r4
        L37:
            if (r7 != r3) goto L18
        L39:
            return r3
        L3a:
            boolean r0 = r7.t
            if (r0 == 0) goto L4a
            if (r0 != r6) goto L45
            defpackage.u42.R(r8)
        L43:
            r3 = r4
            goto L73
        L45:
            defpackage.kp.w(r2)
            r3 = r5
            goto L73
        L4a:
            defpackage.u42.R(r8)
            r7.t = r6
            vl3 r8 = defpackage.wl3.a
            kl3 r8 = r1.d
            qm3 r8 = r8.b
            int r8 = r8.h()
            int r8 = r8 + r6
            int r0 = r1.l()
            if (r8 >= r0) goto L70
            kl3 r8 = r1.d
            qm3 r8 = r8.b
            int r8 = r8.h()
            int r8 = r8 + r6
            java.lang.Object r7 = defpackage.tl3.g(r1, r8, r7)
            if (r7 != r3) goto L70
            goto L71
        L70:
            r7 = r4
        L71:
            if (r7 != r3) goto L43
        L73:
            return r3
        L74:
            boolean r0 = r7.t
            if (r0 == 0) goto L84
            if (r0 != r6) goto L7f
            defpackage.u42.R(r8)
        L7d:
            r3 = r4
            goto La9
        L7f:
            defpackage.kp.w(r2)
            r3 = r5
            goto La9
        L84:
            defpackage.u42.R(r8)
            r7.t = r6
            vl3 r8 = defpackage.wl3.a
            kl3 r8 = r1.d
            qm3 r8 = r8.b
            int r8 = r8.h()
            int r8 = r8 - r6
            if (r8 < 0) goto La6
            kl3 r8 = r1.d
            qm3 r8 = r8.b
            int r8 = r8.h()
            int r8 = r8 - r6
            java.lang.Object r7 = defpackage.tl3.g(r1, r8, r7)
            if (r7 != r3) goto La6
            goto La7
        La6:
            r7 = r4
        La7:
            if (r7 != r3) goto L7d
        La9:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl3.t(java.lang.Object):java.lang.Object");
    }
}
