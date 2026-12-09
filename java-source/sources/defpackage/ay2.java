package defpackage;

import android.content.Context;
import java.time.ZonedDateTime;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ay2 implements qg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ dm3 p;
    public final /* synthetic */ cv2 q;
    public final /* synthetic */ ZonedDateTime r;
    public final /* synthetic */ Context s;
    public final /* synthetic */ g40 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;

    public /* synthetic */ ay2(dm3 dm3Var, cv2 cv2Var, ZonedDateTime zonedDateTime, Context context, g40 g40Var, String str, String str2) {
        this.p = dm3Var;
        this.q = cv2Var;
        this.r = zonedDateTime;
        this.s = context;
        this.t = g40Var;
        this.u = str;
        this.v = str2;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        ih1 ih1Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        sf2 sf2Var = gl2.g0;
        String str = this.v;
        g40 g40Var = this.t;
        Context context = this.s;
        ZonedDateTime zonedDateTime = this.r;
        cv2 cv2Var = this.q;
        dm3 dm3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var2 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                float f = bz2.C;
                ((a00) obj).getClass();
                if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                    float f2 = bz2.z;
                    float f3 = bz2.A;
                    d53 d53Var = d53.a;
                    g53 F = u42.F(d53Var, f2, f2, f3, f2);
                    np npVar = new np(bz2.B, true, new kp((byte) 0));
                    gy gyVar = g70.y;
                    u44 a = t44.a(npVar, gyVar, ih1Var2, 6);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, F);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    eb0 eb0Var = c53.t;
                    lo4.d(eb0Var, ih1Var2, a);
                    eb0 eb0Var2 = c53.s;
                    lo4.d(eb0Var2, ih1Var2, l);
                    Integer valueOf = Integer.valueOf(hashCode);
                    eb0 eb0Var3 = c53.u;
                    lo4.d(eb0Var3, ih1Var2, valueOf);
                    lo4.c(ih1Var2);
                    eb0 eb0Var4 = c53.r;
                    lo4.d(eb0Var4, ih1Var2, U);
                    z8 z8Var = (z8) dm3Var.p;
                    if (z8Var != null) {
                        ih1Var2.d0(-283449143);
                        o35.e(z8Var, d7.g(th4.k(d53Var, f), q44.a(bz2.D)), null, 0.0f, null, ih1Var2, 48, 248);
                        ih1Var = ih1Var2;
                        ih1Var.q(false);
                    } else {
                        ih1Var = ih1Var2;
                        ih1Var.d0(-283329762);
                        ik4.a(ih1Var, th4.k(d53Var, f));
                        ih1Var.q(false);
                    }
                    wl2 wl2Var = new wl2(1.0f, true);
                    y80 a2 = w80.a(x92.b, g70.B, ih1Var, 0);
                    int hashCode2 = Long.hashCode(ih1Var.T);
                    to3 l2 = ih1Var.l();
                    g53 U2 = w70.U(ih1Var, wl2Var);
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(eb0Var, ih1Var, a2);
                    lo4.d(eb0Var2, ih1Var, l2);
                    ru3.u(hashCode2, ih1Var, eb0Var3, ih1Var);
                    lo4.d(eb0Var4, ih1Var, U2);
                    u44 a3 = t44.a(x92.a, gyVar, ih1Var, 48);
                    int hashCode3 = Long.hashCode(ih1Var.T);
                    to3 l3 = ih1Var.l();
                    g53 U3 = w70.U(ih1Var, d53Var);
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(eb0Var, ih1Var, a3);
                    lo4.d(eb0Var2, ih1Var, l3);
                    ru3.u(hashCode3, ih1Var, eb0Var3, ih1Var);
                    lo4.d(eb0Var4, ih1Var, U3);
                    ih1 ih1Var3 = ih1Var;
                    nv4.b(str == null ? "" : str, new wl2(1.0f, true), 0L, 0L, 0L, null, 0L, 2, false, 1, 0, bz2.F, ih1Var3, 0, 12607872, 110588);
                    nv4.b(bz2.t(cv2Var.f, zonedDateTime, context, ih1Var), u42.G(d53Var, bz2.E, 0.0f, 0.0f, 0.0f, 14), b80.b(0.6f, g40Var.b), 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var3, 48, 0, 131064);
                    ih1Var.q(true);
                    String str2 = this.u;
                    if (str2 == null) {
                        ih1Var.d0(1373955122);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(1373955123);
                        nv4.b(str2, null, 0L, 0L, 0L, null, 0L, 2, false, 3, 0, bz2.G, ih1Var, 0, 12607872, 110590);
                        ih1Var.q(false);
                    }
                    ih1Var.q(true);
                    ih1Var.q(true);
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            default:
                a00 a00Var = (a00) obj;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                float f4 = bz2.C;
                hy hyVar = g70.v;
                a00Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var4.f(a00Var) ? 4 : 2;
                }
                if (ih1Var4.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    z8 z8Var2 = (z8) dm3Var.p;
                    d53 d53Var2 = d53.a;
                    if (z8Var2 == null) {
                        ih1Var4.d0(740753026);
                        ih1Var4.q(false);
                    } else {
                        ih1Var4.d0(740753027);
                        g53 a4 = a00Var.a(d53Var2, hyVar);
                        float f5 = bz2.z;
                        o35.e(z8Var2, d7.g(th4.k(u42.G(a4, f5, 0.0f, 0.0f, f5, 6), f4), q44.a(bz2.D)), null, 0.0f, null, ih1Var4, 48, 248);
                        ih1Var4.q(false);
                    }
                    g53 G = u42.G(a00Var.a(d53Var2, hyVar), bz2.z + f4 + bz2.B, 0.0f, bz2.A, bz2.H, 2);
                    u44 a5 = t44.a(x92.a, g70.z, ih1Var4, 48);
                    int hashCode4 = Long.hashCode(ih1Var4.T);
                    to3 l4 = ih1Var4.l();
                    g53 U4 = w70.U(ih1Var4, G);
                    sb0.d.getClass();
                    ih1Var4.g0();
                    if (ih1Var4.S) {
                        ih1Var4.k(sf2Var);
                    } else {
                        ih1Var4.p0();
                    }
                    lo4.d(c53.t, ih1Var4, a5);
                    lo4.d(c53.s, ih1Var4, l4);
                    lo4.d(c53.u, ih1Var4, Integer.valueOf(hashCode4));
                    lo4.c(ih1Var4);
                    lo4.d(c53.r, ih1Var4, U4);
                    StringBuilder sb = new StringBuilder(16);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    new ArrayList();
                    og ogVar = new og(bz2.F.a, sb.length(), 0, 12);
                    arrayList.add(ogVar);
                    arrayList2.add(ogVar);
                    arrayList.size();
                    String str3 = this.u;
                    sb.append(str3 != null ? str3 : "");
                    if (arrayList.isEmpty()) {
                        i72.b("Nothing to pop.");
                    }
                    ((og) arrayList.remove(arrayList.size() - 1)).c = sb.length();
                    if (str != null) {
                        sb.append("  ".concat(str));
                    }
                    String sb2 = sb.toString();
                    ArrayList arrayList3 = new ArrayList(arrayList2.size());
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        arrayList3.add(((og) arrayList2.get(i)).a(sb.length()));
                    }
                    nv4.c(new rg(sb2, arrayList3), new wl2(1.0f, true), 0L, 0L, 0L, 0L, 2, false, 1, 0, null, null, bz2.G, ih1Var4, 0);
                    nv4.b(bz2.t(cv2Var.f, zonedDateTime, context, ih1Var4), u42.G(d53Var2, bz2.E, 0.0f, 0.0f, 0.0f, 14), b80.b(0.6f, g40Var.b), 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var4, 48, 0, 131064);
                    ih1Var4.q(true);
                    break;
                } else {
                    ih1Var4.X();
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ ay2(dm3 dm3Var, String str, String str2, cv2 cv2Var, ZonedDateTime zonedDateTime, Context context, g40 g40Var) {
        this.p = dm3Var;
        this.u = str;
        this.v = str2;
        this.q = cv2Var;
        this.r = zonedDateTime;
        this.s = context;
        this.t = g40Var;
    }
}
