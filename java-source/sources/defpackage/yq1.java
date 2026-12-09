package defpackage;

import java.time.ZonedDateTime;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yq1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ZonedDateTime p;

    public /* synthetic */ yq1(ZonedDateTime zonedDateTime, int i, byte b) {
        this.o = b;
        this.p = zonedDateTime;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ZonedDateTime zonedDateTime = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                ps1.y(zonedDateTime, ih1Var, e44.Z(1));
                break;
            case 1:
                ps1.S(zonedDateTime, ih1Var, e44.Z(1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ps1.u(zonedDateTime, ih1Var, e44.Z(1));
                break;
            default:
                m74.b(zonedDateTime, ih1Var, e44.Z(1));
                break;
        }
        return t45Var;
    }
}
