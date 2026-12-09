package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pe3 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ pe3(byte b, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
        this.p = z;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z = this.p;
        Object obj4 = this.t;
        Object obj5 = this.s;
        Object obj6 = this.r;
        Object obj7 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                List list = (List) obj7;
                String str = (String) obj6;
                bg1 bg1Var = (bg1) obj5;
                si1 si1Var = (si1) obj4;
                yf yfVar = (yf) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                yfVar.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= (intValue & 8) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var.X();
                    break;
                } else {
                    rf3.m(list, str, bg1Var, si1Var, rf3.x(d53.a, yfVar, z), ih1Var, 0);
                    break;
                }
            default:
                bz4 bz4Var = (bz4) obj;
                bz4Var.getClass();
                ((y4) obj7).a(t57.z(e74.D, bz4Var.o, null, 4));
                ((w83) obj5).setValue(new tg3(bz4Var, (String) obj2, (vy3) obj3));
                kp0.M((ai0) obj6, null, new af3((re) obj4, z, (ne0) null), 3);
                break;
        }
        return t45Var;
    }
}
