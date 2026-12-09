package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class o64 implements pg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ o64(byte b) {
        this.o = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        wg wgVar;
        Object a;
        switch (this.o) {
            case u42.s /* 0 */:
                return Integer.valueOf(((bu4) obj2).a);
            case 1:
                return Integer.valueOf(((c32) obj2).a);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return Integer.valueOf(((me1) obj2).a);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return Integer.valueOf(((ne1) obj2).a);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                lw4 lw4Var = (lw4) obj2;
                return lw4Var != null ? lw4.a(lw4Var.a, lw4.c) : false ? Boolean.FALSE : w70.j(Float.valueOf(lw4.c(lw4Var.a)), r64.a(new mw4(lw4.b(lw4Var.a)), r64.w, (s54) obj));
            case 5:
                fs2 fs2Var = (fs2) obj2;
                return w70.j(fs2Var.b(), r64.a(fs2Var.a(), r64.i, (s54) obj));
            case 6:
                long j = ((mw4) obj2).a;
                if (mw4.a(j, 8589934592L)) {
                    return 0;
                }
                if (mw4.a(j, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                qc3 qc3Var = (qc3) obj2;
                return qc3Var != null ? qc3.c(qc3Var.a, 9205357640488583168L) : false ? Boolean.FALSE : w70.j(Float.valueOf(Float.intBitsToFloat((int) (qc3Var.a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (qc3Var.a & 4294967295L))));
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                s54 s54Var = (s54) obj;
                qg qgVar = (qg) obj2;
                Object f = qgVar.f();
                if (f instanceof lm3) {
                    wgVar = wg.o;
                } else if (f instanceof kk4) {
                    wgVar = wg.p;
                } else if (f instanceof f75) {
                    wgVar = wg.q;
                } else if (f instanceof s55) {
                    wgVar = wg.r;
                } else if (f instanceof gs2) {
                    wgVar = wg.s;
                } else if (f instanceof fs2) {
                    wgVar = wg.t;
                } else {
                    if (!(f instanceof eo4)) {
                        throw new UnsupportedOperationException();
                    }
                    wgVar = wg.u;
                }
                switch (wgVar.ordinal()) {
                    case u42.s /* 0 */:
                        Object f2 = qgVar.f();
                        f2.getClass();
                        a = r64.a((lm3) f2, r64.g, s54Var);
                        break;
                    case 1:
                        Object f3 = qgVar.f();
                        f3.getClass();
                        a = r64.a((kk4) f3, r64.h, s54Var);
                        break;
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        Object f4 = qgVar.f();
                        f4.getClass();
                        a = r64.a((f75) f4, r64.c, s54Var);
                        break;
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        Object f5 = qgVar.f();
                        f5.getClass();
                        a = r64.a((s55) f5, r64.d, s54Var);
                        break;
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        Object f6 = qgVar.f();
                        f6.getClass();
                        a = r64.a((gs2) f6, r64.e, s54Var);
                        break;
                    case 5:
                        Object f7 = qgVar.f();
                        f7.getClass();
                        a = r64.a((fs2) f7, r64.f, s54Var);
                        break;
                    case 6:
                        Object f8 = qgVar.f();
                        f8.getClass();
                        a = ((eo4) f8).b();
                        break;
                    default:
                        kp.r();
                        return null;
                }
                return w70.j(wgVar, a, Integer.valueOf(qgVar.g()), Integer.valueOf(qgVar.e()), qgVar.h());
            case 9:
                s54 s54Var2 = (s54) obj;
                List list = ((du2) obj2).o;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(r64.a((cu2) list.get(i), r64.z, s54Var2));
                }
                return arrayList;
            case 10:
                return ((cu2) obj2).a.toLanguageTag();
            case 11:
                s54 s54Var3 = (s54) obj;
                yr2 yr2Var = (yr2) obj2;
                return w70.j(r64.a(new vr2(yr2Var.a), r64.B, s54Var3), r64.a(new xr2(yr2Var.b), r64.C, s54Var3), r64.a(new wr2(yr2Var.c), r64.D, s54Var3));
            case w17.c /* 12 */:
                return Float.valueOf(((vr2) obj2).a);
            case 13:
                return Integer.valueOf(((xr2) obj2).a);
            case 14:
                return Integer.valueOf(((wr2) obj2).a);
            case ho4.e /* 15 */:
                return ((f75) obj2).a();
            case 16:
                s54 s54Var4 = (s54) obj;
                lm3 lm3Var = (lm3) obj2;
                Object a2 = r64.a(new vs4(lm3Var.a), r64.q, s54Var4);
                Object a3 = r64.a(new bu4(lm3Var.b), r64.r, s54Var4);
                Object a4 = r64.a(new lw4(lm3Var.c), r64.v, s54Var4);
                ev4 ev4Var = lm3Var.d;
                ev4 ev4Var2 = ev4.c;
                Object a5 = r64.a(ev4Var, r64.l, s54Var4);
                Object a6 = r64.a(lm3Var.e, a66.a, s54Var4);
                yr2 yr2Var2 = lm3Var.f;
                yr2 yr2Var3 = yr2.d;
                return w70.j(a2, a3, a4, a5, a6, r64.a(yr2Var2, r64.A, s54Var4), r64.a(new tr2(lm3Var.g), a66.c, s54Var4), r64.a(new c32(lm3Var.h), r64.s, s54Var4), r64.a(lm3Var.i, a66.d, s54Var4));
            case 17:
                return ((s55) obj2).a();
            case 18:
                s54 s54Var5 = (s54) obj;
                kk4 kk4Var = (kk4) obj2;
                b80 b80Var = new b80(kk4Var.a.c());
                q64 q64Var = r64.p;
                Object a7 = r64.a(b80Var, q64Var, s54Var5);
                lw4 lw4Var2 = new lw4(kk4Var.b);
                q64 q64Var2 = r64.v;
                Object a8 = r64.a(lw4Var2, q64Var2, s54Var5);
                qe1 qe1Var = kk4Var.c;
                qe1 qe1Var2 = qe1.p;
                Object a9 = r64.a(qe1Var, r64.m, s54Var5);
                Object a10 = r64.a(kk4Var.d, r64.t, s54Var5);
                Object a11 = r64.a(kk4Var.e, r64.u, s54Var5);
                String str = kk4Var.g;
                Object a12 = r64.a(new lw4(kk4Var.h), q64Var2, s54Var5);
                Object a13 = r64.a(kk4Var.i, r64.n, s54Var5);
                Object a14 = r64.a(kk4Var.j, r64.k, s54Var5);
                du2 du2Var = kk4Var.k;
                du2 du2Var2 = du2.q;
                Object a15 = r64.a(du2Var, r64.y, s54Var5);
                Object a16 = r64.a(new b80(kk4Var.l), q64Var, s54Var5);
                Object a17 = r64.a(kk4Var.m, r64.j, s54Var5);
                mf4 mf4Var = kk4Var.n;
                mf4 mf4Var2 = mf4.d;
                return w70.j(a7, a8, a9, a10, a11, -1, str, a12, a13, a14, a15, a16, a17, r64.a(mf4Var, r64.o, s54Var5));
            case 19:
                s54 s54Var6 = (s54) obj;
                vv4 vv4Var = (vv4) obj2;
                kk4 d = vv4Var.d();
                f44 f44Var = r64.h;
                return w70.j(r64.a(d, f44Var, s54Var6), r64.a(vv4Var.a(), f44Var, s54Var6), r64.a(vv4Var.b(), f44Var, s54Var6), r64.a(vv4Var.c(), f44Var, s54Var6));
            case 20:
                Collection collection = (List) obj;
                List list2 = (List) obj2;
                if (collection == null) {
                    collection = s31.o;
                }
                return v70.F0(collection, list2);
            case 21:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayList2 = new ArrayList(list3);
                arrayList2.addAll(list4);
                return arrayList2;
            case 22:
                Float f9 = (Float) obj;
                ((Float) obj2).getClass();
                return f9;
            case 23:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 24:
                return (t34) obj;
            case 25:
                return (String) obj;
            case 26:
                return (t45) obj;
            case 27:
                List list5 = (List) obj;
                List list6 = (List) obj2;
                if (list5 == null) {
                    return list6;
                }
                ArrayList arrayList3 = new ArrayList(list5);
                arrayList3.addAll(list6);
                return arrayList3;
            case 28:
                return (pf4) obj;
            default:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    }
}
