package defpackage;

import java.time.ZonedDateTime;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class rm implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ zf1 r;
    public final /* synthetic */ int s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ rm(si1 si1Var, d52 d52Var, String str, boolean z, zf1 zf1Var, zf1 zf1Var2, int i) {
        this.t = si1Var;
        this.q = d52Var;
        this.u = str;
        this.p = z;
        this.r = zf1Var;
        this.v = zf1Var2;
        this.s = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.s;
        Object obj3 = this.q;
        Object obj4 = this.v;
        Object obj5 = this.u;
        Object obj6 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i | 1);
                kn6.a((si1) obj6, (g53) obj3, this.p, this.r, (pg1) obj5, (fn) obj4, (ih1) obj, Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(i | 1);
                le0.c((String) obj6, this.p, (ge0) obj5, (g53) obj3, (qg1) obj4, this.r, (ih1) obj, Z2);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                int Z3 = e44.Z(i | 1);
                bz2.l((si1) obj6, (d52) obj3, (String) obj5, this.p, this.r, (zf1) obj4, (ih1) obj, Z3);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z4 = e44.Z(i | 1);
                bz2.f((si1) obj6, (cv2) obj5, this.p, (ZonedDateTime) obj4, this.r, (g53) obj3, (ih1) obj, Z4);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ rm(si1 si1Var, cv2 cv2Var, boolean z, ZonedDateTime zonedDateTime, zf1 zf1Var, g53 g53Var, int i) {
        this.t = si1Var;
        this.u = cv2Var;
        this.p = z;
        this.v = zonedDateTime;
        this.r = zf1Var;
        this.q = g53Var;
        this.s = i;
    }

    public /* synthetic */ rm(si1 si1Var, g53 g53Var, boolean z, zf1 zf1Var, pg1 pg1Var, fn fnVar, int i) {
        this.t = si1Var;
        this.q = g53Var;
        this.p = z;
        this.r = zf1Var;
        this.u = pg1Var;
        this.v = fnVar;
        this.s = i;
    }

    public /* synthetic */ rm(String str, boolean z, ge0 ge0Var, g53 g53Var, qg1 qg1Var, zf1 zf1Var, int i) {
        this.t = str;
        this.p = z;
        this.u = ge0Var;
        this.q = g53Var;
        this.v = qg1Var;
        this.r = zf1Var;
        this.s = i;
    }
}
