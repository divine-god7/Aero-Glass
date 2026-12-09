package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gw2 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ re t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;
    public final /* synthetic */ pm3 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw2(re reVar, float f, float f2, pm3 pm3Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = reVar;
        this.u = f;
        this.v = f2;
        this.w = pm3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((gw2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new gw2(this.t, this.u, this.v, this.w, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            Float f = new Float(-(this.w.h() + this.u));
            lm4 b = to.b();
            Float f2 = new Float(this.v);
            this.s = true;
            Object a = re.a(this.t, f, b, f2, null, this, 8);
            bi0 bi0Var = bi0.o;
            if (a == bi0Var) {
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
