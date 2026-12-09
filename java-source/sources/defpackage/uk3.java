package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uk3 implements rg1 {
    public final /* synthetic */ List o;
    public final /* synthetic */ s52 p;
    public final /* synthetic */ int q;
    public final /* synthetic */ cu1 r;
    public final /* synthetic */ r40 s;
    public final /* synthetic */ si1 t;
    public final /* synthetic */ s32 u;
    public final /* synthetic */ pg1 v;
    public final /* synthetic */ bg1 w;
    public final /* synthetic */ bg1 x;
    public final /* synthetic */ w83 y;

    public uk3(List list, s52 s52Var, int i, cu1 cu1Var, r40 r40Var, si1 si1Var, s32 s32Var, pg1 pg1Var, bg1 bg1Var, bg1 bg1Var2, w83 w83Var) {
        this.o = list;
        this.p = s52Var;
        this.q = i;
        this.r = cu1Var;
        this.s = r40Var;
        this.t = si1Var;
        this.u = s32Var;
        this.v = pg1Var;
        this.w = bg1Var;
        this.x = bg1Var2;
        this.y = w83Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        Object obj5 = (jm2) obj;
        int intValue = ((Number) obj2).intValue();
        ih1 ih1Var = (ih1) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i = (ih1Var.f(obj5) ? 4 : 2) | intValue2;
        } else {
            i = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i |= ih1Var.d(intValue) ? 32 : 16;
        }
        boolean z3 = false;
        if (ih1Var.U(i & 1, (i & 147) != 146)) {
            mi5 mi5Var = (mi5) this.o.get(intValue);
            ih1Var.d0(-1173070800);
            int size = this.p.size();
            if (intValue == this.q) {
                i2 = size;
                z = true;
            } else {
                i2 = size;
                z = false;
            }
            w83 w83Var = this.y;
            Integer num = (Integer) w83Var.getValue();
            if (num != null && num.intValue() == intValue) {
                z2 = false;
                z3 = true;
            } else {
                z2 = false;
            }
            int i3 = i & 112;
            int i4 = i3 ^ 48;
            boolean z4 = ((i4 <= 32 || !ih1Var.d(intValue)) && (i & 48) != 32) ? z2 : true;
            Object P = ih1Var.P();
            Object obj6 = yb0.a;
            if (z4 || P == obj6) {
                P = new sk3(intValue, w83Var);
                ih1Var.m0(P);
            }
            zf1 zf1Var = (zf1) P;
            bg1 bg1Var = this.x;
            boolean f = ih1Var.f(bg1Var) | (((i4 <= 32 || !ih1Var.d(intValue)) && (i & 48) != 32) ? z2 : true);
            Object P2 = ih1Var.P();
            if (f || P2 == obj6) {
                P2 = new tk3(bg1Var, intValue, w83Var);
                ih1Var.m0(P2);
            }
            zf1 zf1Var2 = (zf1) P2;
            Object P3 = ih1Var.P();
            if (P3 == obj6) {
                P3 = new du0(w83Var, (byte) 1);
                ih1Var.m0(P3);
            }
            j46.c(mi5Var, intValue, i2, z, z3, this.r, this.s, this.t, this.u, this.v, this.w, zf1Var, zf1Var2, (zf1) P3, ih1Var, i3);
            ih1Var.q(z2);
        } else {
            ih1Var.X();
        }
        return t45.a;
    }
}
