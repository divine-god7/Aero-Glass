package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class n64 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ n64(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        qg qgVar;
        yv4 yv4Var;
        int i;
        int i2;
        byte b = this.o;
        t45 t45Var = t45.a;
        int i3 = 0;
        switch (b) {
            case u42.s /* 0 */:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Integer num = obj2 != null ? (Integer) obj2 : null;
                num.getClass();
                int intValue = num.intValue();
                Object obj3 = list.get(1);
                Integer num2 = obj3 != null ? (Integer) obj3 : null;
                num2.getClass();
                return new aw4(im4.a(intValue, num2.intValue()));
            case 1:
                obj.getClass();
                List list2 = (List) obj;
                Object obj4 = list2.get(0);
                int i4 = b80.m;
                Boolean bool = Boolean.FALSE;
                x92.j(obj4, bool);
                b80 b80Var = obj4 != null ? x92.j(obj4, Boolean.FALSE) ? new b80(b80.l) : new b80(x92.b(((Integer) obj4).intValue())) : null;
                b80Var.getClass();
                long j = b80Var.a;
                Object obj5 = list2.get(1);
                q64 q64Var = r64.x;
                x92.j(obj5, bool);
                qc3 qc3Var = obj5 != null ? (qc3) q64Var.p.k(obj5) : null;
                qc3Var.getClass();
                long j2 = qc3Var.a;
                Object obj6 = list2.get(2);
                Float f = obj6 != null ? (Float) obj6 : null;
                f.getClass();
                return new mf4(j, j2, f.floatValue());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                obj.getClass();
                return new vs4(((Integer) obj).intValue());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                obj.getClass();
                List list3 = (List) obj;
                Object obj7 = list3.get(0);
                String str = obj7 != null ? (String) obj7 : null;
                str.getClass();
                Object obj8 = list3.get(1);
                return new gs2(str, (x92.j(obj8, Boolean.FALSE) || obj8 == null) ? null : (vv4) ((bg1) r64.i.q).k(obj8), i3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                obj.getClass();
                return new bu4(((Integer) obj).intValue());
            case 5:
                obj.getClass();
                return new c32(((Integer) obj).intValue());
            case 6:
                obj.getClass();
                List list4 = (List) obj;
                ArrayList arrayList = new ArrayList(list4.size());
                int size = list4.size();
                while (i3 < size) {
                    Object obj9 = list4.get(i3);
                    qg qgVar2 = (x92.j(obj9, Boolean.FALSE) || obj9 == null) ? null : (qg) ((bg1) r64.b.q).k(obj9);
                    qgVar2.getClass();
                    arrayList.add(qgVar2);
                    i3++;
                }
                return arrayList;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                obj.getClass();
                return new me1(((Integer) obj).intValue());
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                obj.getClass();
                return new ne1(((Integer) obj).intValue());
            case 9:
                Boolean bool2 = Boolean.FALSE;
                if (x92.j(obj, bool2)) {
                    return new lw4(lw4.c);
                }
                obj.getClass();
                List list5 = (List) obj;
                Object obj10 = list5.get(0);
                Float f2 = obj10 != null ? (Float) obj10 : null;
                f2.getClass();
                float floatValue = f2.floatValue();
                Object obj11 = list5.get(1);
                q64 q64Var2 = r64.w;
                x92.j(obj11, bool2);
                mw4 mw4Var = obj11 != null ? (mw4) q64Var2.p.k(obj11) : null;
                mw4Var.getClass();
                return new lw4(wn4.j(floatValue, mw4Var.a));
            case 10:
                return x92.j(obj, 0) ? new mw4(8589934592L) : x92.j(obj, 1) ? new mw4(4294967296L) : new mw4(0L);
            case 11:
                if (x92.j(obj, Boolean.FALSE)) {
                    return new qc3(9205357640488583168L);
                }
                obj.getClass();
                List list6 = (List) obj;
                Object obj12 = list6.get(0);
                Float f3 = obj12 != null ? (Float) obj12 : null;
                f3.getClass();
                float floatValue2 = f3.floatValue();
                Object obj13 = list6.get(1);
                (obj13 != null ? (Float) obj13 : null).getClass();
                return new qc3((Float.floatToRawIntBits(floatValue2) << 32) | (Float.floatToRawIntBits(r11.floatValue()) & 4294967295L));
            case w17.c /* 12 */:
                obj.getClass();
                List list7 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list7.size());
                int size2 = list7.size();
                while (i3 < size2) {
                    Object obj14 = list7.get(i3);
                    cu2 cu2Var = (x92.j(obj14, Boolean.FALSE) || obj14 == null) ? null : (cu2) ((bg1) r64.z.q).k(obj14);
                    cu2Var.getClass();
                    arrayList2.add(cu2Var);
                    i3++;
                }
                return new du2(arrayList2);
            case 13:
                obj.getClass();
                return new cu2(u37.a((String) obj));
            case 14:
                obj.getClass();
                List list8 = (List) obj;
                Object obj15 = list8.get(0);
                String str2 = obj15 != null ? (String) obj15 : null;
                str2.getClass();
                Object obj16 = list8.get(1);
                return new fs2(str2, (x92.j(obj16, Boolean.FALSE) || obj16 == null) ? null : (vv4) ((bg1) r64.i.q).k(obj16));
            case ho4.e /* 15 */:
                obj.getClass();
                List list9 = (List) obj;
                Object obj17 = list9.get(0);
                float f4 = vr2.b;
                q64 q64Var3 = r64.B;
                Boolean bool3 = Boolean.FALSE;
                x92.j(obj17, bool3);
                vr2 vr2Var = obj17 != null ? (vr2) q64Var3.p.k(obj17) : null;
                vr2Var.getClass();
                float f5 = vr2Var.a;
                Object obj18 = list9.get(1);
                q64 q64Var4 = r64.C;
                x92.j(obj18, bool3);
                xr2 xr2Var = obj18 != null ? (xr2) q64Var4.p.k(obj18) : null;
                xr2Var.getClass();
                int i5 = xr2Var.a;
                Object obj19 = list9.get(2);
                q64 q64Var5 = r64.D;
                x92.j(obj19, bool3);
                wr2 wr2Var = obj19 != null ? (wr2) q64Var5.p.k(obj19) : null;
                wr2Var.getClass();
                return new yr2(f5, i5, wr2Var.a);
            case 16:
                obj.getClass();
                float floatValue3 = ((Float) obj).floatValue();
                vr2.a(floatValue3);
                return new vr2(floatValue3);
            case 17:
                obj.getClass();
                return new xr2(((Integer) obj).intValue());
            case 18:
                obj.getClass();
                List list10 = (List) obj;
                Object obj20 = list10.get(0);
                wg wgVar = obj20 != null ? (wg) obj20 : null;
                wgVar.getClass();
                Object obj21 = list10.get(2);
                Integer num3 = obj21 != null ? (Integer) obj21 : null;
                num3.getClass();
                int intValue2 = num3.intValue();
                Object obj22 = list10.get(3);
                Integer num4 = obj22 != null ? (Integer) obj22 : null;
                num4.getClass();
                int intValue3 = num4.intValue();
                Object obj23 = list10.get(4);
                String str3 = obj23 != null ? (String) obj23 : null;
                str3.getClass();
                switch (wgVar.ordinal()) {
                    case u42.s /* 0 */:
                        Object obj24 = list10.get(1);
                        lm3 lm3Var = (x92.j(obj24, Boolean.FALSE) || obj24 == null) ? null : (lm3) ((bg1) r64.g.q).k(obj24);
                        lm3Var.getClass();
                        qgVar = new qg(intValue2, intValue3, lm3Var, str3);
                        break;
                    case 1:
                        Object obj25 = list10.get(1);
                        kk4 kk4Var = (x92.j(obj25, Boolean.FALSE) || obj25 == null) ? null : (kk4) ((bg1) r64.h.q).k(obj25);
                        kk4Var.getClass();
                        qgVar = new qg(intValue2, intValue3, kk4Var, str3);
                        break;
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        Object obj26 = list10.get(1);
                        f75 f75Var = (x92.j(obj26, Boolean.FALSE) || obj26 == null) ? null : (f75) ((bg1) r64.c.q).k(obj26);
                        f75Var.getClass();
                        qgVar = new qg(intValue2, intValue3, f75Var, str3);
                        break;
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        Object obj27 = list10.get(1);
                        s55 s55Var = (x92.j(obj27, Boolean.FALSE) || obj27 == null) ? null : (s55) ((bg1) r64.d.q).k(obj27);
                        s55Var.getClass();
                        qgVar = new qg(intValue2, intValue3, s55Var, str3);
                        break;
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        Object obj28 = list10.get(1);
                        gs2 gs2Var = (x92.j(obj28, Boolean.FALSE) || obj28 == null) ? null : (gs2) ((bg1) r64.e.q).k(obj28);
                        gs2Var.getClass();
                        qgVar = new qg(intValue2, intValue3, gs2Var, str3);
                        break;
                    case 5:
                        Object obj29 = list10.get(1);
                        fs2 fs2Var = (x92.j(obj29, Boolean.FALSE) || obj29 == null) ? null : (fs2) ((bg1) r64.f.q).k(obj29);
                        fs2Var.getClass();
                        qgVar = new qg(intValue2, intValue3, fs2Var, str3);
                        break;
                    case 6:
                        Object obj30 = list10.get(1);
                        String str4 = obj30 != null ? (String) obj30 : null;
                        str4.getClass();
                        qgVar = new qg(intValue2, intValue3, eo4.a(str4), str3);
                        break;
                    default:
                        kp.r();
                        return null;
                }
                return qgVar;
            case 19:
                obj.getClass();
                return new wr2(((Integer) obj).intValue());
            case 20:
                String str5 = obj != null ? (String) obj : null;
                str5.getClass();
                return new f75(str5);
            case 21:
                String str6 = obj != null ? (String) obj : null;
                str6.getClass();
                return new s55(str6);
            case 22:
                obj.getClass();
                List list11 = (List) obj;
                Object obj31 = list11.get(0);
                q64 q64Var6 = r64.q;
                Boolean bool4 = Boolean.FALSE;
                x92.j(obj31, bool4);
                vs4 vs4Var = obj31 != null ? (vs4) q64Var6.p.k(obj31) : null;
                vs4Var.getClass();
                int i6 = vs4Var.a;
                Object obj32 = list11.get(1);
                q64 q64Var7 = r64.r;
                x92.j(obj32, bool4);
                bu4 bu4Var = obj32 != null ? (bu4) q64Var7.p.k(obj32) : null;
                bu4Var.getClass();
                int i7 = bu4Var.a;
                Object obj33 = list11.get(2);
                mw4[] mw4VarArr = lw4.b;
                q64 q64Var8 = r64.v;
                x92.j(obj33, bool4);
                lw4 lw4Var = obj33 != null ? (lw4) q64Var8.p.k(obj33) : null;
                lw4Var.getClass();
                long j3 = lw4Var.a;
                Object obj34 = list11.get(3);
                ev4 ev4Var = ev4.c;
                ev4 ev4Var2 = (x92.j(obj34, bool4) || obj34 == null) ? null : (ev4) ((bg1) r64.l.q).k(obj34);
                Object obj35 = list11.get(4);
                mr3 mr3Var = (x92.j(obj35, bool4) || obj35 == null) ? null : (mr3) ((bg1) a66.a.q).k(obj35);
                Object obj36 = list11.get(5);
                yr2 yr2Var = yr2.d;
                yr2 yr2Var2 = (x92.j(obj36, bool4) || obj36 == null) ? null : (yr2) ((bg1) r64.A.q).k(obj36);
                Object obj37 = list11.get(6);
                tr2 tr2Var = (x92.j(obj37, bool4) || obj37 == null) ? null : (tr2) ((bg1) a66.c.q).k(obj37);
                tr2Var.getClass();
                int i8 = tr2Var.a;
                Object obj38 = list11.get(7);
                q64 q64Var9 = r64.s;
                x92.j(obj38, bool4);
                c32 c32Var = obj38 != null ? (c32) q64Var9.p.k(obj38) : null;
                c32Var.getClass();
                int i9 = c32Var.a;
                Object obj39 = list11.get(8);
                boolean j4 = x92.j(obj39, bool4);
                f44 f44Var = a66.d;
                if (j4 || obj39 == null) {
                    i = i8;
                    i2 = i9;
                    yv4Var = null;
                } else {
                    yv4Var = (yv4) ((bg1) f44Var.q).k(obj39);
                    i = i8;
                    i2 = i9;
                }
                return new lm3(i6, i7, j3, ev4Var2, mr3Var, yr2Var2, i, i2, yv4Var);
            case 23:
                obj.getClass();
                List list12 = (List) obj;
                Object obj40 = list12.get(0);
                int i10 = b80.m;
                Boolean bool5 = Boolean.FALSE;
                x92.j(obj40, bool5);
                b80 b80Var2 = obj40 != null ? x92.j(obj40, Boolean.FALSE) ? new b80(b80.l) : new b80(x92.b(((Integer) obj40).intValue())) : null;
                b80Var2.getClass();
                long j5 = b80Var2.a;
                Object obj41 = list12.get(1);
                mw4[] mw4VarArr2 = lw4.b;
                bg1 bg1Var = r64.v.p;
                x92.j(obj41, bool5);
                lw4 lw4Var2 = obj41 != null ? (lw4) bg1Var.k(obj41) : null;
                lw4Var2.getClass();
                long j6 = lw4Var2.a;
                Object obj42 = list12.get(2);
                qe1 qe1Var = qe1.p;
                qe1 qe1Var2 = (x92.j(obj42, bool5) || obj42 == null) ? null : (qe1) ((bg1) r64.m.q).k(obj42);
                Object obj43 = list12.get(3);
                me1 me1Var = (x92.j(obj43, bool5) || obj43 == null) ? null : (me1) ((bg1) r64.t.q).k(obj43);
                Object obj44 = list12.get(4);
                ne1 ne1Var = (x92.j(obj44, bool5) || obj44 == null) ? null : (ne1) ((bg1) r64.u.q).k(obj44);
                Object obj45 = list12.get(6);
                String str7 = obj45 != null ? (String) obj45 : null;
                Object obj46 = list12.get(7);
                x92.j(obj46, bool5);
                lw4 lw4Var3 = obj46 != null ? (lw4) bg1Var.k(obj46) : null;
                lw4Var3.getClass();
                long j7 = lw4Var3.a;
                Object obj47 = list12.get(8);
                jx jxVar = (x92.j(obj47, bool5) || obj47 == null) ? null : (jx) ((bg1) r64.n.q).k(obj47);
                Object obj48 = list12.get(9);
                dv4 dv4Var = (x92.j(obj48, bool5) || obj48 == null) ? null : (dv4) ((bg1) r64.k.q).k(obj48);
                Object obj49 = list12.get(10);
                du2 du2Var = du2.q;
                du2 du2Var2 = (x92.j(obj49, bool5) || obj49 == null) ? null : (du2) ((bg1) r64.y.q).k(obj49);
                Object obj50 = list12.get(11);
                x92.j(obj50, bool5);
                b80 b80Var3 = obj50 != null ? x92.j(obj50, Boolean.FALSE) ? new b80(b80.l) : new b80(x92.b(((Integer) obj50).intValue())) : null;
                b80Var3.getClass();
                long j8 = b80Var3.a;
                Object obj51 = list12.get(12);
                yt4 yt4Var = (x92.j(obj51, bool5) || obj51 == null) ? null : (yt4) ((bg1) r64.j.q).k(obj51);
                Object obj52 = list12.get(13);
                mf4 mf4Var = mf4.d;
                return new kk4(j5, j6, qe1Var2, me1Var, ne1Var, (pd1) null, str7, j7, jxVar, dv4Var, du2Var2, j8, yt4Var, (x92.j(obj52, bool5) || obj52 == null) ? null : (mf4) ((bg1) r64.o.q).k(obj52), 49184);
            case 24:
                return t45Var;
            case 25:
                return t45Var;
            case 26:
                return t45Var;
            case 27:
                return t45Var;
            case 28:
                return String.valueOf(b33.W(((ey0) obj).o));
            default:
                i54 i54Var = (i54) obj;
                i54Var.getClass();
                return Boolean.valueOf(i54Var.A());
        }
    }
}
