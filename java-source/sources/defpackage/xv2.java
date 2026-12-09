package defpackage;

import java.time.ZonedDateTime;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xv2 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ xv2(zf1 zf1Var, g53 g53Var, zf1 zf1Var2, zf1 zf1Var3, bg1 bg1Var, sg1 sg1Var, rg1 rg1Var, rg1 rg1Var2, boolean z, boolean z2, zf3 zf3Var, int i) {
        this.u = zf1Var;
        this.y = g53Var;
        this.v = zf1Var2;
        this.w = zf1Var3;
        this.p = bg1Var;
        this.t = sg1Var;
        this.q = rg1Var;
        this.x = rg1Var2;
        this.r = z;
        this.s = z2;
        this.z = zf3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        final mw2 mw2Var;
        final si1 si1Var;
        t45 t45Var;
        byte b = this.o;
        t45 t45Var2 = t45.a;
        Object obj3 = this.z;
        Object obj4 = this.x;
        Object obj5 = this.q;
        Object obj6 = this.t;
        Object obj7 = this.p;
        Object obj8 = this.w;
        Object obj9 = this.v;
        Object obj10 = this.y;
        Object obj11 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                i47.a((si1) obj7, (String) obj6, (lz2) obj5, this.r, (zf1) obj11, (zf1) obj9, (g53) obj10, this.s, (zf1) obj8, (zf1) obj4, (ab0) obj3, (ih1) obj, e44.Z(14155777));
                return t45Var2;
            case 1:
                zb3 zb3Var = (zb3) obj6;
                List list = (List) obj11;
                si1 si1Var2 = (si1) obj7;
                mw2 mw2Var2 = (mw2) obj9;
                lz2 lz2Var = (lz2) obj5;
                bv2 bv2Var = (bv2) obj8;
                w83 w83Var = (w83) obj4;
                w83 w83Var2 = (w83) obj10;
                final ZonedDateTime zonedDateTime = (ZonedDateTime) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    return t45Var2;
                }
                d53 d53Var = d53.a;
                if (zb3Var == null) {
                    ih1Var.d0(-2036016922);
                    ih1Var.q(false);
                    mw2Var = mw2Var2;
                    si1Var = si1Var2;
                } else {
                    ih1Var.d0(-2036016921);
                    mw2Var = mw2Var2;
                    si1Var = si1Var2;
                    bz2.g(si1Var, zb3Var, mw2Var, u42.G(d53Var, 0.0f, 0.0f, 0.0f, bz2.w, 7), ih1Var, 3072);
                    ih1Var.q(false);
                }
                int i = 0;
                for (Object obj12 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        w70.g0();
                        throw null;
                    }
                    final cv2 cv2Var = (cv2) obj12;
                    ih1Var.b0(-381281891, cv2Var.a);
                    Object P = ih1Var.P();
                    g70 g70Var = yb0.a;
                    if (P == g70Var) {
                        P = (Boolean) w83Var.getValue();
                        P.getClass();
                        ih1Var.m0(P);
                    }
                    boolean booleanValue = ((Boolean) P).booleanValue();
                    String str = cv2Var.a;
                    boolean z = cv2Var.i;
                    boolean f = ih1Var.f(mw2Var) | ih1Var.h(cv2Var);
                    bv2 bv2Var2 = bv2Var;
                    Object P2 = ih1Var.P();
                    if (f || P2 == g70Var) {
                        t45Var = t45Var2;
                        final byte b2 = 0;
                        P2 = new zf1() { // from class: wx2
                            @Override // defpackage.zf1
                            public final Object a() {
                                byte b3 = b2;
                                t45 t45Var3 = t45.a;
                                cv2 cv2Var2 = cv2Var;
                                mw2 mw2Var3 = mw2Var;
                                switch (b3) {
                                    case u42.s /* 0 */:
                                        mw2Var3.b.k(cv2Var2);
                                        break;
                                    default:
                                        mw2Var3.c.k(cv2Var2);
                                        break;
                                }
                                return t45Var3;
                            }
                        };
                        ih1Var.m0(P2);
                    } else {
                        t45Var = t45Var2;
                    }
                    zf1 zf1Var = (zf1) P2;
                    boolean f2 = ih1Var.f(mw2Var) | ih1Var.h(cv2Var);
                    Object P3 = ih1Var.P();
                    if (f2 || P3 == g70Var) {
                        final byte b3 = 1;
                        P3 = new zf1() { // from class: wx2
                            @Override // defpackage.zf1
                            public final Object a() {
                                byte b32 = b3;
                                t45 t45Var3 = t45.a;
                                cv2 cv2Var2 = cv2Var;
                                mw2 mw2Var3 = mw2Var;
                                switch (b32) {
                                    case u42.s /* 0 */:
                                        mw2Var3.b.k(cv2Var2);
                                        break;
                                    default:
                                        mw2Var3.c.k(cv2Var2);
                                        break;
                                }
                                return t45Var3;
                            }
                        };
                        ih1Var.m0(P3);
                    }
                    zf1 zf1Var2 = (zf1) P3;
                    g53 G = u42.G(d53Var, 0.0f, 0.0f, 0.0f, bz2.w, 7);
                    d53 d53Var2 = d53Var;
                    zf1 zf1Var3 = (bv2Var2.b() && this.r) ? (zf1) w83Var2.getValue() : null;
                    final boolean z2 = this.s;
                    si1 si1Var3 = si1Var;
                    i47.a(si1Var3, str, lz2Var, z, zf1Var, zf1Var2, G, booleanValue, null, zf1Var3, d7.I(2048618383, new rg1() { // from class: xx2
                        @Override // defpackage.rg1
                        public final Object n(Object obj13, Object obj14, Object obj15, Object obj16) {
                            int i3;
                            g53 g53Var = (g53) obj13;
                            zf1 zf1Var4 = (zf1) obj14;
                            ih1 ih1Var2 = (ih1) obj15;
                            int intValue2 = ((Integer) obj16).intValue();
                            g53Var.getClass();
                            zf1Var4.getClass();
                            if ((intValue2 & 6) == 0) {
                                i3 = (ih1Var2.f(g53Var) ? 4 : 2) | intValue2;
                            } else {
                                i3 = intValue2;
                            }
                            if ((intValue2 & 48) == 0) {
                                i3 |= ih1Var2.h(zf1Var4) ? 32 : 16;
                            }
                            if (ih1Var2.U(i3 & 1, (i3 & 147) != 146)) {
                                bz2.f(si1.this, cv2Var, z2, zonedDateTime, zf1Var4, g53Var, ih1Var2, ((i3 << 9) & 57344) | ((i3 << 15) & 458752));
                            } else {
                                ih1Var2.X();
                            }
                            return t45.a;
                        }
                    }, ih1Var), ih1Var, 14155776);
                    ih1Var.q(false);
                    zonedDateTime = zonedDateTime;
                    i = i2;
                    si1Var = si1Var3;
                    bv2Var = bv2Var2;
                    t45Var2 = t45Var;
                    d53Var = d53Var2;
                }
                return t45Var2;
            default:
                ((Integer) obj2).getClass();
                xf3.a((zf1) obj11, (g53) obj10, (zf1) obj9, (zf1) obj8, (bg1) obj7, (sg1) obj6, (rg1) obj5, (rg1) obj4, this.r, this.s, (zf3) obj3, (ih1) obj, e44.Z(14352385));
                return t45Var2;
        }
    }

    public /* synthetic */ xv2(si1 si1Var, String str, lz2 lz2Var, boolean z, zf1 zf1Var, zf1 zf1Var2, g53 g53Var, boolean z2, zf1 zf1Var3, zf1 zf1Var4, ab0 ab0Var, int i) {
        this.p = si1Var;
        this.t = str;
        this.q = lz2Var;
        this.r = z;
        this.u = zf1Var;
        this.v = zf1Var2;
        this.y = g53Var;
        this.s = z2;
        this.w = zf1Var3;
        this.x = zf1Var4;
        this.z = ab0Var;
    }

    public /* synthetic */ xv2(zb3 zb3Var, List list, si1 si1Var, mw2 mw2Var, lz2 lz2Var, bv2 bv2Var, boolean z, w83 w83Var, w83 w83Var2, boolean z2, ZonedDateTime zonedDateTime) {
        this.t = zb3Var;
        this.u = list;
        this.p = si1Var;
        this.v = mw2Var;
        this.q = lz2Var;
        this.w = bv2Var;
        this.r = z;
        this.x = w83Var;
        this.y = w83Var2;
        this.s = z2;
        this.z = zonedDateTime;
    }
}
