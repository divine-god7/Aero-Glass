package defpackage;

import com.siddastic.launcher.overlay.OverlayService;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ri3 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ OverlayService p;

    public /* synthetic */ ri3(OverlayService overlayService, byte b) {
        this.o = b;
        this.p = overlayService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        OverlayService overlayService = this.p;
        Object[] objArr = 0;
        final byte b2 = 2;
        final byte b3 = 1;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                aj3 aj3Var = OverlayService.R;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    final OverlayService overlayService2 = this.p;
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    overlayService2.a(false, d7.I(73716581, new qg1() { // from class: ti3
                        @Override // defpackage.qg1
                        public final Object e(Object obj3, Object obj4, Object obj5) {
                            byte b4 = objArr2;
                            t45 t45Var2 = t45.a;
                            OverlayService overlayService3 = overlayService2;
                            xf2 xf2Var = (xf2) obj3;
                            ih1 ih1Var2 = (ih1) obj4;
                            Integer num = (Integer) obj5;
                            switch (b4) {
                                case u42.s /* 0 */:
                                    num.getClass();
                                    aj3 aj3Var2 = OverlayService.R;
                                    xf2Var.getClass();
                                    c81 c81Var = th4.c;
                                    i33 c = wz.c(g70.p, false);
                                    int hashCode = Long.hashCode(ih1Var2.T);
                                    to3 l = ih1Var2.l();
                                    g53 U = w70.U(ih1Var2, c81Var);
                                    sb0.d.getClass();
                                    ih1Var2.g0();
                                    if (ih1Var2.S) {
                                        ih1Var2.k(gl2.g0);
                                    } else {
                                        ih1Var2.p0();
                                    }
                                    lo4.d(c53.t, ih1Var2, c);
                                    lo4.d(c53.s, ih1Var2, l);
                                    lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                                    lo4.c(ih1Var2);
                                    lo4.d(c53.r, ih1Var2, U);
                                    if (xf2Var.S && xf2Var.W) {
                                        ih1Var2.d0(1794285466);
                                        dq1.e(0, ih1Var2, null, ((Boolean) overlayService3.Q.getValue()).booleanValue());
                                    } else {
                                        ih1Var2.d0(-211699453);
                                    }
                                    ih1Var2.q(false);
                                    t11 t11Var = g5.a;
                                    y4 y4Var = overlayService3.x;
                                    if (y4Var == null) {
                                        x92.g0("analytics");
                                        throw null;
                                    }
                                    b33.a(t11Var.a(y4Var), d7.I(1073620447, new dm2(xf2Var, overlayService3, (byte) 5), ih1Var2), ih1Var2, 48);
                                    ih1Var2.q(true);
                                    return t45Var2;
                                case 1:
                                    int intValue2 = num.intValue();
                                    aj3 aj3Var3 = OverlayService.R;
                                    xf2Var.getClass();
                                    overlayService3.c(xf2Var, ih1Var2, intValue2 & 14);
                                    return t45Var2;
                                default:
                                    int intValue3 = num.intValue();
                                    aj3 aj3Var4 = OverlayService.R;
                                    xf2Var.getClass();
                                    overlayService3.e(xf2Var, ih1Var2, intValue3 & 14);
                                    return t45Var2;
                            }
                        }
                    }, ih1Var), ih1Var, 54, 0);
                    break;
                }
            case 1:
                boolean z = false;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                aj3 aj3Var2 = OverlayService.R;
                if ((intValue2 & 3) != 2) {
                    z = true;
                }
                if (!ih1Var2.U(intValue2 & 1, z)) {
                    ih1Var2.X();
                    break;
                } else {
                    final OverlayService overlayService3 = this.p;
                    overlayService3.a(false, d7.I(602103013, new qg1() { // from class: ti3
                        @Override // defpackage.qg1
                        public final Object e(Object obj3, Object obj4, Object obj5) {
                            byte b4 = b3;
                            t45 t45Var2 = t45.a;
                            OverlayService overlayService32 = overlayService3;
                            xf2 xf2Var = (xf2) obj3;
                            ih1 ih1Var22 = (ih1) obj4;
                            Integer num = (Integer) obj5;
                            switch (b4) {
                                case u42.s /* 0 */:
                                    num.getClass();
                                    aj3 aj3Var22 = OverlayService.R;
                                    xf2Var.getClass();
                                    c81 c81Var = th4.c;
                                    i33 c = wz.c(g70.p, false);
                                    int hashCode = Long.hashCode(ih1Var22.T);
                                    to3 l = ih1Var22.l();
                                    g53 U = w70.U(ih1Var22, c81Var);
                                    sb0.d.getClass();
                                    ih1Var22.g0();
                                    if (ih1Var22.S) {
                                        ih1Var22.k(gl2.g0);
                                    } else {
                                        ih1Var22.p0();
                                    }
                                    lo4.d(c53.t, ih1Var22, c);
                                    lo4.d(c53.s, ih1Var22, l);
                                    lo4.d(c53.u, ih1Var22, Integer.valueOf(hashCode));
                                    lo4.c(ih1Var22);
                                    lo4.d(c53.r, ih1Var22, U);
                                    if (xf2Var.S && xf2Var.W) {
                                        ih1Var22.d0(1794285466);
                                        dq1.e(0, ih1Var22, null, ((Boolean) overlayService32.Q.getValue()).booleanValue());
                                    } else {
                                        ih1Var22.d0(-211699453);
                                    }
                                    ih1Var22.q(false);
                                    t11 t11Var = g5.a;
                                    y4 y4Var = overlayService32.x;
                                    if (y4Var == null) {
                                        x92.g0("analytics");
                                        throw null;
                                    }
                                    b33.a(t11Var.a(y4Var), d7.I(1073620447, new dm2(xf2Var, overlayService32, (byte) 5), ih1Var22), ih1Var22, 48);
                                    ih1Var22.q(true);
                                    return t45Var2;
                                case 1:
                                    int intValue22 = num.intValue();
                                    aj3 aj3Var3 = OverlayService.R;
                                    xf2Var.getClass();
                                    overlayService32.c(xf2Var, ih1Var22, intValue22 & 14);
                                    return t45Var2;
                                default:
                                    int intValue3 = num.intValue();
                                    aj3 aj3Var4 = OverlayService.R;
                                    xf2Var.getClass();
                                    overlayService32.e(xf2Var, ih1Var22, intValue3 & 14);
                                    return t45Var2;
                            }
                        }
                    }, ih1Var2), ih1Var2, 54, 0);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                aj3 aj3Var3 = OverlayService.R;
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    ih1Var3.X();
                    break;
                } else {
                    final OverlayService overlayService4 = this.p;
                    overlayService4.a(false, d7.I(-2121597454, new qg1() { // from class: ti3
                        @Override // defpackage.qg1
                        public final Object e(Object obj3, Object obj4, Object obj5) {
                            byte b4 = b2;
                            t45 t45Var2 = t45.a;
                            OverlayService overlayService32 = overlayService4;
                            xf2 xf2Var = (xf2) obj3;
                            ih1 ih1Var22 = (ih1) obj4;
                            Integer num = (Integer) obj5;
                            switch (b4) {
                                case u42.s /* 0 */:
                                    num.getClass();
                                    aj3 aj3Var22 = OverlayService.R;
                                    xf2Var.getClass();
                                    c81 c81Var = th4.c;
                                    i33 c = wz.c(g70.p, false);
                                    int hashCode = Long.hashCode(ih1Var22.T);
                                    to3 l = ih1Var22.l();
                                    g53 U = w70.U(ih1Var22, c81Var);
                                    sb0.d.getClass();
                                    ih1Var22.g0();
                                    if (ih1Var22.S) {
                                        ih1Var22.k(gl2.g0);
                                    } else {
                                        ih1Var22.p0();
                                    }
                                    lo4.d(c53.t, ih1Var22, c);
                                    lo4.d(c53.s, ih1Var22, l);
                                    lo4.d(c53.u, ih1Var22, Integer.valueOf(hashCode));
                                    lo4.c(ih1Var22);
                                    lo4.d(c53.r, ih1Var22, U);
                                    if (xf2Var.S && xf2Var.W) {
                                        ih1Var22.d0(1794285466);
                                        dq1.e(0, ih1Var22, null, ((Boolean) overlayService32.Q.getValue()).booleanValue());
                                    } else {
                                        ih1Var22.d0(-211699453);
                                    }
                                    ih1Var22.q(false);
                                    t11 t11Var = g5.a;
                                    y4 y4Var = overlayService32.x;
                                    if (y4Var == null) {
                                        x92.g0("analytics");
                                        throw null;
                                    }
                                    b33.a(t11Var.a(y4Var), d7.I(1073620447, new dm2(xf2Var, overlayService32, (byte) 5), ih1Var22), ih1Var22, 48);
                                    ih1Var22.q(true);
                                    return t45Var2;
                                case 1:
                                    int intValue22 = num.intValue();
                                    aj3 aj3Var32 = OverlayService.R;
                                    xf2Var.getClass();
                                    overlayService32.c(xf2Var, ih1Var22, intValue22 & 14);
                                    return t45Var2;
                                default:
                                    int intValue32 = num.intValue();
                                    aj3 aj3Var4 = OverlayService.R;
                                    xf2Var.getClass();
                                    overlayService32.e(xf2Var, ih1Var22, intValue32 & 14);
                                    return t45Var2;
                            }
                        }
                    }, ih1Var3), ih1Var3, 54, 0);
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                b95 b95Var = (b95) obj;
                float floatValue = ((Float) obj2).floatValue();
                aj3 aj3Var4 = OverlayService.R;
                b95Var.getClass();
                overlayService.g().l(floatValue, b95Var);
                break;
            default:
                b95 b95Var2 = (b95) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                aj3 aj3Var5 = OverlayService.R;
                b95Var2.getClass();
                LinkedHashSet linkedHashSet = overlayService.g().n;
                if (!booleanValue) {
                    linkedHashSet.remove(b95Var2);
                    break;
                } else {
                    linkedHashSet.add(b95Var2);
                    break;
                }
        }
        return t45Var;
    }
}
