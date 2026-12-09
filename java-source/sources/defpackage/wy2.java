package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wy2 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ re t;
    public final /* synthetic */ float u;
    public final /* synthetic */ qg1 v;
    public final /* synthetic */ w83 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy2(re reVar, float f, qg1 qg1Var, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = reVar;
        this.u = f;
        this.v = qg1Var;
        this.w = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((wy2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new wy2(this.t, this.u, this.v, this.w, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            boolean z2 = this.v != null;
            iw4 iw4Var = bz2.a;
            mw2 mw2Var = (mw2) this.w.getValue();
            this.s = true;
            Object s = bz2.s(this.t, 0.0f, this.u, z2, mw2Var, this);
            bi0 bi0Var = bi0.o;
            if (s == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        return t45.a;
    }
}
