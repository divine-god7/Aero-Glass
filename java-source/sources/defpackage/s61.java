package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s61 extends rq4 implements pg1 {
    public byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ short v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public s61(boolean z, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = z;
        this.v = (int) j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((s61) r((ne0) obj2, (yv3) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        s61 s61Var = new s61(this.u, this.v, ne0Var);
        s61Var.t = obj;
        return s61Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004d, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0038, code lost:
    
        if (defpackage.w70.y(2400, r7) == r4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004b, code lost:
    
        if (defpackage.w70.y(r5, r7) == r4) goto L19;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x004b -> B:6:0x0029). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.t
            yv3 r0 = (defpackage.yv3) r0
            byte r1 = r7.s
            r2 = 2
            r3 = 1
            bi0 r4 = defpackage.bi0.o
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L14
            defpackage.u42.R(r8)
            goto L29
        L14:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            r7 = 0
            return r7
        L1b:
            defpackage.u42.R(r8)
            goto L3b
        L1f:
            defpackage.u42.R(r8)
            boolean r8 = r7.u
            if (r8 == 0) goto L29
            t45 r7 = defpackage.t45.a
            return r7
        L29:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r0.setValue(r8)
            r7.t = r0
            r7.s = r3
            r5 = 2400(0x960, double:1.186E-320)
            java.lang.Object r8 = defpackage.w70.y(r5, r7)
            if (r8 != r4) goto L3b
            goto L4d
        L3b:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r0.setValue(r8)
            short r8 = r7.v
            long r5 = (long) r8
            r7.t = r0
            r7.s = r2
            java.lang.Object r8 = defpackage.w70.y(r5, r7)
            if (r8 != r4) goto L29
        L4d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s61.t(java.lang.Object):java.lang.Object");
    }
}
