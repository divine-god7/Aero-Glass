package defpackage;

import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jy1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ w83 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy1(ne0 ne0Var, w83 w83Var, boolean z) {
        super(2, ne0Var);
        this.s = (byte) 2;
        this.u = w83Var;
        this.t = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                return ((jy1) r(ne0Var, ai0Var)).t(t45Var);
            case 1:
                return ((jy1) r(ne0Var, ai0Var)).t(t45Var);
            default:
                ((jy1) r(ne0Var, ai0Var)).t(t45Var);
                return t45Var;
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        w83 w83Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new jy1(w83Var, ne0Var, (byte) 0);
            case 1:
                return new jy1(w83Var, ne0Var, (byte) 1);
            default:
                return new jy1(ne0Var, w83Var, this.t);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    this.t = true;
                    if (w70.y(8000L, this) == bi0Var) {
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                m35 m35Var = qy1.a;
                w83Var.setValue(Boolean.TRUE);
                break;
            case 1:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    WeakHashMap weakHashMap = nb2.a;
                    if (((Integer) w83Var.getValue()) != null) {
                        this.t = true;
                        if (w70.y(3000L, this) == bi0Var) {
                        }
                    }
                    break;
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                WeakHashMap weakHashMap2 = nb2.a;
                w83Var.setValue(null);
                break;
            default:
                u42.R(obj);
                if (((dv3) w83Var.getValue()) != null) {
                    w83Var.setValue(null);
                    break;
                }
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jy1(w83 w83Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = w83Var;
    }
}
