package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wc5 extends rq4 implements pg1 {
    public yv3 s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ k44 v;
    public final /* synthetic */ ic5 w;
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc5(k44 k44Var, ic5 ic5Var, int i, int i2, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = k44Var;
        this.w = ic5Var;
        this.x = i;
        this.y = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((wc5) r((ne0) obj2, (yv3) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        wc5 wc5Var = new wc5(this.v, this.w, this.x, this.y, ne0Var);
        wc5Var.u = obj;
        return wc5Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        yv3 yv3Var = (yv3) this.u;
        boolean z = this.t;
        if (!z) {
            u42.R(obj);
            this.u = null;
            this.s = yv3Var;
            this.t = true;
            obj = this.v.o(this.w, this.x, this.y, this);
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
