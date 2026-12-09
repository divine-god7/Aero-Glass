package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bk5 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ jk5 u;
    public final /* synthetic */ p12 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk5(jk5 jk5Var, p12 p12Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = jk5Var;
        this.v = p12Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((bk5) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        p12 p12Var = this.v;
        jk5 jk5Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new bk5(jk5Var, p12Var, ne0Var, (byte) 0);
            default:
                return new bk5(jk5Var, p12Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        p12 p12Var = this.v;
        jk5 jk5Var = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    y02 y02Var = jk5Var.b;
                    fa4 fa4Var = new fa4(p12Var, (byte) 20);
                    this.t = true;
                    if (y02Var.c(this, fa4Var) == bi0Var) {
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
                    y02 y02Var2 = jk5Var.b;
                    long id = p12Var.getId();
                    this.t = true;
                    y02Var2.getClass();
                    if (y02Var2.c(this, new cs0(id, (Object) y02Var2, (byte) 6)) == bi0Var) {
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
