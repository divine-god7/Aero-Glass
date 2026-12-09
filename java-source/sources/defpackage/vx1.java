package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vx1 extends rq4 implements pg1 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte s = 1;
    public boolean t;
    public final /* synthetic */ qm3 u;
    public final /* synthetic */ w83 v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ w83 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx1(zf3 zf3Var, yf3 yf3Var, ef4 ef4Var, y4 y4Var, qm3 qm3Var, w83 w83Var, w83 w83Var2, w83 w83Var3, ne0 ne0Var) {
        super(2, ne0Var);
        this.y = zf3Var;
        this.z = yf3Var;
        this.A = ef4Var;
        this.B = y4Var;
        this.u = qm3Var;
        this.v = w83Var;
        this.w = w83Var2;
        this.x = w83Var3;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((vx1) r(ne0Var, ai0Var)).t(t45Var);
                return t45Var;
            default:
                return ((vx1) r(ne0Var, ai0Var)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.B;
        Object obj3 = this.A;
        Object obj4 = this.z;
        switch (b) {
            case u42.s /* 0 */:
                vx1 vx1Var = new vx1(this.t, (o01) obj4, this.v, (eg0) obj2, this.w, this.x, this.u, (w83) obj3, ne0Var);
                vx1Var.y = obj;
                return vx1Var;
            default:
                return new vx1((zf3) this.y, (yf3) obj4, (ef4) obj3, (y4) obj2, this.u, this.v, this.w, this.x, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        w83 w83Var = this.x;
        Object obj2 = this.A;
        Object obj3 = this.z;
        qm3 qm3Var = this.u;
        Object obj4 = this.B;
        switch (b) {
            case u42.s /* 0 */:
                ai0 ai0Var = (ai0) this.y;
                u42.R(obj);
                if (this.t) {
                    w83 w83Var2 = this.w;
                    w83 w83Var3 = this.x;
                    qy1.d(ai0Var, (o01) obj3, this.v, (eg0) obj4, w83Var2, w83Var3);
                    qm3Var.i(-1);
                    qy1.y(w83Var, true);
                    ((zf1) ((w83) obj2).getValue()).a();
                    break;
                }
                break;
            default:
                y4 y4Var = (y4) obj4;
                yf3 yf3Var = (yf3) obj3;
                boolean z = this.t;
                w83 w83Var4 = this.v;
                if (!z) {
                    u42.R(obj);
                    zf3 zf3Var = (zf3) this.y;
                    ef4 ef4Var = (ef4) obj2;
                    zf3Var.getClass();
                    yf3Var.getClass();
                    ef4Var.getClass();
                    kp0.M(zf3Var.e, null, new p((Object) zf3Var, (Object) yf3Var, (Object) ef4Var, (ne0) null, (byte) 22), 3);
                    int ordinal = 1 << yf3Var.ordinal();
                    f44 f44Var = xf3.a;
                    if ((qm3Var.h() & ordinal) == 0) {
                        qm3Var.i(ordinal | qm3Var.h());
                        Map singletonMap = Collections.singletonMap("act", yf3Var.o.o);
                        singletonMap.getClass();
                        y4Var.a(new c5("setup_act", singletonMap));
                        if (yf3Var == yf3.v) {
                            Map singletonMap2 = Collections.singletonMap("action", "shown");
                            singletonMap2.getClass();
                            y4Var.a(new c5("setup_home", singletonMap2));
                        }
                    }
                    if (yf3Var.compareTo(yf3.w) >= 0 && !((Boolean) w83Var4.getValue()).booleanValue()) {
                        yb2 yb2Var = (yb2) this.w.getValue();
                        if (yb2Var != null) {
                            this.t = true;
                            Object D = yb2Var.D(this);
                            bi0 bi0Var = bi0.o;
                            if (D == bi0Var) {
                                break;
                            }
                        }
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                f44 f44Var2 = xf3.a;
                w83Var4.setValue(Boolean.TRUE);
                ((zf1) w83Var.getValue()).a();
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx1(boolean z, o01 o01Var, w83 w83Var, eg0 eg0Var, w83 w83Var2, w83 w83Var3, qm3 qm3Var, w83 w83Var4, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = z;
        this.z = o01Var;
        this.v = w83Var;
        this.B = eg0Var;
        this.w = w83Var2;
        this.x = w83Var3;
        this.u = qm3Var;
        this.A = w83Var4;
    }
}
