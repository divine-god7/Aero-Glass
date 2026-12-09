package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class w4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 0;
    public boolean t;
    public Object u;
    public /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(Context context, mo1 mo1Var, or2 or2Var, el1 el1Var, qm3 qm3Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = context;
        this.v = mo1Var;
        this.w = or2Var;
        this.x = el1Var;
        this.y = qm3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((w4) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.y;
        Object obj3 = this.x;
        Object obj4 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                return new w4((Context) this.u, (mo1) this.v, (or2) obj4, (el1) obj3, (qm3) obj2, ne0Var);
            default:
                w4 w4Var = new w4((ly3) obj4, (ky3) obj3, (md) obj2, ne0Var);
                w4Var.v = obj;
                return w4Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x018a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(ly3 ly3Var, ky3 ky3Var, md mdVar, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = ly3Var;
        this.x = ky3Var;
        this.y = mdVar;
    }
}
