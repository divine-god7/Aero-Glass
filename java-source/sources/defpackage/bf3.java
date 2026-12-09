package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bf3 extends rq4 implements pg1 {
    public boolean s;
    public /* synthetic */ Object t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ ym4 x;
    public final /* synthetic */ re y;
    public final /* synthetic */ w83 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf3(boolean z, boolean z2, w83 w83Var, ym4 ym4Var, re reVar, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = z;
        this.v = z2;
        this.w = w83Var;
        this.x = ym4Var;
        this.y = reVar;
        this.z = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((bf3) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        bf3 bf3Var = new bf3(this.u, this.v, this.w, this.x, this.y, this.z, ne0Var);
        bf3Var.t = obj;
        return bf3Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        ai0 ai0Var = (ai0) this.t;
        boolean z = this.s;
        t45 t45Var = t45.a;
        byte b = 1;
        ne0 ne0Var = null;
        if (!z) {
            u42.R(obj);
            jp jpVar = rf3.a;
            if (((Boolean) this.w.getValue()).booleanValue() && !this.u) {
                ym4 ym4Var = this.x;
                boolean z2 = this.v;
                kp0.M(ai0Var, null, new ze3(ym4Var, z2, ne0Var, (byte) 0), 3);
                kp0.M(ai0Var, null, new af3(z2, this.y, (ne0) null), 3);
                kp0.M(ai0Var, null, new ze3(ym4Var, z2, ne0Var, b), 3);
                if (!z2) {
                    long j = rf3.E0;
                    this.t = null;
                    this.s = true;
                    Object A = rf3.A(j, this);
                    bi0 bi0Var = bi0.o;
                    if (A == bi0Var) {
                        return bi0Var;
                    }
                }
            }
            return t45Var;
        }
        if (!z) {
            kp.w("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        u42.R(obj);
        jp jpVar2 = rf3.a;
        ((zf1) this.z.getValue()).a();
        return t45Var;
    }
}
