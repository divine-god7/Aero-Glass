package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dm4 extends rq4 implements qg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm4() {
        super(3, null);
        this.s = (byte) 1;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.s;
        t45 t45Var = t45.a;
        int i = 3;
        switch (b) {
            case u42.s /* 0 */:
                dm4 dm4Var = new dm4(i, (ne0) obj3, (byte) 0);
                dm4Var.t = (s52) obj;
                dm4Var.u = (List) obj2;
                return dm4Var.t(t45Var);
            default:
                dm4 dm4Var2 = new dm4(i, (ne0) obj3, (byte) 1);
                dm4Var2.t = (fb5) obj;
                dm4Var2.u = (vj3) obj2;
                return dm4Var2.t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                s52 s52Var = (s52) this.t;
                List list = (List) this.u;
                u42.R(obj);
                return new dm3(s52Var, o35.Y(list));
            default:
                fb5 fb5Var = (fb5) this.t;
                vj3 vj3Var = (vj3) this.u;
                u42.R(obj);
                return vj3Var != null ? new cb5(vj3Var) : fb5Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dm4(int i, ne0 ne0Var, byte b) {
        super(i, ne0Var);
        this.s = b;
    }
}
