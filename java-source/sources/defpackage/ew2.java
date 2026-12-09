package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ew2 extends rq4 implements pg1 {
    public final /* synthetic */ pm3 A;
    public final /* synthetic */ w83 B;
    public boolean s;
    public final /* synthetic */ float t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ re v;
    public final /* synthetic */ re w;
    public final /* synthetic */ w83 x;
    public final /* synthetic */ re y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew2(float f, boolean z, re reVar, re reVar2, w83 w83Var, re reVar3, float f2, pm3 pm3Var, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = f;
        this.u = z;
        this.v = reVar;
        this.w = reVar2;
        this.x = w83Var;
        this.y = reVar3;
        this.z = f2;
        this.A = pm3Var;
        this.B = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((ew2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new ew2(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        w83 w83Var = this.B;
        try {
            if (!z) {
                u42.R(obj);
                boolean z2 = this.u;
                re reVar = this.v;
                re reVar2 = this.w;
                w83 w83Var2 = this.x;
                re reVar3 = this.y;
                float f = this.z;
                pm3 pm3Var = this.A;
                float f2 = this.t;
                this.s = true;
                Object c = i47.c(z2, reVar, reVar2, w83Var2, reVar3, f, pm3Var, f2, this);
                bi0 bi0Var = bi0.o;
                if (c == bi0Var) {
                    return bi0Var;
                }
            } else {
                if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
            }
            ((zf1) w83Var.getValue()).a();
            return t45.a;
        } catch (Throwable th) {
            ((zf1) w83Var.getValue()).a();
            throw th;
        }
    }
}
