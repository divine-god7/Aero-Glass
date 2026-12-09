package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public final /* synthetic */ u73 u;
    public final /* synthetic */ dv3 v;
    public final /* synthetic */ v w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(u73 u73Var, dv3 dv3Var, v vVar, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = u73Var;
        this.v = dv3Var;
        this.w = vVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((s) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new s(this.u, this.v, this.w, ne0Var, (byte) 0);
            default:
                return new s(this.u, this.v, this.w, ne0Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r3.a(r9, r10) == r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        if (defpackage.w70.y(r4, r10) == r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        if (r3.a(r9, r10) == r6) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0064, code lost:
    
        if (defpackage.w70.y(r4, r10) == r6) goto L31;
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
            t45 r1 = defpackage.t45.a
            v r2 = r10.w
            u73 r3 = r10.u
            r4 = 0
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            bi0 r6 = defpackage.bi0.o
            r7 = 1
            r8 = 2
            dv3 r9 = r10.v
            switch(r0) {
                case 0: goto L44;
                default: goto L14;
            }
        L14:
            byte r0 = r10.t
            if (r0 == 0) goto L29
            if (r0 == r7) goto L25
            if (r0 != r8) goto L20
            defpackage.u42.R(r11)
            goto L41
        L20:
            defpackage.kp.w(r5)
            r1 = r4
            goto L43
        L25:
            defpackage.u42.R(r11)
            goto L37
        L29:
            defpackage.u42.R(r11)
            long r4 = defpackage.w60.a
            r10.t = r7
            java.lang.Object r11 = defpackage.w70.y(r4, r10)
            if (r11 != r6) goto L37
            goto L3f
        L37:
            r10.t = r8
            java.lang.Object r10 = r3.a(r9, r10)
            if (r10 != r6) goto L41
        L3f:
            r1 = r6
            goto L43
        L41:
            r2.P = r9
        L43:
            return r1
        L44:
            byte r0 = r10.t
            if (r0 == 0) goto L59
            if (r0 == r7) goto L55
            if (r0 != r8) goto L50
            defpackage.u42.R(r11)
            goto L71
        L50:
            defpackage.kp.w(r5)
            r1 = r4
            goto L73
        L55:
            defpackage.u42.R(r11)
            goto L67
        L59:
            defpackage.u42.R(r11)
            long r4 = defpackage.w60.a
            r10.t = r7
            java.lang.Object r11 = defpackage.w70.y(r4, r10)
            if (r11 != r6) goto L67
            goto L6f
        L67:
            r10.t = r8
            java.lang.Object r10 = r3.a(r9, r10)
            if (r10 != r6) goto L71
        L6f:
            r1 = r6
            goto L73
        L71:
            r2.T = r9
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s.t(java.lang.Object):java.lang.Object");
    }
}
