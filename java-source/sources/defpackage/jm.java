package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jm implements rg1 {
    public final /* synthetic */ List o;
    public final /* synthetic */ si1 p;
    public final /* synthetic */ s32 q;
    public final /* synthetic */ pg1 r;
    public final /* synthetic */ pg1 s;
    public final /* synthetic */ q72 t;

    public jm(List list, si1 si1Var, s32 s32Var, pg1 pg1Var, pg1 pg1Var2, q72 q72Var) {
        this.o = list;
        this.p = si1Var;
        this.q = s32Var;
        this.r = pg1Var;
        this.s = pg1Var2;
        this.t = q72Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        jm2 jm2Var = (jm2) obj;
        int intValue = ((Number) obj2).intValue();
        ih1 ih1Var = (ih1) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i = (ih1Var.f(jm2Var) ? 4 : 2) | intValue2;
        } else {
            i = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i |= ih1Var.d(intValue) ? 32 : 16;
        }
        if (ih1Var.U(i & 1, (i & 147) != 146)) {
            gq2 gq2Var = (gq2) this.o.get(intValue);
            ih1Var.d0(-713866165);
            qm.e(gq2Var, this.p, this.q, this.r, this.s, this.t, ih1Var, 0);
            ih1Var.q(false);
        } else {
            ih1Var.X();
        }
        return t45.a;
    }
}
