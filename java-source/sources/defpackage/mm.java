package defpackage;

import com.siddastic.launcher.HomeActivity;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mm extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm(tl3 tl3Var, int i, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 3;
        this.v = tl3Var;
        this.u = i;
        this.w = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((mm) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 1:
                return ((mm) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((mm) r((ne0) obj2, (a84) obj)).t(t45Var);
            default:
                return ((mm) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        int i = this.u;
        Object obj2 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                return new mm((bp2) obj2, (List) this.w, this.u, ne0Var, (byte) 0);
            case 1:
                return new mm((HomeActivity) obj2, (uq1) this.w, this.u, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                mm mmVar = new mm((bp2) obj2, i, ne0Var);
                mmVar.w = obj;
                return mmVar;
            default:
                return new mm((tl3) obj2, i, (w83) this.w, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object f;
        byte b = this.s;
        t45 t45Var = t45.a;
        int i = this.u;
        bi0 bi0Var = bi0.o;
        Object obj2 = this.v;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    int intValue = ((Number) ((List) this.w).get(i)).intValue();
                    this.t = true;
                    if (bp2.j((bp2) obj2, intValue, this) == bi0Var) {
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
            case 1:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    y02 w = ((HomeActivity) obj2).w();
                    uq1 uq1Var = (uq1) this.w;
                    this.t = true;
                    if (w.c(this, new rq1(w, uq1Var, i, b2)) == bi0Var) {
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
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    bp2 bp2Var = (bp2) obj2;
                    xo2 xo2Var = new xo2((a84) this.w, bp2Var, (byte) 0);
                    tu0 tu0Var = ((vo2) bp2Var.f.getValue()).i;
                    this.t = true;
                    if (o27.a(xo2Var, i, 100, tu0Var, this) == bi0Var) {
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
            default:
                tl3 tl3Var = (tl3) obj2;
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    w83 w83Var = (w83) this.w;
                    t11 t11Var = fl5.a;
                    zb3 zb3Var = (zb3) w83Var.getValue();
                    if (zb3Var != null && zb3Var.d && tl3Var.d.b.h() != i) {
                        this.t = true;
                        f = tl3Var.f(i, or4.c0(0.0f, 0.0f, null, 7), this);
                        if (f == bi0Var) {
                            break;
                        }
                    }
                } else if (!z4) {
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
    public mm(bp2 bp2Var, int i, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 2;
        this.v = bp2Var;
        this.u = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mm(Object obj, Object obj2, int i, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.w = obj2;
        this.u = i;
    }
}
