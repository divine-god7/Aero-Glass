package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class di5 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ tl3 u;
    public final /* synthetic */ int v;
    public final /* synthetic */ qm3 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ di5(tl3 tl3Var, int i, qm3 qm3Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = tl3Var;
        this.v = i;
        this.w = qm3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((di5) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new di5(this.u, this.v, this.w, ne0Var, (byte) 0);
            default:
                return new di5(this.u, this.v, this.w, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object f;
        byte b = this.s;
        t45 t45Var = t45.a;
        int i = this.v;
        qm3 qm3Var = this.w;
        tl3 tl3Var = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    po0 W = o35.W(new sz4(tl3Var, (byte) 1));
                    ci5 ci5Var = new ci5(i, qm3Var);
                    this.t = true;
                    if (W.b(ci5Var, this) == bi0Var) {
                        break;
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    lm4 lm4Var = li5.a;
                    int y = b33.y(qm3Var.h(), 0, i - 1);
                    this.t = true;
                    f = tl3Var.f(y, or4.c0(0.0f, 0.0f, null, 7), this);
                    if (f == bi0Var) {
                        break;
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
        }
        return bi0Var;
    }
}
