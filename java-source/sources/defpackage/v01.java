package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v01 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ g11 u;
    public final /* synthetic */ bk v;
    public final /* synthetic */ String w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v01(g11 g11Var, bk bkVar, String str, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = g11Var;
        this.v = bkVar;
        this.w = str;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((v01) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new v01(this.u, this.v, this.w, ne0Var, (byte) 0);
            default:
                return new v01(this.u, this.v, this.w, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        String str = this.w;
        bk bkVar = this.v;
        g11 g11Var = this.u;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    f44 f44Var = g11Var.e;
                    uk ukVar = bkVar.a;
                    this.t = true;
                    f44Var.getClass();
                    Object G = f44Var.G(ukVar, new ab2(str, (byte) 7), this);
                    if (G != bi0Var) {
                        G = t45Var;
                    }
                    if (G == bi0Var) {
                        break;
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    f44 f44Var2 = g11Var.e;
                    uk ukVar2 = bkVar.a;
                    this.t = true;
                    f44Var2.getClass();
                    Object G2 = f44Var2.G(ukVar2, new ab2(str, (byte) 6), this);
                    if (G2 != bi0Var) {
                        G2 = t45Var;
                    }
                    if (G2 == bi0Var) {
                        break;
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
        }
        return t45Var;
    }
}
