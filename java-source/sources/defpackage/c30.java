package defpackage;

import java.time.ZonedDateTime;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class c30 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ List p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ ZonedDateTime r;
    public final /* synthetic */ int s;

    public /* synthetic */ c30(List list, int i, ZonedDateTime zonedDateTime, boolean z) {
        this.p = list;
        this.s = i;
        this.r = zonedDateTime;
        this.q = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.s;
        boolean z = this.q;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    int i2 = 0;
                    for (Object obj3 : v70.K0(list, i)) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            w70.g0();
                            throw null;
                        }
                        g30.a((z20) obj3, this.r, null, z && i2 == 0, ih1Var, 0, 4);
                        i2 = i3;
                    }
                } else {
                    ih1Var.X();
                }
                return t45Var;
            default:
                ((Integer) obj2).getClass();
                ps1.P(e44.Z(1 | i), (ih1) obj, this.r, list, z);
                return t45Var;
        }
    }

    public /* synthetic */ c30(List list, boolean z, ZonedDateTime zonedDateTime, int i) {
        this.p = list;
        this.q = z;
        this.r = zonedDateTime;
        this.s = i;
    }
}
