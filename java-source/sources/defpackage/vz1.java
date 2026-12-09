package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vz1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 0;
    public byte t;
    public final /* synthetic */ boolean u;
    public /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz1(re reVar, ne0 ne0Var, sz1 sz1Var, boolean z) {
        super(2, ne0Var);
        this.u = z;
        this.v = reVar;
        this.w = sz1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((vz1) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((vz1) r((ne0) obj2, (yv3) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new vz1((re) this.v, ne0Var, (sz1) this.w, this.u);
            default:
                vz1 vz1Var = new vz1(this.u, (Context) this.w, ne0Var);
                vz1Var.v = obj;
                return vz1Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r1 == r8) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b0, code lost:
    
        if (r0.e(r13, r1) == r8) goto L43;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz1.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz1(boolean z, Context context, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = z;
        this.w = context;
    }
}
