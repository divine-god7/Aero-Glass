package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vo0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public final /* synthetic */ ep0 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vo0(ep0 ep0Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = ep0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((vo0) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        ep0 ep0Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new vo0(ep0Var, ne0Var, (byte) 0);
            default:
                return new vo0(ep0Var, ne0Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (r11 == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        if (r6.g(r10) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0099, code lost:
    
        if (r11.b(r0, r10) == r5) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009c, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x007f, code lost:
    
        if (r11 == r5) goto L42;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.s
            r1 = -1
            r2 = 0
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            bi0 r5 = defpackage.bi0.o
            ep0 r6 = r10.u
            r7 = 1
            r8 = 2
            switch(r0) {
                case 0: goto L55;
                default: goto L10;
            }
        L10:
            m04 r0 = r6.h
            byte r9 = r10.t
            if (r9 == 0) goto L28
            if (r9 == r7) goto L22
            if (r9 != r8) goto L1e
            defpackage.u42.R(r11)
            goto L4b
        L1e:
            defpackage.kp.w(r4)
            goto L54
        L22:
            defpackage.u42.R(r11)     // Catch: java.lang.Throwable -> L26
            goto L41
        L26:
            r10 = move-exception
            goto L4f
        L28:
            defpackage.u42.R(r11)
            gn4 r11 = r0.l()
            boolean r11 = r11 instanceof defpackage.h81
            if (r11 == 0) goto L38
            gn4 r3 = r0.l()
            goto L54
        L38:
            r10.t = r7     // Catch: java.lang.Throwable -> L26
            java.lang.Object r11 = r6.g(r10)     // Catch: java.lang.Throwable -> L26
            if (r11 != r5) goto L41
            goto L49
        L41:
            r10.t = r8
            java.lang.Object r11 = r6.h(r2, r10)
            if (r11 != r5) goto L4b
        L49:
            r3 = r5
            goto L54
        L4b:
            r3 = r11
            gn4 r3 = (defpackage.gn4) r3
            goto L54
        L4f:
            wx3 r3 = new wx3
            r3.<init>(r10, r1)
        L54:
            return r3
        L55:
            byte r0 = r10.t
            t45 r9 = defpackage.t45.a
            if (r0 == 0) goto L6c
            if (r0 == r7) goto L68
            if (r0 != r8) goto L64
            defpackage.u42.R(r11)
        L62:
            r3 = r9
            goto L9c
        L64:
            defpackage.kp.w(r4)
            goto L9c
        L68:
            defpackage.u42.R(r11)
            goto L82
        L6c:
            defpackage.u42.R(r11)
            y8 r11 = r6.i
            r10.t = r7
            java.lang.Object r11 = r11.d
            q90 r11 = (defpackage.q90) r11
            java.lang.Object r11 = r11.j0(r10)
            if (r11 != r5) goto L7e
            goto L7f
        L7e:
            r11 = r9
        L7f:
            if (r11 != r5) goto L82
            goto L9b
        L82:
            e92 r11 = r6.d()
            ha1 r11 = r11.e()
            ha1 r11 = defpackage.b33.s(r11, r1)
            uo0 r0 = new uo0
            r0.<init>(r6, r2)
            r10.t = r8
            java.lang.Object r10 = r11.b(r0, r10)
            if (r10 != r5) goto L62
        L9b:
            r3 = r5
        L9c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo0.t(java.lang.Object):java.lang.Object");
    }
}
