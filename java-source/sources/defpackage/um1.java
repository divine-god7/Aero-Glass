package defpackage;

import java.time.LocalDate;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class um1 implements pg1 {
    public final /* synthetic */ byte o = 2;
    public final /* synthetic */ si1 p;
    public final /* synthetic */ zf1 q;
    public final /* synthetic */ g53 r;
    public final /* synthetic */ yf s;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ um1(si1 si1Var, cu1 cu1Var, r40 r40Var, bg1 bg1Var, zf1 zf1Var, g53 g53Var, bg1 bg1Var2, yf yfVar, dd5 dd5Var, int i) {
        this.p = si1Var;
        this.u = cu1Var;
        this.v = r40Var;
        this.w = bg1Var;
        this.q = zf1Var;
        this.r = g53Var;
        this.x = bg1Var2;
        this.s = yfVar;
        this.y = dd5Var;
        this.t = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.t;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.v;
        Object obj7 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i | 1);
                ym1.c((vy3) obj7, (String) obj6, (String) obj5, (d52) obj3, (String) obj4, this.p, this.q, this.r, this.s, (ih1) obj, Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(i | 1);
                sq1.b((vq1) obj7, this.p, (bg1) obj6, this.q, (bg1) obj5, this.r, (qs1) obj4, this.s, (LocalDate) obj3, (ih1) obj, Z2);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z3 = e44.Z(i | 1);
                on6.a(this.p, (cu1) obj7, (r40) obj6, (bg1) obj5, this.q, this.r, (bg1) obj4, this.s, (dd5) obj3, (ih1) obj, Z3);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ um1(vq1 vq1Var, si1 si1Var, bg1 bg1Var, zf1 zf1Var, bg1 bg1Var2, g53 g53Var, qs1 qs1Var, yf yfVar, LocalDate localDate, int i) {
        this.u = vq1Var;
        this.p = si1Var;
        this.v = bg1Var;
        this.q = zf1Var;
        this.w = bg1Var2;
        this.r = g53Var;
        this.x = qs1Var;
        this.s = yfVar;
        this.y = localDate;
        this.t = i;
    }

    public /* synthetic */ um1(vy3 vy3Var, String str, String str2, d52 d52Var, String str3, si1 si1Var, zf1 zf1Var, g53 g53Var, yf yfVar, int i) {
        this.u = vy3Var;
        this.v = str;
        this.w = str2;
        this.y = d52Var;
        this.x = str3;
        this.p = si1Var;
        this.q = zf1Var;
        this.r = g53Var;
        this.s = yfVar;
        this.t = i;
    }
}
