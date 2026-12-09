package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xy2 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ re t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;
    public final /* synthetic */ float w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy2(re reVar, float f, float f2, float f3, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = reVar;
        this.u = f;
        this.v = f2;
        this.w = f3;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((xy2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new xy2(this.t, this.u, this.v, this.w, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            re reVar = this.t;
            Float f = new Float(b33.x(((Number) reVar.d()).floatValue() + this.u, -this.v, this.w));
            this.s = true;
            Object e = reVar.e(this, f);
            bi0 bi0Var = bi0.o;
            if (e == bi0Var) {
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
