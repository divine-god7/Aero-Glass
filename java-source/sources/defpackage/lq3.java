package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lq3 extends rq4 implements pg1 {
    public long s;
    public boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ yy0 v;
    public final /* synthetic */ iq3 w;
    public final /* synthetic */ float x;
    public final /* synthetic */ w83 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq3(Object obj, yy0 yy0Var, iq3 iq3Var, float f, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = obj;
        this.v = yy0Var;
        this.w = iq3Var;
        this.x = f;
        this.y = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((lq3) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new lq3(this.u, this.v, this.w, this.x, this.y, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        long j;
        boolean z = this.t;
        t45 t45Var = t45.a;
        Object obj2 = this.u;
        if (!z) {
            u42.R(obj);
            if (obj2 == null) {
                return t45Var;
            }
            yy0 yy0Var = this.v;
            long a = yy0Var.a();
            if ((a & 9223372034707292159L) != 9205357640488583168L) {
                yy0Var.c.setValue(Boolean.TRUE);
                po0 W = o35.W(new jq3(yy0Var, (byte) 0));
                kq3 kq3Var = new kq3(a, this.x, null);
                this.s = a;
                this.t = true;
                obj = e44.B(W, kq3Var, this);
                bi0 bi0Var = bi0.o;
                if (obj == bi0Var) {
                    return bi0Var;
                }
                j = a;
            }
            this.w.a(null);
            return t45Var;
        }
        if (!z) {
            kp.w("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = this.s;
        u42.R(obj);
        if ((9223372034707292159L & ((qc3) obj).a) != 9205357640488583168L) {
            ((pg1) this.y.getValue()).f(obj2, new qc3(j));
        }
        this.w.a(null);
        return t45Var;
    }
}
