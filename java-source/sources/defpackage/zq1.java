package defpackage;

import java.time.ZonedDateTime;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zq1 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ uq1 p;
    public final /* synthetic */ ZonedDateTime q;
    public final /* synthetic */ ay r;
    public final /* synthetic */ String s;

    public /* synthetic */ zq1(uq1 uq1Var, ZonedDateTime zonedDateTime, ay ayVar, String str) {
        this.p = uq1Var;
        this.q = zonedDateTime;
        this.r = ayVar;
        this.s = str;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ps1.s(this.p, this.q, this.r, this.s, ih1Var, 0);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                ps1.s(this.p, this.q, this.r, this.s, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ zq1(uq1 uq1Var, ZonedDateTime zonedDateTime, ay ayVar, String str, int i) {
        this.p = uq1Var;
        this.q = zonedDateTime;
        this.r = ayVar;
        this.s = str;
    }
}
