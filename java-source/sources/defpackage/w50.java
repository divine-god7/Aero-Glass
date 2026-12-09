package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w50 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public boolean t;
    public final /* synthetic */ int u;
    public final /* synthetic */ re v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w50(int i, re reVar, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = i;
        this.v = reVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((w50) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new w50(this.v, this.u, ne0Var);
            default:
                return new w50(this.u, this.v, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        int i = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    Float f = new Float(i / 100.0f);
                    m35 m0 = or4.m0(1200, 0, d21.a, 2);
                    this.t = true;
                    if (re.a(this.v, f, m0, null, null, this, 12) == bi0Var) {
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
                    if (i > 0) {
                        Float f2 = new Float(0.0f);
                        lm4 c = to.c();
                        this.t = true;
                        if (re.a(this.v, f2, c, null, null, this, 12) == bi0Var) {
                            break;
                        }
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w50(re reVar, int i, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = reVar;
        this.u = i;
    }
}
