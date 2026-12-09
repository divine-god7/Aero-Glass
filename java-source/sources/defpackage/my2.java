package defpackage;

import android.graphics.Bitmap;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.siddastic.launcher.lock.LockScreenActivity;
import com.siddastic.launcher.overlay.OverlayService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class my2 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ my2(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    private final Object d(Object obj, Object obj2, Object obj3) {
        mw2 mw2Var;
        eb0 eb0Var;
        eb0 eb0Var2;
        eb0 eb0Var3;
        sf2 sf2Var;
        boolean z;
        eb0 eb0Var4;
        boolean z2;
        ?? r4;
        zb3 zb3Var = (zb3) this.p;
        mw2 mw2Var2 = (mw2) this.q;
        ih1 ih1Var = (ih1) obj2;
        int intValue = ((Integer) obj3).intValue();
        float f = bz2.J;
        ((a00) obj).getClass();
        if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
            float f2 = bz2.z;
            d53 d53Var = d53.a;
            g53 C = u42.C(d53Var, f2);
            np npVar = new np(f2, true, new kp((byte) 0));
            fy fyVar = g70.B;
            y80 a = w80.a(npVar, fyVar, ih1Var, 6);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, C);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z3 = ih1Var.S;
            sf2 sf2Var2 = gl2.g0;
            if (z3) {
                ih1Var.k(sf2Var2);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var5 = c53.t;
            lo4.d(eb0Var5, ih1Var, a);
            eb0 eb0Var6 = c53.s;
            lo4.d(eb0Var6, ih1Var, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var7 = c53.u;
            lo4.d(eb0Var7, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var8 = c53.r;
            lo4.d(eb0Var8, ih1Var, U);
            u44 a2 = t44.a(new np(f2, true, new kp((byte) 0)), g70.z, ih1Var, 54);
            int hashCode2 = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, d53Var);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var2);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var5, ih1Var, a2);
            lo4.d(eb0Var6, ih1Var, l2);
            ru3.u(hashCode2, ih1Var, eb0Var7, ih1Var);
            lo4.d(eb0Var8, ih1Var, U2);
            Bitmap bitmap = zb3Var.e;
            boolean z4 = zb3Var.d;
            boolean f3 = ih1Var.f(bitmap);
            Object P = ih1Var.P();
            if (f3 || P == yb0.a) {
                Bitmap bitmap2 = zb3Var.e;
                P = bitmap2 != null ? new z8(bitmap2) : null;
                ih1Var.m0(P);
            }
            z8 z8Var = (z8) P;
            if (z8Var != null) {
                ih1Var.d0(-1007460122);
                eb0Var3 = eb0Var5;
                z = z4;
                eb0Var4 = eb0Var8;
                mw2Var = mw2Var2;
                sf2Var = sf2Var2;
                eb0Var = eb0Var6;
                eb0Var2 = eb0Var7;
                o35.e(z8Var, d7.g(th4.k(d53Var, f), q44.a(bz2.K)), null, 0.0f, null, ih1Var, 48, 248);
                ih1Var.q(false);
                r4 = 0;
                z2 = true;
            } else {
                mw2Var = mw2Var2;
                eb0Var = eb0Var6;
                eb0Var2 = eb0Var7;
                eb0Var3 = eb0Var5;
                sf2Var = sf2Var2;
                z = z4;
                eb0Var4 = eb0Var8;
                ih1Var.d0(-1007339284);
                g53 k = th4.k(d53Var, f);
                i33 c = wz.c(g70.t, false);
                int hashCode3 = Long.hashCode(ih1Var.T);
                to3 l3 = ih1Var.l();
                g53 U3 = w70.U(ih1Var, k);
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(sf2Var);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var3, ih1Var, c);
                lo4.d(eb0Var, ih1Var, l3);
                ru3.u(hashCode3, ih1Var, eb0Var2, ih1Var);
                lo4.d(eb0Var4, ih1Var, U3);
                r32.a((d52) uf2.O.getValue(), null, th4.k(d53Var, bz2.t), 0L, ih1Var, 432, 8);
                z2 = true;
                ih1Var.q(true);
                r4 = 0;
                ih1Var.q(false);
            }
            wl2 wl2Var = new wl2(1.0f, z2);
            y80 a3 = w80.a(x92.b, fyVar, ih1Var, r4);
            int hashCode4 = Long.hashCode(ih1Var.T);
            to3 l4 = ih1Var.l();
            g53 U4 = w70.U(ih1Var, wl2Var);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var3, ih1Var, a3);
            lo4.d(eb0Var, ih1Var, l4);
            ru3.u(hashCode4, ih1Var, eb0Var2, ih1Var);
            lo4.d(eb0Var4, ih1Var, U4);
            boolean z5 = r4;
            eb0 eb0Var9 = eb0Var4;
            eb0 eb0Var10 = eb0Var;
            eb0 eb0Var11 = eb0Var2;
            boolean z6 = z;
            eb0 eb0Var12 = eb0Var3;
            nv4.b(zb3Var.a, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, uo.i, ih1Var, 0, 24960, 110590);
            ih1 ih1Var2 = ih1Var;
            String str = zb3Var.b;
            if (str == null) {
                ih1Var2.d0(-472937445);
                ih1Var2.q(z5);
            } else {
                ih1Var2.d0(-472937444);
                nv4.b(str, null, b80.b(0.6f, b80.d), 0L, 0L, null, 0L, 2, false, 1, 0, uo.h, ih1Var2, 384, 24960, 110586);
                ih1Var2 = ih1Var2;
                ih1Var2.q(z5);
            }
            ih1Var2.q(true);
            ih1Var2.q(true);
            g53 d = th4.d(d53Var, 1.0f);
            u44 a4 = t44.a(x92.e, g70.y, ih1Var2, 6);
            int hashCode5 = Long.hashCode(ih1Var2.T);
            to3 l5 = ih1Var2.l();
            g53 U5 = w70.U(ih1Var2, d);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var12, ih1Var2, a4);
            lo4.d(eb0Var10, ih1Var2, l5);
            ru3.u(hashCode5, ih1Var2, eb0Var11, ih1Var2);
            lo4.d(eb0Var9, ih1Var2, U5);
            mw2 mw2Var3 = mw2Var;
            bz2.e((d52) uf2.K.getValue(), ho4.d(2131755227, ih1Var2), mw2Var3.f, ih1Var2, z5 ? 1 : 0);
            bz2.e(z6 ? (d52) uf2.I.getValue() : (d52) uf2.H.getValue(), ho4.d(z6 ? 2131755224 : 2131755226, ih1Var2), mw2Var3.d, ih1Var2, z5 ? 1 : 0);
            bz2.e(uf2.h(), ho4.d(2131755220, ih1Var2), mw2Var3.e, ih1Var2, z5 ? 1 : 0);
            ih1Var2.q(true);
            ih1Var2.q(true);
        } else {
            ih1Var.X();
        }
        return t45.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, pg1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ih1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r27v0, types: [java.lang.Throwable] */
    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        ih1 ih1Var;
        int i;
        byte b = this.o;
        d53 d53Var = d53.a;
        byte b2 = 12;
        byte b3 = 5;
        ne0 ne0Var = null;
        sf2 sf2Var = gl2.g0;
        g70 g70Var = yb0.a;
        byte b4 = 18;
        byte b5 = 6;
        t45 t45Var = t45.a;
        Object obj4 = this.q;
        Object obj5 = this.p;
        boolean z = false;
        int i2 = 0;
        switch (b) {
            case u42.s /* 0 */:
                List list = (List) obj5;
                w83 w83Var = (w83) obj4;
                ?? r0 = (pg1) obj;
                ?? r1 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                r0.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= r1.h(r0) ? (byte) 4 : (byte) 2;
                }
                if (r1.U(intValue & 1, (intValue & 19) != 18)) {
                    String c = ho4.c(2131623942, list.size() - 1, new Object[]{Integer.valueOf(list.size() - 1)}, r1);
                    c81 c81Var = th4.c;
                    boolean f = r1.f(c) | r1.f(w83Var);
                    Object P = r1.P();
                    Object obj6 = P;
                    if (f || P == g70Var) {
                        j80 j80Var = new j80(c, w83Var, (byte) 1);
                        r1.m0(j80Var);
                        obj6 = j80Var;
                    }
                    g53 b6 = va4.b(c81Var, false, (bg1) obj6);
                    boolean f2 = r1.f(w83Var);
                    Object P2 = r1.P();
                    Object obj7 = P2;
                    if (f2 || P2 == g70Var) {
                        aq1 aq1Var = new aq1(w83Var, b3);
                        r1.m0(aq1Var);
                        obj7 = aq1Var;
                    }
                    g53 V = kp0.V(tq4.a(b6, t45Var, (PointerInputEventHandler) obj7), "lockStack");
                    i33 c2 = wz.c(g70.p, false);
                    int hashCode = Long.hashCode(r1.T);
                    to3 l = r1.l();
                    g53 U = w70.U(r1, V);
                    sb0.d.getClass();
                    r1.g0();
                    if (r1.S) {
                        r1.k(sf2Var);
                    } else {
                        r1.p0();
                    }
                    lo4.d(c53.t, r1, c2);
                    lo4.d(c53.s, r1, l);
                    lo4.d(c53.u, r1, Integer.valueOf(hashCode));
                    lo4.c(r1);
                    lo4.d(c53.r, r1, U);
                    r0.f(r1, Integer.valueOf(intValue & 14));
                    r1.q(true);
                } else {
                    r1.X();
                }
                return t45Var;
            case 1:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                jd5 jd5Var = (jd5) obj5;
                kd5 kd5Var = (kd5) obj4;
                e00 e00Var = (e00) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                float f3 = bh4.e;
                e00Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(e00Var) ? (byte) 4 : (byte) 2;
                }
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    int i3 = ey0.a(e00Var.c(), bh4.i) >= 0 ? 2 : 1;
                    int b7 = (int) ((e00Var.b() + f3) / (bh4.h + f3));
                    if (b7 < 1) {
                        b7 = 1;
                    }
                    List N0 = v70.N0(new j62(new la(v70.K0(jd5Var.a, b7 * i3), (byte) 9), (byte) 0));
                    c81 c81Var2 = th4.c;
                    y80 a = w80.a(new np(f3, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
                    int hashCode2 = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    g53 U2 = w70.U(ih1Var2, c81Var2);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var4, ih1Var2, a);
                    lo4.d(eb0Var3, ih1Var2, l2);
                    lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var2);
                    lo4.d(eb0Var, ih1Var2, U2);
                    ih1Var2.d0(1686223854);
                    ArrayList o0 = v70.o0(N0, i3);
                    int size = o0.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj8 = o0.get(i4);
                        i4++;
                        List<i62> list2 = (List) obj8;
                        g53 d = th4.d(new wl2(1.0f, true), 1.0f);
                        ArrayList arrayList = o0;
                        int i5 = i3;
                        u44 a2 = t44.a(new np(f3, true, new kp((byte) 0)), g70.y, ih1Var2, 6);
                        int i6 = size;
                        int hashCode3 = Long.hashCode(ih1Var2.T);
                        to3 l3 = ih1Var2.l();
                        g53 U3 = w70.U(ih1Var2, d);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(sf2Var);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var4, ih1Var2, a2);
                        lo4.d(eb0Var3, ih1Var2, l3);
                        lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode3));
                        lo4.c(ih1Var2);
                        lo4.d(eb0Var, ih1Var2, U3);
                        ih1Var2.d0(-858349653);
                        for (i62 i62Var : list2) {
                            int i7 = i62Var.a;
                            vg4 vg4Var = (vg4) i62Var.b;
                            List list3 = bh4.c;
                            bh4.a(vg4Var, ((b80) list3.get(i7 % list3.size())).a, kd5Var, th4.b(new wl2(1.0f, true), 1.0f), ih1Var2, 0);
                        }
                        ih1 ih1Var3 = ih1Var2;
                        ih1Var3.q(false);
                        ih1Var3.d0(-858339189);
                        int size2 = i5 - list2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            ik4.a(ih1Var3, new wl2(1.0f, true));
                        }
                        z = false;
                        ih1Var3.q(false);
                        ih1Var3.q(true);
                        i3 = i5;
                        size = i6;
                        ih1Var2 = ih1Var3;
                        o0 = arrayList;
                    }
                    ih1 ih1Var4 = ih1Var2;
                    ih1Var4.q(z);
                    ih1Var4.q(true);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                fc5 fc5Var = (fc5) obj5;
                s32 s32Var = (s32) obj4;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var5.U(intValue3 & 1, (intValue3 & 17) != 16)) {
                    c81 c81Var3 = th4.c;
                    i33 c3 = wz.c(g70.t, false);
                    int hashCode4 = Long.hashCode(ih1Var5.T);
                    to3 l4 = ih1Var5.l();
                    g53 U4 = w70.U(ih1Var5, c81Var3);
                    sb0.d.getClass();
                    ih1Var5.g0();
                    if (ih1Var5.S) {
                        ih1Var5.k(sf2Var);
                    } else {
                        ih1Var5.p0();
                    }
                    lo4.d(c53.t, ih1Var5, c3);
                    lo4.d(c53.s, ih1Var5, l4);
                    lo4.d(c53.u, ih1Var5, Integer.valueOf(hashCode4));
                    lo4.c(ih1Var5);
                    lo4.d(c53.r, ih1Var5, U4);
                    bk bkVar = fc5Var.b;
                    if (bkVar == null) {
                        ih1Var5.d0(391573410);
                        ih1Var5.q(false);
                        ih1Var = ih1Var5;
                    } else {
                        ih1Var5.d0(391573411);
                        rk.a(bkVar, s32Var, null, 0.0f, false, ih1Var5, 0, 28);
                        ih1Var = ih1Var5;
                        ih1Var.q(false);
                    }
                    ih1Var.q(true);
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                bg1 bg1Var = (bg1) obj5;
                ge0 ge0Var = (ge0) obj4;
                ih1 ih1Var6 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                if (ih1Var6.U(intValue4 & 1, (intValue4 & 17) != 16)) {
                    Object P3 = ih1Var6.P();
                    if (P3 == g70Var) {
                        P3 = new he0();
                        ih1Var6.m0(P3);
                    }
                    he0 he0Var = (he0) P3;
                    he0Var.a.clear();
                    bg1Var.k(he0Var);
                    he0Var.a(ge0Var, ih1Var6, 0);
                } else {
                    ih1Var6.X();
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Set set = (Set) obj5;
                bg1 bg1Var2 = (bg1) obj4;
                ih1 ih1Var7 = (ih1) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (ih1Var7.U(intValue5 & 1, (intValue5 & 17) != 16)) {
                    ArrayList F0 = v70.F0(w70.Q(re0.z), cg0.a);
                    ArrayList arrayList2 = new ArrayList();
                    int size3 = F0.size();
                    while (i2 < size3) {
                        Object obj9 = F0.get(i2);
                        i2++;
                        if (set.contains((re0) obj9)) {
                            arrayList2.add(obj9);
                        }
                    }
                    float f4 = ip1.a;
                    vl1.d(u42.G(d53.a, 0.0f, 5.0f, 0.0f, 0.0f, 13), null, ho4.d(arrayList2.isEmpty() ? 2131755351 : 2131755352, ih1Var7), 0.0f, d7.I(-1667167000, new kk3(arrayList2, bg1Var2, b2), ih1Var7), ih1Var7, 24576, 10);
                } else {
                    ih1Var7.X();
                }
                return t45Var;
            case 5:
                j12 j12Var = (j12) obj5;
                b80 b80Var = (b80) obj4;
                a00 a00Var = (a00) obj;
                ih1 ih1Var8 = (ih1) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                a00Var.getClass();
                if ((intValue6 & 6) == 0) {
                    intValue6 |= ih1Var8.f(a00Var) ? (byte) 4 : (byte) 2;
                }
                if (ih1Var8.U(intValue6 & 1, (intValue6 & 19) != 18)) {
                    ww4 ww4Var = j12Var.w;
                    q1 q1Var = j12Var.x;
                    b80 t = w70.t(q1Var, false, b80Var);
                    long j = t != null ? t.a : ro.a;
                    b80 t2 = w70.t(q1Var, true, b80Var);
                    hm0.a(a00Var, ww4Var, j, t2 != null ? t2.a : ro.b, ih1Var8, intValue6 & 14);
                } else {
                    ih1Var8.X();
                }
                return t45Var;
            case 6:
                fu0 fu0Var = (fu0) obj5;
                zf1 zf1Var = (zf1) obj4;
                ih1 ih1Var9 = (ih1) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var9.U(intValue7 & 1, (intValue7 & 17) != 16)) {
                    int i9 = 0;
                    for (Object obj10 : w70.R((d52) uf2.e0.getValue(), (d52) uf2.t0.getValue(), uf2.r(), (d52) uf2.h0.getValue())) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            ?? r27 = ne0Var;
                            w70.g0();
                            throw r27;
                        }
                        d52 d52Var = (d52) obj10;
                        float f5 = fu0Var.a;
                        g53 k = th4.k(ux5.z(d53Var, (((i9 % 2) * 71.0f) + 11.0f) * f5, (((i9 / 2) * 71.0f) + 11.0f) * f5), 58.0f * f5);
                        boolean d2 = ih1Var9.d(i9) | ih1Var9.f(zf1Var);
                        Object P4 = ih1Var9.P();
                        if (d2 || P4 == g70Var) {
                            P4 = new dz(i9, (Object) zf1Var, (byte) 2);
                            ih1Var9.m0(P4);
                        }
                        g53 p = d7.p(k, (bg1) P4);
                        i33 c4 = wz.c(g70.t, false);
                        int hashCode5 = Long.hashCode(ih1Var9.T);
                        to3 l5 = ih1Var9.l();
                        g53 U5 = w70.U(ih1Var9, p);
                        sb0.d.getClass();
                        ih1Var9.g0();
                        ne0 ne0Var2 = ne0Var;
                        if (ih1Var9.S) {
                            ih1Var9.k(sf2Var);
                        } else {
                            ih1Var9.p0();
                        }
                        lo4.d(c53.t, ih1Var9, c4);
                        lo4.d(c53.s, ih1Var9, l5);
                        lo4.d(c53.u, ih1Var9, Integer.valueOf(hashCode5));
                        lo4.c(ih1Var9);
                        lo4.d(c53.r, ih1Var9, U5);
                        r32.a(d52Var, null, th4.k(d53Var, 24.0f * f5), b80.d, ih1Var9, 3120, 0);
                        ih1Var9.q(true);
                        i9 = i10;
                        ne0Var = ne0Var2;
                    }
                } else {
                    ih1Var9.X();
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ab0 ab0Var = (ab0) obj5;
                fu0 fu0Var2 = (fu0) obj4;
                ih1 ih1Var10 = (ih1) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var10.U(intValue8 & 1, (intValue8 & 17) != 16)) {
                    ab0Var.e(fu0Var2, ih1Var10, 0);
                } else {
                    ih1Var10.X();
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                j12 j12Var2 = (j12) obj5;
                si1 si1Var = (si1) obj4;
                a00 a00Var2 = (a00) obj;
                ih1 ih1Var11 = (ih1) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                a00Var2.getClass();
                if ((intValue9 & 6) == 0) {
                    intValue9 |= ih1Var11.f(a00Var2) ? (byte) 4 : (byte) 2;
                }
                if (ih1Var11.U(intValue9 & 1, (intValue9 & 19) != 18)) {
                    t61.a(a00Var2, j12Var2.I, si1Var, ih1Var11, intValue9 & 14);
                } else {
                    ih1Var11.X();
                }
                return t45Var;
            case 9:
                qc1 qc1Var = (qc1) obj5;
                w83 w83Var2 = (w83) obj4;
                ih1 ih1Var12 = (ih1) obj2;
                int intValue10 = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (ih1Var12.U(intValue10 & 1, (intValue10 & 17) != 16)) {
                    g53 c5 = ef6.c(d53Var, ef6.b(ih1Var12), true);
                    float f6 = ip1.a;
                    g53 G = u42.G(c5, 0.0f, 5.0f, 0.0f, 0.0f, 13);
                    y80 a3 = w80.a(new np(22.0f, true, new kp((byte) 0)), g70.B, ih1Var12, 0);
                    int hashCode6 = Long.hashCode(ih1Var12.T);
                    to3 l6 = ih1Var12.l();
                    g53 U6 = w70.U(ih1Var12, G);
                    sb0.d.getClass();
                    ih1Var12.g0();
                    if (ih1Var12.S) {
                        ih1Var12.k(sf2Var);
                    } else {
                        ih1Var12.p0();
                    }
                    lo4.d(c53.t, ih1Var12, a3);
                    lo4.d(c53.s, ih1Var12, l6);
                    lo4.d(c53.u, ih1Var12, Integer.valueOf(hashCode6));
                    lo4.c(ih1Var12);
                    lo4.d(c53.r, ih1Var12, U6);
                    vl1.d(null, null, ho4.d(2131755726, ih1Var12), 0.0f, d7.I(947592233, new kk3(qc1Var, w83Var2, b4), ih1Var12), ih1Var12, 24576, 11);
                    ih1Var12.q(true);
                } else {
                    ih1Var12.X();
                }
                return t45Var;
            case 10:
                wl1 wl1Var = (wl1) obj5;
                bg1 bg1Var3 = (bg1) obj4;
                ih1 ih1Var13 = (ih1) obj2;
                int intValue11 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var13.U(intValue11 & 1, (intValue11 & 17) != 16)) {
                    zk1.e(2131756141, 2131756142, ih1Var13, 0);
                    ih1Var13.d0(530845831);
                    x41 x41Var = wl1.r;
                    ArrayList arrayList3 = new ArrayList(w70.s(x41Var, 10));
                    Iterator it = x41Var.iterator();
                    while (it.hasNext()) {
                        int ordinal = ((wl1) it.next()).ordinal();
                        if (ordinal == 0) {
                            i = 2131756132;
                        } else {
                            if (ordinal != 1) {
                                g24.c();
                                return null;
                            }
                            i = 2131756139;
                        }
                        arrayList3.add(ho4.d(i, ih1Var13));
                    }
                    ih1Var13.q(false);
                    int indexOf = x41Var.indexOf(wl1Var);
                    boolean f7 = ih1Var13.f(bg1Var3) | ih1Var13.h(x41Var);
                    Object P5 = ih1Var13.P();
                    Object obj11 = P5;
                    if (f7 || P5 == g70Var) {
                        bk1 bk1Var = new bk1(bg1Var3, x41Var, false ? (byte) 1 : (byte) 0);
                        ih1Var13.m0(bk1Var);
                        obj11 = bk1Var;
                    }
                    sn1.a(arrayList3, indexOf, (bg1) obj11, null, ih1Var13, 0);
                } else {
                    ih1Var13.X();
                }
                return t45Var;
            case 11:
                al1 al1Var = (al1) obj5;
                si1 si1Var2 = (si1) obj4;
                ih1 ih1Var14 = (ih1) obj2;
                int intValue12 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var14.U(intValue12 & 1, (intValue12 & 17) != 16)) {
                    boolean f8 = ih1Var14.f(al1Var);
                    Object P6 = ih1Var14.P();
                    if (f8 || P6 == g70Var) {
                        je jeVar = new je(0, al1Var, al1.class, "reset", "reset()V", 0, (byte) 13);
                        ih1Var14.m0(jeVar);
                        P6 = jeVar;
                    }
                    hj1.a((zf1) ((ah1) P6), si1Var2, null, false, null, null, null, qx5.e, ih1Var14, 12582912, 124);
                } else {
                    ih1Var14.X();
                }
                return t45Var;
            case w17.c /* 12 */:
                ek3 ek3Var = (ek3) obj5;
                ab0 ab0Var2 = (ab0) obj4;
                ih1 ih1Var15 = (ih1) obj2;
                int intValue13 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var15.U(intValue13 & 1, (intValue13 & 17) != 16)) {
                    g53 B = u42.B(ek3Var);
                    y80 a4 = w80.a(new np(8.0f, true, new kp((byte) 0)), g70.B, ih1Var15, 6);
                    int hashCode7 = Long.hashCode(ih1Var15.T);
                    to3 l7 = ih1Var15.l();
                    g53 U7 = w70.U(ih1Var15, B);
                    sb0.d.getClass();
                    ih1Var15.g0();
                    if (ih1Var15.S) {
                        ih1Var15.k(sf2Var);
                    } else {
                        ih1Var15.p0();
                    }
                    lo4.d(c53.t, ih1Var15, a4);
                    lo4.d(c53.s, ih1Var15, l7);
                    lo4.d(c53.u, ih1Var15, Integer.valueOf(hashCode7));
                    lo4.c(ih1Var15);
                    lo4.d(c53.r, ih1Var15, U7);
                    ab0Var2.e(z80.a, ih1Var15, 6);
                    ih1Var15.q(true);
                } else {
                    ih1Var15.X();
                }
                return t45Var;
            case 13:
                si1 si1Var3 = (si1) obj5;
                g53 g53Var = (g53) obj4;
                qg1 qg1Var = (qg1) obj;
                ih1 ih1Var16 = (ih1) obj2;
                int intValue14 = ((Integer) obj3).intValue();
                qg1Var.getClass();
                if ((intValue14 & 6) == 0) {
                    intValue14 |= ih1Var16.h(qg1Var) ? (byte) 4 : (byte) 2;
                }
                if (ih1Var16.U(intValue14 & 1, (intValue14 & 19) != 18)) {
                    hj1.c(si1Var3, th4.d(g53Var, 1.0f), null, null, false, qg1Var, ih1Var16, (intValue14 << 15) & 458752, 28);
                } else {
                    ih1Var16.X();
                }
                return t45Var;
            case 14:
                r12 r12Var = (r12) obj5;
                zf1 zf1Var2 = (zf1) obj4;
                yf yfVar = (yf) obj;
                ih1 ih1Var17 = (ih1) obj2;
                int intValue15 = ((Integer) obj3).intValue();
                yfVar.getClass();
                if ((intValue15 & 6) == 0) {
                    intValue15 |= (intValue15 & 8) == 0 ? ih1Var17.f(yfVar) : ih1Var17.h(yfVar) ? 4 : 2;
                }
                if (ih1Var17.U(intValue15 & 1, (intValue15 & 19) != 18)) {
                    si1 a5 = r12Var.a();
                    boolean f9 = ih1Var17.f(zf1Var2);
                    Object P7 = ih1Var17.P();
                    if (f9 || P7 == g70Var) {
                        P7 = new em(zf1Var2, (byte) 4);
                        ih1Var17.m0(P7);
                    }
                    ac5.c(a5, (zf1) P7, null, yfVar, ih1Var17, (intValue15 << 9) & 7168);
                } else {
                    ih1Var17.X();
                }
                return t45Var;
            case ho4.e /* 15 */:
                r12 r12Var2 = (r12) obj5;
                LockScreenActivity lockScreenActivity = (LockScreenActivity) obj4;
                zf1 zf1Var3 = (zf1) obj;
                ih1 ih1Var18 = (ih1) obj2;
                int intValue16 = ((Integer) obj3).intValue();
                int i11 = LockScreenActivity.z0;
                zf1Var3.getClass();
                if ((intValue16 & 6) == 0) {
                    intValue16 |= ih1Var18.h(zf1Var3) ? (byte) 4 : (byte) 2;
                }
                if (ih1Var18.U(intValue16 & 1, (intValue16 & 19) != 18)) {
                    si1 a6 = r12Var2.a();
                    gc5 gc5Var = lockScreenActivity.S;
                    if (gc5Var == null) {
                        x92.g0("widgets");
                        throw null;
                    }
                    boolean h = ih1Var18.h(lockScreenActivity);
                    Object P8 = ih1Var18.P();
                    if (h || P8 == g70Var) {
                        P8 = new rw2(lockScreenActivity, b3);
                        ih1Var18.m0(P8);
                    }
                    bg1 bg1Var4 = (bg1) P8;
                    boolean h2 = ih1Var18.h(lockScreenActivity);
                    Object P9 = ih1Var18.P();
                    if (h2 || P9 == g70Var) {
                        P9 = new qw2(lockScreenActivity, b2);
                        ih1Var18.m0(P9);
                    }
                    p47.a(a6, gc5Var, zf1Var3, bg1Var4, (zf1) P9, null, null, ih1Var18, (intValue16 << 6) & 896);
                } else {
                    ih1Var18.X();
                }
                return t45Var;
            case 16:
                return d(obj, obj2, obj3);
            case 17:
                xf2 xf2Var = (xf2) obj;
                int intValue17 = ((Integer) obj3).intValue();
                aj3 aj3Var = OverlayService.R;
                xf2Var.getClass();
                ((OverlayService) obj5).b(xf2Var, (f44) obj4, (ih1) obj2, intValue17 & 14);
                return t45Var;
            case 18:
                zf1 zf1Var4 = (zf1) obj5;
                bg1 bg1Var5 = (bg1) obj4;
                ih1 ih1Var19 = (ih1) obj2;
                ((Integer) obj3).getClass();
                ih1Var19.d0(759876635);
                Object P10 = ih1Var19.P();
                Object obj12 = P10;
                if (P10 == g70Var) {
                    ov0 b8 = mj4.b(zf1Var4);
                    ih1Var19.m0(b8);
                    obj12 = b8;
                }
                hn4 hn4Var = (hn4) obj12;
                Object P11 = ih1Var19.P();
                Object obj13 = P11;
                if (P11 == g70Var) {
                    qc3 qc3Var = (qc3) hn4Var.getValue();
                    long j2 = qc3Var.a;
                    re reVar = new re(qc3Var, qa4.b, new qc3(qa4.c), 8);
                    ih1Var19.m0(reVar);
                    obj13 = reVar;
                }
                re reVar2 = (re) obj13;
                boolean h3 = ih1Var19.h(reVar2);
                Object P12 = ih1Var19.P();
                Object obj14 = P12;
                if (h3 || P12 == g70Var) {
                    p pVar = new p(hn4Var, reVar2, ne0Var, (byte) 28);
                    ih1Var19.m0(pVar);
                    obj14 = pVar;
                }
                kp0.n((pg1) obj14, ih1Var19, t45Var);
                gg ggVar = reVar2.c;
                boolean f10 = ih1Var19.f(ggVar);
                Object P13 = ih1Var19.P();
                if (f10 || P13 == g70Var) {
                    P13 = new pa4(ggVar, (byte) 0);
                    ih1Var19.m0(P13);
                }
                g53 g53Var2 = (g53) bg1Var5.k((zf1) P13);
                ih1Var19.q(false);
                return g53Var2;
            case 19:
                f94 f94Var = (f94) obj5;
                nu nuVar = (nu) obj4;
                ih1 ih1Var20 = (ih1) obj2;
                int intValue18 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var20.U(intValue18 & 1, (intValue18 & 17) != 16)) {
                    xf6.k(ho4.d(2131756056, ih1Var20), false, d7.I(1290722959, new l74(f94Var, nuVar, ho4.d(2131756055, ih1Var20), b5), ih1Var20), ih1Var20, 384, 2);
                } else {
                    ih1Var20.X();
                }
                return t45Var;
            case 20:
                bm4 bm4Var = (bm4) obj5;
                nu nuVar2 = (nu) obj4;
                ih1 ih1Var21 = (ih1) obj2;
                int intValue19 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var21.U(intValue19 & 1, (intValue19 & 17) != 16)) {
                    xf6.k(ho4.d(2131756078, ih1Var21), false, d7.I(-345831740, new l74(bm4Var, nuVar2, ho4.e(2131756082, new Object[]{bm4Var.a}, ih1Var21), r12), ih1Var21), ih1Var21, 384, 2);
                } else {
                    ih1Var21.X();
                }
                return t45Var;
            default:
                k61 k61Var = (k61) obj5;
                s32 s32Var2 = (s32) obj4;
                e00 e00Var2 = (e00) obj;
                ih1 ih1Var22 = (ih1) obj2;
                int intValue20 = ((Integer) obj3).intValue();
                e00Var2.getClass();
                if ((intValue20 & 6) == 0) {
                    intValue20 |= ih1Var22.f(e00Var2) ? 4 : 2;
                }
                if (ih1Var22.U(intValue20 & 1, (intValue20 & 19) != 18)) {
                    rk.b(k61Var.a, s32Var2, e00Var2.c(), null, ih1Var22, 0, 8);
                } else {
                    ih1Var22.X();
                }
                return t45Var;
        }
    }
}
