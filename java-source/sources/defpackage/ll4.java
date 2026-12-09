package defpackage;

import android.content.res.Configuration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ll4 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ si1 q;
    public final /* synthetic */ yf r;
    public final /* synthetic */ vy3 s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ ll4(bm4 bm4Var, yf yfVar, nu nuVar, si1 si1Var, s32 s32Var, bg1 bg1Var, vy3 vy3Var, boolean z, boolean z2) {
        this.v = bm4Var;
        this.r = yfVar;
        this.w = nuVar;
        this.q = si1Var;
        this.x = s32Var;
        this.p = bg1Var;
        this.s = vy3Var;
        this.t = z;
        this.u = z2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b;
        t45 t45Var;
        Iterator it;
        rn rnVar;
        d53 d53Var;
        b00 b00Var;
        bp2 bp2Var;
        si1 si1Var;
        byte b2 = this.o;
        t45 t45Var2 = t45.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        int i = 1;
        switch (b2) {
            case u42.s /* 0 */:
                bm4 bm4Var = (bm4) obj5;
                nu nuVar = (nu) obj4;
                s32 s32Var = (s32) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    WeakHashMap weakHashMap = lf5.w;
                    float d = n63.i(wn4.c(ih1Var).f, ih1Var).d() + 11.0f;
                    List R = w70.R(new dm3(kf2.o, ho4.d(2131756065, ih1Var)), new dm3(kf2.p, ho4.d(2131756069, ih1Var)), new dm3(kf2.q, ho4.d(2131756063, ih1Var)), new dm3(kf2.r, ho4.d(2131756067, ih1Var)));
                    List R2 = w70.R(ho4.d(2131756066, ih1Var), ho4.d(2131756070, ih1Var), ho4.d(2131756064, ih1Var), ho4.d(2131756068, ih1Var));
                    boolean f = ih1Var.f((Configuration) ih1Var.j(e7.a)) | ih1Var.f(R) | ih1Var.f(R2);
                    Object P = ih1Var.P();
                    g70 g70Var = yb0.a;
                    if (f || P == g70Var) {
                        List list = R;
                        List list2 = R2;
                        Iterator it2 = list.iterator();
                        Iterator it3 = list2.iterator();
                        b = 0;
                        ArrayList arrayList = new ArrayList(Math.min(w70.s(list, 10), w70.s(list2, 10)));
                        while (it2.hasNext() && it3.hasNext()) {
                            Object next = it2.next();
                            String str = (String) it3.next();
                            dm3 dm3Var = (dm3) next;
                            kf2 kf2Var = (kf2) dm3Var.o;
                            String str2 = (String) dm3Var.p;
                            char[] cArr = new char[i];
                            cArr[0] = ',';
                            List K = ko4.K(str, cArr, 6);
                            t45 t45Var3 = t45Var2;
                            ArrayList arrayList2 = new ArrayList(w70.s(K, 10));
                            Iterator it4 = K.iterator();
                            while (it4.hasNext()) {
                                arrayList2.add(ko4.S((String) it4.next()).toString());
                            }
                            ArrayList arrayList3 = new ArrayList();
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size) {
                                int i3 = size;
                                Object obj6 = arrayList2.get(i2);
                                i2++;
                                if (((String) obj6).length() > 0) {
                                    arrayList3.add(obj6);
                                }
                                size = i3;
                            }
                            arrayList.add(new l61(kf2Var, str2, arrayList3));
                            t45Var2 = t45Var3;
                            i = 1;
                        }
                        t45Var = t45Var2;
                        ih1Var.m0(arrayList);
                        P = arrayList;
                    } else {
                        t45Var = t45Var2;
                        b = 0;
                    }
                    List list3 = (List) P;
                    String str3 = bm4Var.a;
                    boolean f2 = ih1Var.f(str3) | ih1Var.f(list3);
                    Object P2 = ih1Var.P();
                    if (f2 || P2 == g70Var) {
                        rn rnVar2 = new rn(new mn(b));
                        str3.getClass();
                        list3.getClass();
                        String a = rnVar2.a(str3);
                        if (a.length() < 2) {
                            P2 = s31.o;
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it5 = list3.iterator();
                            while (it5.hasNext()) {
                                Object next2 = it5.next();
                                l61 l61Var = (l61) next2;
                                ArrayList F0 = v70.F0(w70.Q(l61Var.b), l61Var.c);
                                if (!F0.isEmpty()) {
                                    int size2 = F0.size();
                                    int i4 = 0;
                                    while (i4 < size2) {
                                        Object obj7 = F0.get(i4);
                                        i4++;
                                        it = it5;
                                        String a2 = rnVar2.a((String) obj7);
                                        if (a2.startsWith(a)) {
                                            rnVar = rnVar2;
                                        } else {
                                            rnVar = rnVar2;
                                            ArrayList arrayList5 = F0;
                                            List K2 = ko4.K(a2, new char[]{' '}, 6);
                                            if (!(K2 instanceof Collection) || !K2.isEmpty()) {
                                                Iterator it6 = K2.iterator();
                                                while (it6.hasNext()) {
                                                    if (so4.q((String) it6.next(), a)) {
                                                    }
                                                }
                                            }
                                            rnVar2 = rnVar;
                                            it5 = it;
                                            F0 = arrayList5;
                                        }
                                        arrayList4.add(next2);
                                        rnVar2 = rnVar;
                                        it5 = it;
                                    }
                                }
                                rnVar = rnVar2;
                                it = it5;
                                rnVar2 = rnVar;
                                it5 = it;
                            }
                            P2 = arrayList4;
                        }
                        ih1Var.m0(P2);
                    }
                    List list4 = (List) P2;
                    bp2 a3 = dp2.a(0, 3, ih1Var);
                    f94 f94Var = bm4Var.b;
                    boolean f3 = ih1Var.f(a3);
                    Object P3 = ih1Var.P();
                    if (f3 || P3 == g70Var) {
                        P3 = new nl4(a3, null, (byte) 0);
                        ih1Var.m0(P3);
                    }
                    kp0.o(str3, f94Var, (pg1) P3, ih1Var);
                    hy hyVar = g70.q;
                    b00 b00Var2 = b00.a;
                    d53 d53Var2 = d53.a;
                    g53 f4 = th4.n(b00Var2.a(d53Var2, hyVar), 0.0f, 600.0f, 1).f(th4.c);
                    yf yfVar = this.r;
                    if (yfVar == null) {
                        b00Var = b00Var2;
                        d53Var = d53Var2;
                        bp2Var = a3;
                    } else {
                        d53Var = d53Var2;
                        b00Var = b00Var2;
                        bp2Var = a3;
                        f4 = yfVar.b(f4, o41.c(or4.m0(70, 80, null, 4), 2), o41.d(or4.m0(70, 0, null, 6), 2));
                    }
                    g53 V = kp0.V(or4.C(f4), "spotlightResults");
                    float f5 = ip1.a;
                    gk3 gk3Var = new gk3(16.0f, d, 16.0f, 64.0f);
                    boolean f6 = ih1Var.f(bm4Var);
                    si1 si1Var2 = this.q;
                    boolean f7 = f6 | ih1Var.f(si1Var2) | ih1Var.f(s32Var) | ih1Var.f(nuVar) | ih1Var.h(list4);
                    Object P4 = ih1Var.P();
                    if (f7 || P4 == g70Var) {
                        si1Var = si1Var2;
                        P4 = new l9((Object) bm4Var, (Object) si1Var, (Object) s32Var, (Object) nuVar, (Object) list4, (byte) 14);
                        ih1Var.m0(P4);
                    } else {
                        si1Var = si1Var2;
                    }
                    f27.a(0, 504, null, null, null, (bg1) P4, ih1Var, bp2Var, V, null, gk3Var, false);
                    String str4 = bm4Var.a;
                    g53 G = u42.G(or4.K(or4.C(th4.n(b00Var.a(d53Var, g70.w), 0.0f, 600.0f, 1))), 0.0f, 0.0f, 0.0f, 8.0f, 7);
                    boolean f8 = ih1Var.f(bm4Var) | ih1Var.f(nuVar);
                    Object P5 = ih1Var.P();
                    if (f8 || P5 == g70Var) {
                        P5 = new uk4(bm4Var, nuVar);
                        ih1Var.m0(P5);
                    }
                    xf6.n(str4, this.p, (zf1) P5, si1Var, yfVar, this.s, this.t, G, this.u, ih1Var, 0);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                xf6.n((String) obj5, this.p, (zf1) obj4, this.q, this.r, this.s, this.t, (g53) obj3, this.u, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var2;
    }

    public /* synthetic */ ll4(String str, bg1 bg1Var, zf1 zf1Var, si1 si1Var, yf yfVar, vy3 vy3Var, boolean z, g53 g53Var, boolean z2, int i) {
        this.v = str;
        this.p = bg1Var;
        this.w = zf1Var;
        this.q = si1Var;
        this.r = yfVar;
        this.s = vy3Var;
        this.t = z;
        this.x = g53Var;
        this.u = z2;
    }
}
