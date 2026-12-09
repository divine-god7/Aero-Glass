package defpackage;

import java.time.ZonedDateTime;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ny2 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ List p;
    public final /* synthetic */ ab0 q;
    public final /* synthetic */ si1 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ ZonedDateTime t;

    public /* synthetic */ ny2(ab0 ab0Var, si1 si1Var, List list, boolean z, ZonedDateTime zonedDateTime) {
        this.q = ab0Var;
        this.r = si1Var;
        this.p = list;
        this.s = z;
        this.t = zonedDateTime;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ab0 ab0Var = this.q;
        ih1 ih1Var = (ih1) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (b) {
            case u42.s /* 0 */:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    final byte b2 = 1;
                    final si1 si1Var = this.r;
                    final List list = this.p;
                    final boolean z = this.s;
                    final ZonedDateTime zonedDateTime = this.t;
                    ab0Var.e(d7.I(298302947, new pg1() { // from class: vx2
                        @Override // defpackage.pg1
                        public final Object f(Object obj3, Object obj4) {
                            byte b3 = b2;
                            t45 t45Var2 = t45.a;
                            List list2 = list;
                            switch (b3) {
                                case u42.s /* 0 */:
                                    ih1 ih1Var2 = (ih1) obj3;
                                    int intValue2 = ((Integer) obj4).intValue();
                                    if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                                        ih1Var2.X();
                                        break;
                                    } else {
                                        bz2.k(si1Var, (cv2) list2.get(2), z, zonedDateTime, ih1Var2, 0);
                                        break;
                                    }
                                default:
                                    ih1 ih1Var3 = (ih1) obj3;
                                    int intValue3 = ((Integer) obj4).intValue();
                                    if (!ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                                        ih1Var3.X();
                                        break;
                                    } else {
                                        bz2.k(si1Var, (cv2) list2.get(1), z, zonedDateTime, ih1Var3, 0);
                                        break;
                                    }
                            }
                            return t45Var2;
                        }
                    }, ih1Var), ih1Var, 54);
                    break;
                }
            default:
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    final List list2 = this.p;
                    int size = list2.size();
                    final si1 si1Var2 = this.r;
                    if (size <= 3) {
                        if (list2.size() != 3) {
                            ih1Var.d0(-679366981);
                            ih1Var.q(false);
                            break;
                        } else {
                            ih1Var.d0(-1130296789);
                            final byte b3 = 0;
                            final boolean z2 = this.s;
                            final ZonedDateTime zonedDateTime2 = this.t;
                            ab0Var.e(d7.I(-524982335, new pg1() { // from class: vx2
                                @Override // defpackage.pg1
                                public final Object f(Object obj3, Object obj4) {
                                    byte b32 = b3;
                                    t45 t45Var2 = t45.a;
                                    List list22 = list2;
                                    switch (b32) {
                                        case u42.s /* 0 */:
                                            ih1 ih1Var2 = (ih1) obj3;
                                            int intValue2 = ((Integer) obj4).intValue();
                                            if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                                                ih1Var2.X();
                                                break;
                                            } else {
                                                bz2.k(si1Var2, (cv2) list22.get(2), z2, zonedDateTime2, ih1Var2, 0);
                                                break;
                                            }
                                        default:
                                            ih1 ih1Var3 = (ih1) obj3;
                                            int intValue3 = ((Integer) obj4).intValue();
                                            if (!ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                                                ih1Var3.X();
                                                break;
                                            } else {
                                                bz2.k(si1Var2, (cv2) list22.get(1), z2, zonedDateTime2, ih1Var3, 0);
                                                break;
                                            }
                                    }
                                    return t45Var2;
                                }
                            }, ih1Var), ih1Var, 54);
                            ih1Var.q(false);
                            break;
                        }
                    } else {
                        ih1Var.d0(-1130302486);
                        ab0Var.e(d7.I(1032892554, new ux2(si1Var2, list2), ih1Var), ih1Var, 54);
                        ih1Var.q(false);
                        break;
                    }
                }
        }
        return t45Var;
    }

    public /* synthetic */ ny2(List list, ab0 ab0Var, si1 si1Var, boolean z, ZonedDateTime zonedDateTime) {
        this.p = list;
        this.q = ab0Var;
        this.r = si1Var;
        this.s = z;
        this.t = zonedDateTime;
    }
}
