package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class um0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ um0(w83 w83Var, bg1 bg1Var) {
        this.o = (byte) 2;
        this.q = w83Var;
        this.p = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        g70 g70Var = yb0.a;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                xs3 xs3Var = (xs3) obj;
                xs3Var.getClass();
                List list = wm0.b;
                ((bg1) w83Var.getValue()).k(bg1Var.k(Float.valueOf(Float.intBitsToFloat((int) (xs3Var.c >> 32)))));
                break;
            case 1:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    String d = ho4.d(2131755501, ih1Var);
                    Object P = ih1Var.P();
                    if (P == g70Var) {
                        P = new he4(w83Var, (byte) 1);
                        ih1Var.m0(P);
                    }
                    g53 V = kp0.V(d7.F(d53Var, (bg1) P), "lockScreenWallpaper");
                    boolean f = ih1Var.f(bg1Var);
                    Object P2 = ih1Var.P();
                    if (f || P2 == g70Var) {
                        P2 = new uj(bg1Var, w83Var, (byte) 6);
                        ih1Var.m0(P2);
                    }
                    vl1.c(d, V, null, (zf1) P2, true, null, 0L, null, null, ih1Var, 24624, 484);
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ow4 ow4Var = ((rx4) w83Var.getValue()).a;
                    Collection collection = ow4Var != null ? ow4Var.b : null;
                    if (collection == null) {
                        collection = s31.o;
                    }
                    rx4 rx4Var = (rx4) w83Var.getValue();
                    ow4 ow4Var2 = rx4Var.a;
                    if (ow4Var2 != null ? ow4Var2.b.isEmpty() : rx4Var.c) {
                        ih1Var2.d0(-1849980295);
                        vl1.c(ho4.d(2131755737, ih1Var2), kp0.V(d53Var, "settingsThemesComingSoon"), null, null, false, null, 0L, null, null, ih1Var2, 48, 508);
                        ih1Var2 = ih1Var2;
                        ih1Var2.q(false);
                    } else {
                        ih1Var2.d0(-1849777524);
                        ih1Var2.q(false);
                    }
                    if (collection.isEmpty()) {
                        ih1Var2.d0(-1849115860);
                        ih1Var2.q(false);
                        break;
                    } else {
                        ih1Var2.d0(-1849726095);
                        g53 C = u42.C(th4.d(d53Var, 1.0f), 12.0f);
                        Collection collection2 = collection;
                        y80 a = w80.a(new np(12.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
                        t45 t45Var2 = t45Var;
                        int hashCode = Long.hashCode(ih1Var2.T);
                        to3 l = ih1Var2.l();
                        g53 U = w70.U(ih1Var2, C);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        boolean z = ih1Var2.S;
                        sf2 sf2Var = gl2.g0;
                        if (z) {
                            ih1Var2.k(sf2Var);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var4, ih1Var2, a);
                        lo4.d(eb0Var3, ih1Var2, l);
                        ru3.u(hashCode, ih1Var2, eb0Var2, ih1Var2);
                        lo4.d(eb0Var, ih1Var2, U);
                        ih1Var2.d0(-370180621);
                        char c = 3;
                        ArrayList o0 = v70.o0(collection2, 3);
                        int size = o0.size();
                        int i = 0;
                        while (i < size) {
                            int i2 = i + 1;
                            List list2 = (List) o0.get(i);
                            char c2 = c;
                            ArrayList arrayList = o0;
                            u44 a2 = t44.a(new np(12.0f, true, new kp((byte) 0)), g70.y, ih1Var2, 6);
                            t45 t45Var3 = t45Var2;
                            int hashCode2 = Long.hashCode(ih1Var2.T);
                            to3 l2 = ih1Var2.l();
                            g53 U2 = w70.U(ih1Var2, d53Var);
                            sb0.d.getClass();
                            ih1Var2.g0();
                            if (ih1Var2.S) {
                                ih1Var2.k(sf2Var);
                            } else {
                                ih1Var2.p0();
                            }
                            lo4.d(eb0Var4, ih1Var2, a2);
                            lo4.d(eb0Var3, ih1Var2, l2);
                            ru3.u(hashCode2, ih1Var2, eb0Var2, ih1Var2);
                            lo4.d(eb0Var, ih1Var2, U2);
                            ih1Var2.d0(-651377069);
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                l40 l40Var = (l40) it.next();
                                rx4 rx4Var2 = (rx4) w83Var.getValue();
                                boolean f2 = ih1Var2.f(bg1Var) | ih1Var2.h(l40Var);
                                Object P3 = ih1Var2.P();
                                if (f2 || P3 == g70Var) {
                                    P3 = new qq3((Object) bg1Var, (Object) l40Var, (byte) 14);
                                    ih1Var2.m0(P3);
                                }
                                ih1 ih1Var3 = ih1Var2;
                                dh6.a(l40Var, rx4Var2, (zf1) P3, new wl2(1.0f, true), ih1Var3, 0);
                                it = it;
                                sf2Var = sf2Var;
                                ih1Var2 = ih1Var3;
                                eb0Var = eb0Var;
                            }
                            eb0 eb0Var5 = eb0Var;
                            sf2 sf2Var2 = sf2Var;
                            ih1Var2.q(false);
                            ih1Var2.d0(-651371376);
                            int size2 = 3 - list2.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                ik4.a(ih1Var2, new wl2(1.0f, true));
                            }
                            ih1Var2.q(false);
                            ih1Var2.q(true);
                            c = c2;
                            sf2Var = sf2Var2;
                            i = i2;
                            o0 = arrayList;
                            t45Var2 = t45Var3;
                            eb0Var = eb0Var5;
                        }
                        t45 t45Var4 = t45Var2;
                        ge.n(ih1Var2, false, true, false);
                        break;
                    }
                } else {
                    ih1Var2.X();
                    break;
                }
            default:
                dm3 dm3Var = (dm3) obj;
                dm3Var.getClass();
                p12 p12Var = (p12) dm3Var.o;
                w83Var.setValue(new qc3(qc3.e(((qc3) obj2).a, ((vy3) dm3Var.p).f())));
                bg1Var.k(p12Var);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ um0(bg1 bg1Var, w83 w83Var, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = w83Var;
    }
}
