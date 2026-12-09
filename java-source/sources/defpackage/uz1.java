package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class uz1 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ sz1 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ re v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz1(re reVar, ne0 ne0Var, sz1 sz1Var, boolean z) {
        super(2, ne0Var);
        this.t = sz1Var;
        this.u = z;
        this.v = reVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((uz1) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new uz1(this.v, ne0Var, this.t, this.u);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            if (this.t.a.h() > 0 && !this.u) {
                Float f = new Float(1.0f);
                lm4 lm4Var = wz1.a;
                this.s = true;
                Object a = re.a(this.v, f, lm4Var, null, null, this, 12);
                bi0 bi0Var = bi0.o;
                if (a == bi0Var) {
                    return bi0Var;
                }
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
