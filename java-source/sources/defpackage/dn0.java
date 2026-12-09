package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class dn0 extends rq4 implements bg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dn0(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(1, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.v;
        Object obj3 = this.u;
        ne0 ne0Var = (ne0) obj;
        switch (b) {
            case u42.s /* 0 */:
                return new dn0((c44) obj3, (bg1) obj2, ne0Var, (byte) 0).t(t45Var);
            default:
                return new dn0((ia1) obj3, (ez3) obj2, ne0Var, (byte) 1).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        Object obj2 = this.u;
        bi0 bi0Var = bi0.o;
        Object obj3 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return obj;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                c44 c44Var = (c44) obj2;
                cn0 cn0Var = new cn0((ne0) null, (bg1) obj3, c44Var);
                this.t = true;
                Object j = c44Var.j(false, cn0Var, this);
                return j == bi0Var ? bi0Var : j;
            default:
                ez3 ez3Var = (ez3) obj3;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    ia1 ia1Var = (ia1) obj2;
                    m04 m04Var = o35.b;
                    Object obj4 = ez3Var.o;
                    if (obj4 == m04Var) {
                        obj4 = null;
                    }
                    this.t = true;
                    if (ia1Var.m(obj4, this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                ez3Var.o = null;
                return t45.a;
        }
    }
}
