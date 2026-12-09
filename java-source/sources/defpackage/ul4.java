package defpackage;

import android.graphics.Rect;
import android.os.Bundle;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ul4 implements bg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ zf1 p;
    public final /* synthetic */ y4 q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ w83 s;
    public final /* synthetic */ c85 t;
    public final /* synthetic */ lg1 u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ ul4(zf1 zf1Var, y4 y4Var, jk5 jk5Var, qg1 qg1Var, zf1 zf1Var2, hn4 hn4Var, w83 w83Var, w83 w83Var2) {
        this.p = zf1Var;
        this.q = y4Var;
        this.t = jk5Var;
        this.u = qg1Var;
        this.r = zf1Var2;
        this.v = hn4Var;
        this.s = w83Var;
        this.w = w83Var2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        zf1 zf1Var = this.p;
        w83 w83Var = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.w;
        Object obj3 = this.v;
        Object obj4 = this.r;
        lg1 lg1Var = this.u;
        c85 c85Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                hm4 hm4Var = (hm4) c85Var;
                bg1 bg1Var = (bg1) lg1Var;
                b32 b32Var = (b32) obj3;
                String str = (String) obj2;
                zf1 zf1Var2 = (zf1) obj4;
                sn snVar = (sn) obj;
                snVar.getClass();
                ol4 ol4Var = (ol4) w83Var.getValue();
                vy3 vy3Var = ol4Var != null ? ol4Var.b : vy3.e;
                Rect X = kp0.X(vy3Var);
                Bundle bundle = (Bundle) bg1Var.k(vy3Var);
                hm4Var.X();
                me2 h = hm4Var.c.h(snVar, X, bundle);
                a66.b(this.q, zf1Var, e94.v, h);
                a66.c(b32Var, str, hm4Var, zf1Var2, h);
                break;
            case 1:
                vy3 vy3Var2 = (vy3) obj;
                vy3Var2.getClass();
                zf1Var.a();
                tj5.p(this.q, (jk5) c85Var, (qg1) lg1Var, (zf1) obj4, (hn4) obj3, this.s, (w83) obj2, kf2.p, v61.t, vy3Var2, 2048);
                break;
            default:
                vy3 vy3Var3 = (vy3) obj;
                vy3Var3.getClass();
                w83Var.setValue(Boolean.FALSE);
                tj5.o(this.q, (jk5) c85Var, (qg1) lg1Var, this.p, (hn4) obj4, (w83) obj3, (w83) obj2, kf2.r, v61.t, vy3Var3, false, bz4.r);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ul4(w83 w83Var, y4 y4Var, jk5 jk5Var, qg1 qg1Var, zf1 zf1Var, hn4 hn4Var, w83 w83Var2, w83 w83Var3) {
        this.s = w83Var;
        this.q = y4Var;
        this.t = jk5Var;
        this.u = qg1Var;
        this.p = zf1Var;
        this.r = hn4Var;
        this.v = w83Var2;
        this.w = w83Var3;
    }

    public /* synthetic */ ul4(hm4 hm4Var, bg1 bg1Var, w83 w83Var, y4 y4Var, zf1 zf1Var, b32 b32Var, String str, zf1 zf1Var2) {
        this.t = hm4Var;
        this.u = bg1Var;
        this.s = w83Var;
        this.q = y4Var;
        this.p = zf1Var;
        this.v = b32Var;
        this.w = str;
        this.r = zf1Var2;
    }
}
