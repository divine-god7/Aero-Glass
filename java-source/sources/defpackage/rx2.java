package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rx2 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ re u;
    public final /* synthetic */ boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx2(boolean z, re reVar, boolean z2, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = z;
        this.u = reVar;
        this.v = z2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((rx2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new rx2(this.t, this.u, this.v, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            if (!this.t) {
                Float f = new Float(0.7f);
                lm4 c0 = this.v ? or4.c0(0.0f, 10000.0f, null, 5) : sx2.a;
                this.s = true;
                Object a = re.a(this.u, f, c0, null, null, this, 12);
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
