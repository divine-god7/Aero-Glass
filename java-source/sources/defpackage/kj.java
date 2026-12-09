package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kj implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ List p;
    public final /* synthetic */ rp3 q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ s32 s;
    public final /* synthetic */ pg1 t;
    public final /* synthetic */ pg1 u;

    public /* synthetic */ kj(List list, rp3 rp3Var, boolean z, s32 s32Var, pg1 pg1Var, pg1 pg1Var2, byte b) {
        this.o = b;
        this.p = list;
        this.q = rp3Var;
        this.r = z;
        this.s = s32Var;
        this.t = pg1Var;
        this.u = pg1Var2;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.o;
        t45 t45Var = t45.a;
        rp3 rp3Var = this.q;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                cn2 cn2Var = (cn2) obj;
                int intValue = ((Number) obj2).intValue();
                ih1 ih1Var = (ih1) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i = intValue2 | (ih1Var.f(cn2Var) ? 4 : 2);
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= ih1Var.d(intValue) ? 32 : 16;
                }
                if (!ih1Var.U(i & 1, (i & 147) != 146)) {
                    ih1Var.X();
                    break;
                } else {
                    bk bkVar = (bk) list.get(intValue);
                    ih1Var.d0(2002583404);
                    mj.d(bkVar, (fw3) rp3Var.get(Long.valueOf(bkVar.a.c)), this.r, this.s, this.t, this.u, ih1Var, 0);
                    ih1Var.q(false);
                    break;
                }
            default:
                jm2 jm2Var = (jm2) obj;
                int intValue3 = ((Number) obj2).intValue();
                ih1 ih1Var2 = (ih1) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i2 = intValue4 | (ih1Var2.f(jm2Var) ? 4 : 2);
                } else {
                    i2 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i2 |= ih1Var2.d(intValue3) ? 32 : 16;
                }
                if (!ih1Var2.U(i2 & 1, (i2 & 147) != 146)) {
                    ih1Var2.X();
                    break;
                } else {
                    bk bkVar2 = (bk) list.get(intValue3);
                    ih1Var2.d0(127658587);
                    mj.a(bkVar2, (fw3) rp3Var.get(Long.valueOf(bkVar2.a.c)), this.r, this.s, this.t, this.u, null, ih1Var2, 0, 64);
                    ih1Var2.q(false);
                    break;
                }
        }
        return t45Var;
    }
}
