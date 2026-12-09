package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class if3 extends rq4 implements pg1 {
    public final /* synthetic */ re A;
    public byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ List v;
    public final /* synthetic */ ve4 w;
    public final /* synthetic */ re x;
    public final /* synthetic */ w83 y;
    public final /* synthetic */ w83 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if3(boolean z, List list, ve4 ve4Var, re reVar, w83 w83Var, w83 w83Var2, re reVar2, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = z;
        this.v = list;
        this.w = ve4Var;
        this.x = reVar;
        this.y = w83Var;
        this.z = w83Var2;
        this.A = reVar2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((if3) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        if3 if3Var = new if3(this.u, this.v, this.w, this.x, this.y, this.z, this.A, ne0Var);
        if3Var.t = obj;
        return if3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        if (r11.x.e(r11, r0) == r8) goto L24;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.t
            ai0 r0 = (defpackage.ai0) r0
            byte r1 = r11.s
            r2 = 6
            t45 r7 = defpackage.t45.a
            r3 = 2
            r4 = 1
            r6 = 0
            bi0 r8 = defpackage.bi0.o
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L18
            defpackage.u42.R(r12)
            return r7
        L18:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            return r6
        L1e:
            defpackage.u42.R(r12)
            goto L7c
        L22:
            defpackage.u42.R(r12)
            boolean r1 = r11.u
            if (r1 != 0) goto L9b
            jp r1 = defpackage.rf3.a
            w83 r1 = r11.y
            java.lang.Object r9 = r1.getValue()
            java.lang.String r9 = (java.lang.String) r9
            int r9 = r9.length()
            if (r9 != 0) goto L3a
            goto L9b
        L3a:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            w83 r9 = r11.z
            java.lang.Object r9 = r9.getValue()
            cm4 r9 = (defpackage.cm4) r9
            int r9 = r9.ordinal()
            java.util.List r10 = r11.v
            java.lang.Object r9 = r10.get(r9)
            boolean r1 = defpackage.x92.j(r1, r9)
            if (r1 == 0) goto L68
            ve4 r1 = r11.w
            r1.a()
            m70 r1 = new m70
            re r9 = r11.A
            r1.<init>(r9, r6, r2)
            r9 = 3
            defpackage.kp0.M(r0, r6, r1, r9)
        L68:
            java.lang.Float r0 = new java.lang.Float
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1)
            r11.t = r6
            r11.s = r4
            re r1 = r11.x
            java.lang.Object r0 = r1.e(r11, r0)
            if (r0 != r8) goto L7c
            goto L9a
        L7c:
            java.lang.Float r1 = new java.lang.Float
            r0 = 0
            r1.<init>(r0)
            r0 = 350(0x15e, float:4.9E-43)
            r4 = 0
            m35 r2 = defpackage.or4.m0(r0, r4, r6, r2)
            r11.t = r6
            r11.s = r3
            re r0 = r11.x
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r11
            java.lang.Object r0 = defpackage.re.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto L9b
        L9a:
            return r8
        L9b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if3.t(java.lang.Object):java.lang.Object");
    }
}
