package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iw2 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ float t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ re v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw2(float f, boolean z, re reVar, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = f;
        this.u = z;
        this.v = reVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((iw2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new iw2(this.t, this.u, this.v, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            this.s = true;
            Object g = i47.g(this.u, this.v, 0.0f, this.t, this);
            bi0 bi0Var = bi0.o;
            if (g == bi0Var) {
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
