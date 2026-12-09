package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hu4 extends rq4 implements qg1 {
    public boolean s;
    public /* synthetic */ bv3 t;
    public /* synthetic */ long u;
    public final /* synthetic */ ai0 v;
    public final /* synthetic */ w83 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu4(ai0 ai0Var, w83 w83Var, ne0 ne0Var) {
        super(3, ne0Var);
        this.v = ai0Var;
        this.w = w83Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        long j = ((qc3) obj2).a;
        hu4 hu4Var = new hu4(this.v, this.w, (ne0) obj3);
        hu4Var.t = (bv3) obj;
        hu4Var.u = j;
        return hu4Var.t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        w83 w83Var = this.w;
        ai0 ai0Var = this.v;
        if (!z) {
            u42.R(obj);
            bv3 bv3Var = this.t;
            kp0.M(ai0Var, null, new zf2(w83Var, this.u, (ne0) null), 3);
            this.s = true;
            obj = bv3Var.g(this);
            bi0 bi0Var = bi0.o;
            if (obj == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        kp0.M(ai0Var, null, new jy1((ne0) null, w83Var, ((Boolean) obj).booleanValue()), 3);
        return t45.a;
    }
}
