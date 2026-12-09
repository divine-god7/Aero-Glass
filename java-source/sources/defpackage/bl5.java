package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bl5 extends j24 implements pg1 {
    public boolean q;
    public /* synthetic */ Object r;

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((bl5) r((ne0) obj2, (wq4) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        bl5 bl5Var = new bl5(2, ne0Var);
        bl5Var.r = obj;
        return bl5Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        wq4 wq4Var = (wq4) this.r;
        boolean z = this.q;
        if (!z) {
            u42.R(obj);
            this.r = null;
            this.q = true;
            t11 t11Var = fl5.a;
            Object m = fl5.m(wq4Var, rs3.p, this);
            bi0 bi0Var = bi0.o;
            if (m == bi0Var) {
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
