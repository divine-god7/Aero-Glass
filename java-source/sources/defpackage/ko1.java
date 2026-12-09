package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ko1 extends rq4 implements pg1 {
    public yv3 s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ rh0 v;
    public final /* synthetic */ String w;
    public final /* synthetic */ mj1 x;
    public final /* synthetic */ float y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko1(rh0 rh0Var, String str, mj1 mj1Var, float f, float f2, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = rh0Var;
        this.w = str;
        this.x = mj1Var;
        this.y = f;
        this.z = f2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((ko1) r((ne0) obj2, (yv3) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        ko1 ko1Var = new ko1(this.v, this.w, this.x, this.y, this.z, ne0Var);
        ko1Var.u = obj;
        return ko1Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        yv3 yv3Var = (yv3) this.u;
        boolean z = this.t;
        if (!z) {
            u42.R(obj);
            jo1 jo1Var = new jo1(this.w, this.x, this.y, this.z, null);
            this.u = null;
            this.s = yv3Var;
            this.t = true;
            obj = kp0.Z(this.v, jo1Var, this);
            bi0 bi0Var = bi0.o;
            if (obj == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yv3Var = this.s;
            u42.R(obj);
        }
        yv3Var.setValue(obj);
        return t45.a;
    }
}
