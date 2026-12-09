package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class no extends rq4 implements pg1 {
    public final /* synthetic */ w83 A;
    public final /* synthetic */ w83 B;
    public int s;
    public int t;
    public byte u;
    public /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ re x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ re z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no(Object obj, re reVar, boolean z, re reVar2, w83 w83Var, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = obj;
        this.x = reVar;
        this.y = z;
        this.z = reVar2;
        this.A = w83Var;
        this.B = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((no) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        no noVar = new no(this.w, this.x, this.y, this.z, this.A, this.B, ne0Var);
        noVar.v = obj;
        return noVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005a, code lost:
    
        if (defpackage.n63.x(r12).a(r13, r14) == r11) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
    
        if (defpackage.ko6.a(r14, r13) == r11) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b6, code lost:
    
        if (defpackage.ko6.a(r14, r13) == r11) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005a -> B:15:0x005d). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.v
            ai0 r0 = (defpackage.ai0) r0
            byte r1 = r13.u
            r2 = 0
            w83 r3 = r13.A
            re r4 = r13.z
            re r5 = r13.x
            r6 = 3
            r7 = 2
            r8 = 1
            boolean r9 = r13.y
            r10 = 0
            bi0 r11 = defpackage.bi0.o
            if (r1 == 0) goto L35
            if (r1 == r8) goto L2d
            if (r1 == r7) goto L28
            if (r1 != r6) goto L22
            defpackage.u42.R(r14)
            goto Lb9
        L22:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r13)
            return r10
        L28:
            defpackage.u42.R(r14)
            goto Lc9
        L2d:
            int r1 = r13.t
            int r3 = r13.s
            defpackage.u42.R(r14)
            goto L5d
        L35:
            defpackage.u42.R(r14)
            java.lang.Object r14 = r13.w
            if (r14 == 0) goto L88
            r1 = r2
            r3 = r7
        L3e:
            if (r1 >= r3) goto L5f
            mn r14 = new mn
            r14.<init>(r6)
            r13.v = r0
            r13.s = r3
            r13.t = r1
            r13.u = r8
            rh0 r12 = r13.p
            r12.getClass()
            md r12 = defpackage.n63.x(r12)
            java.lang.Object r14 = r12.a(r13, r14)
            if (r14 != r11) goto L5d
            goto Lb8
        L5d:
            int r1 = r1 + r8
            goto L3e
        L5f:
            mo r14 = new mo
            r14.<init>(r5, r9, r10, r2)
            cr0 r14 = defpackage.kp0.u(r0, r14)
            mo r1 = new mo
            r1.<init>(r4, r9, r10, r8)
            cr0 r0 = defpackage.kp0.u(r0, r1)
            br0[] r1 = new defpackage.br0[r7]
            r1[r2] = r14
            r1[r8] = r0
            java.util.List r14 = defpackage.w70.R(r1)
            java.util.Collection r14 = (java.util.Collection) r14
            r13.v = r10
            r13.u = r7
            java.lang.Object r13 = defpackage.ko6.a(r14, r13)
            if (r13 != r11) goto Lc9
            goto Lb8
        L88:
            lm4 r14 = defpackage.po.a
            java.lang.Object r14 = r3.getValue()
            if (r14 == 0) goto Lc9
            mo r14 = new mo
            r14.<init>(r5, r9, r10, r7)
            cr0 r14 = defpackage.kp0.u(r0, r14)
            mo r1 = new mo
            r1.<init>(r4, r9, r10, r6)
            cr0 r0 = defpackage.kp0.u(r0, r1)
            br0[] r1 = new defpackage.br0[r7]
            r1[r2] = r14
            r1[r8] = r0
            java.util.List r14 = defpackage.w70.R(r1)
            java.util.Collection r14 = (java.util.Collection) r14
            r13.v = r10
            r13.u = r6
            java.lang.Object r14 = defpackage.ko6.a(r14, r13)
            if (r14 != r11) goto Lb9
        Lb8:
            return r11
        Lb9:
            lm4 r14 = defpackage.po.a
            r3.setValue(r10)
            w83 r13 = r13.B
            java.lang.Object r13 = r13.getValue()
            zf1 r13 = (defpackage.zf1) r13
            r13.a()
        Lc9:
            t45 r13 = defpackage.t45.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no.t(java.lang.Object):java.lang.Object");
    }
}
