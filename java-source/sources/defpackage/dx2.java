package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dx2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ gx2 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dx2(gx2 gx2Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = gx2Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((dx2) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        gx2 gx2Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new dx2(gx2Var, ne0Var, (byte) 0);
            default:
                return new dx2(gx2Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        gx2 gx2Var = this.u;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    ha1 z2 = w70.z(new fd(gx2Var.b.b, (byte) 11));
                    ax2 ax2Var = new ax2(gx2Var, (byte) 0);
                    this.t = true;
                    if (z2.b(ax2Var, this) == bi0Var) {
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
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    ha1 z4 = w70.z(new fd(gx2Var.b.b, (byte) 12));
                    ax2 ax2Var2 = new ax2(gx2Var, b2);
                    this.t = true;
                    if (z4.b(ax2Var2, this) == bi0Var) {
                        break;
                    }
                } else if (!z3) {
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
