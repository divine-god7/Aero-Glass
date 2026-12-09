package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kq3 extends rq4 implements pg1 {
    public /* synthetic */ long s;
    public final /* synthetic */ long t;
    public final /* synthetic */ float u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq3(long j, float f, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = j;
        this.u = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        long j = ((qc3) obj).a;
        kq3 kq3Var = new kq3(this.t, this.u, (ne0) obj2);
        kq3Var.s = j;
        return kq3Var.t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        kq3 kq3Var = new kq3(this.t, this.u, ne0Var);
        kq3Var.s = ((qc3) obj).a;
        return kq3Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        long j = this.s;
        u42.R(obj);
        return Boolean.valueOf((9223372034707292159L & j) == 9205357640488583168L || qc3.d(qc3.e(j, this.t)) > this.u);
    }
}
