package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vf1 extends j24 implements pg1 {
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public /* synthetic */ Object v;
    public final /* synthetic */ wf1 w;
    public final /* synthetic */ jk4 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf1(wf1 wf1Var, jk4 jk4Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = wf1Var;
        this.x = jk4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((vf1) r((ne0) obj2, (sb4) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        vf1 vf1Var = new vf1(this.w, this.x, ne0Var);
        vf1Var.v = obj;
        return vf1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        if (r2 < 0) goto L17;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003b -> B:10:0x0059). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r10) {
        /*
            r9 = this;
            wf1 r0 = r9.w
            cu1 r0 = r0.a
            java.lang.Object r1 = r9.v
            sb4 r1 = (defpackage.sb4) r1
            boolean r2 = r9.u
            r3 = 0
            jk4 r4 = r9.x
            r5 = 1
            if (r2 == 0) goto L29
            if (r2 != r5) goto L22
            int r2 = r9.t
            int r6 = r9.s
            int r7 = r9.r
            int r8 = r9.q
            defpackage.u42.R(r10)
            if (r6 == r2) goto L59
            int r3 = r6 + 1
            goto L3d
        L22:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r9)
            r9 = 0
            return r9
        L29:
            defpackage.u42.R(r10)
            int r10 = r0.b
            int r2 = r4.b
            int r10 = r10 - r2
            if (r10 < 0) goto L5e
            r7 = r10
            r8 = r3
        L35:
            int r10 = r0.a
            int r2 = r4.a
            int r2 = r10 - r2
            if (r2 < 0) goto L59
        L3d:
            fr3 r10 = new fr3
            p40 r0 = new p40
            r0.<init>(r3, r8)
            r10.<init>(r0, r4)
            r9.v = r1
            r9.q = r8
            r9.r = r7
            r9.s = r3
            r9.t = r2
            r9.u = r5
            r1.c(r9, r10)
            bi0 r9 = defpackage.bi0.o
            return r9
        L59:
            if (r8 == r7) goto L5e
            int r8 = r8 + 1
            goto L35
        L5e:
            t45 r9 = defpackage.t45.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf1.t(java.lang.Object):java.lang.Object");
    }
}
