package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ij extends rq4 implements pg1 {
    public byte s;
    public final /* synthetic */ List t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ bp2 x;
    public final /* synthetic */ ym2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij(List list, int i, int i2, boolean z, bp2 bp2Var, ym2 ym2Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = list;
        this.u = i;
        this.v = i2;
        this.w = z;
        this.x = bp2Var;
        this.y = ym2Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((ij) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new ij(this.t, this.u, this.v, this.w, this.x, this.y, ne0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (defpackage.bp2.j(r4.x, r5, r4) == r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        if (defpackage.ym2.i(r4.y, r5, r4) == r3) goto L17;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r5) {
        /*
            r4 = this;
            byte r0 = r4.s
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 == r2) goto L12
            if (r0 != r1) goto Lb
            goto L12
        Lb:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            r4 = 0
            return r4
        L12:
            defpackage.u42.R(r5)
            goto L46
        L16:
            defpackage.u42.R(r5)
            java.util.List r5 = r4.t
            int r0 = r4.u
            java.lang.Object r5 = r5.get(r0)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            int r0 = r4.v
            int r5 = r5 + r0
            boolean r0 = r4.w
            bi0 r3 = defpackage.bi0.o
            if (r0 == 0) goto L3b
            r4.s = r2
            bp2 r0 = r4.x
            java.lang.Object r4 = defpackage.bp2.j(r0, r5, r4)
            if (r4 != r3) goto L46
            goto L45
        L3b:
            r4.s = r1
            ym2 r0 = r4.y
            java.lang.Object r4 = defpackage.ym2.i(r0, r5, r4)
            if (r4 != r3) goto L46
        L45:
            return r3
        L46:
            t45 r4 = defpackage.t45.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij.t(java.lang.Object):java.lang.Object");
    }
}
