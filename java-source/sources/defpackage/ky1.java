package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ky1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ w83 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky1(boolean z, boolean z2, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = z;
        this.u = z2;
        this.v = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((ky1) r(ne0Var, ai0Var)).t(t45Var);
                return t45Var;
            default:
                return ((ky1) r(ne0Var, ai0Var)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        w83 w83Var = this.v;
        boolean z = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new ky1(this.t, z, w83Var, ne0Var);
            default:
                return new ky1(ne0Var, w83Var, z);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        w83 w83Var = this.v;
        boolean z = this.u;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                if (this.t && z) {
                    m35 m35Var = qy1.a;
                    ((zf1) w83Var.getValue()).a();
                    break;
                }
                break;
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    if (z) {
                        this.t = true;
                        Object y = w70.y(400L, this);
                        bi0 bi0Var = bi0.o;
                        if (y == bi0Var) {
                            break;
                        }
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                List list = pp4.a;
                w83Var.setValue(Boolean.valueOf(z));
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky1(ne0 ne0Var, w83 w83Var, boolean z) {
        super(2, ne0Var);
        this.u = z;
        this.v = w83Var;
    }
}
