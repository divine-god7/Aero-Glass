package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q05 extends rq4 implements pg1 {
    public final /* synthetic */ float A;
    public final /* synthetic */ w83 B;
    public final /* synthetic */ d84 C;
    public zm4 s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ i05 v;
    public final /* synthetic */ yy0 w;
    public final /* synthetic */ float x;
    public final /* synthetic */ dm3 y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q05(float f, float f2, float f3, ne0 ne0Var, yy0 yy0Var, w83 w83Var, dm3 dm3Var, d84 d84Var, i05 i05Var) {
        super(2, ne0Var);
        this.v = i05Var;
        this.w = yy0Var;
        this.x = f;
        this.y = dm3Var;
        this.z = f2;
        this.A = f3;
        this.B = w83Var;
        this.C = d84Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((q05) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        q05 q05Var = new q05(this.x, this.z, this.A, ne0Var, this.w, this.B, this.y, this.C, this.v);
        q05Var.u = obj;
        return q05Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        zm4 zm4Var;
        ai0 ai0Var = (ai0) this.u;
        boolean z = this.t;
        if (!z) {
            u42.R(obj);
            d84 d84Var = this.C;
            float f = this.x;
            float f2 = this.z;
            float f3 = this.A;
            yy0 yy0Var = this.w;
            w83 w83Var = this.B;
            dm3 dm3Var = this.y;
            i05 i05Var = this.v;
            zm4 M = kp0.M(ai0Var, null, new p05(f, f2, f3, null, yy0Var, w83Var, dm3Var, d84Var, i05Var), 3);
            ta1 ta1Var = new ta1(o35.W(new j05(yy0Var, (byte) 0)), new ze4(2, (ne0) null), (byte) 2);
            re2 re2Var = new re2(i05Var, (byte) 2);
            this.u = null;
            this.s = M;
            this.t = true;
            Object b = ta1Var.b(re2Var, this);
            bi0 bi0Var = bi0.o;
            if (b == bi0Var) {
                return bi0Var;
            }
            zm4Var = M;
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zm4Var = this.s;
            u42.R(obj);
        }
        zm4Var.e(null);
        return t45.a;
    }
}
