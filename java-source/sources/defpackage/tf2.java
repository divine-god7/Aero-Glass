package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class tf2 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ tf2(c44 c44Var) {
        this.o = (byte) 19;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        e22 e22Var;
        byte b = this.o;
        r3 = null;
        kk4 kk4Var = null;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                l42 l42Var = (l42) obj;
                l42Var.getClass();
                c52 c52Var = l42Var.a;
                ck4 ck4Var = new ck4(b80.b);
                int i = m65.a;
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new on3(10.5f - 6.5f, 10.5f));
                arrayList.add(new sn3(6.5f, 6.5f, 0.0f, true, true, 2.0f * 6.5f, 0.0f));
                arrayList.add(new sn3(6.5f, 6.5f, 0.0f, true, true, (-2.0f) * 6.5f, 0.0f));
                arrayList.add(kn3.c);
                c52.a(c52Var, arrayList, 0, null, ck4Var, 1.5f, 1, 1);
                ck4 ck4Var2 = new ck4(b80.b);
                int i2 = m65.a;
                c52.a(c52Var, ru3.g(15.5f, 15.5f, 20.0f, 20.0f).a, 0, null, ck4Var2, 1.5f, 1, 1);
                return t45Var;
            case 1:
                cr3 cr3Var = (cr3) obj;
                if (cr3Var.F()) {
                    u03 u03Var = cr3Var.p;
                    if (!u03Var.C) {
                        bg1 e = cr3Var.o.e();
                        if (cr3Var.o.c() != null) {
                            u03Var.Y0();
                        } else if (e == null) {
                            u03Var.v = null;
                            u03Var.w = null;
                            u03Var.u = null;
                            u03Var.Y0();
                        } else {
                            u03Var.v = null;
                            u03Var.w = null;
                            u03Var.F0(cr3Var, 9223372034707292159L, 0L);
                            u03Var.u = e;
                        }
                    }
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                cr3 cr3Var2 = (cr3) obj;
                if (cr3Var2.F() && (e22Var = cr3Var2.q) != null) {
                    u03 u03Var2 = cr3Var2.p;
                    q83 q83Var = u03Var2.F;
                    r83 r83Var = q83Var != null ? (r83) q83Var.g(e22Var) : null;
                    if (r83Var != null) {
                        y44 y44Var = u03Var2.E;
                        if (y44Var != null) {
                            y44Var.a(e22Var);
                        }
                        u03Var2.W0(r83Var);
                        r83Var.b();
                    }
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((oa3) obj).c();
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                cb3 cb3Var = (cb3) obj;
                gl2 gl2Var = cb3Var.I;
                try {
                    if (cb3Var.F()) {
                        cb3Var.L1(true);
                    }
                    return t45Var;
                } catch (Throwable th) {
                    gl2Var.Z(th);
                    throw null;
                }
            case 5:
                uj3 uj3Var = ((cb3) obj).h0;
                if (uj3Var != null) {
                    ((vt1) uj3Var).c();
                }
                return t45Var;
            case 6:
                oc3 oc3Var = (oc3) obj;
                if (oc3Var.F()) {
                    oc3Var.o.U();
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                to3 to3Var = (to3) obj;
                int i3 = z9.a;
                t11 t11Var = e7.b;
                to3Var.getClass();
                Context context = (Context) n63.N(to3Var, t11Var);
                tu0 tu0Var = (tu0) n63.N(to3Var, qc0.h);
                kj3 kj3Var = (kj3) n63.N(to3Var, lj3.a);
                if (kj3Var == null) {
                    return null;
                }
                return new h8(context, tu0Var, kj3Var.a, kj3Var.b);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                gl2 gl2Var2 = (gl2) obj;
                if (gl2Var2.I()) {
                    gl2.U(gl2Var2, false, 7);
                }
                return t45Var;
            case 9:
                gl2 gl2Var3 = (gl2) obj;
                if (gl2Var3.I()) {
                    gl2.W(gl2Var3, false, 7);
                }
                return t45Var;
            case 10:
                gl2 gl2Var4 = (gl2) obj;
                if (gl2Var4.I()) {
                    gl2Var4.G();
                }
                return t45Var;
            case 11:
                gl2 gl2Var5 = (gl2) obj;
                if (gl2Var5.I()) {
                    gl2Var5.V(false);
                }
                return t45Var;
            case w17.c /* 12 */:
                gl2 gl2Var6 = (gl2) obj;
                if (gl2Var6.I()) {
                    gl2Var6.V(false);
                }
                return t45Var;
            case 13:
                gl2 gl2Var7 = (gl2) obj;
                if (gl2Var7.I()) {
                    gl2Var7.T(false);
                }
                return t45Var;
            case 14:
                gl2 gl2Var8 = (gl2) obj;
                if (gl2Var8.I()) {
                    gl2Var8.T(false);
                }
                return t45Var;
            case ho4.e /* 15 */:
                obj.getClass();
                return Boolean.valueOf(!((xj3) obj).F());
            case 16:
                return t45Var;
            case 17:
                return t45Var;
            case 18:
                ((zf1) obj).a();
                return t45Var;
            case 19:
                ((gp0) obj).getClass();
                throw new qb3(0);
            case 20:
                return t45Var;
            case 21:
                return new u54((Map) obj);
            case 22:
                return obj;
            case 23:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                bg1 bg1Var = (bg1) r64.h.q;
                Boolean bool = Boolean.FALSE;
                kk4 kk4Var2 = (x92.j(obj2, bool) || obj2 == null) ? null : (kk4) bg1Var.k(obj2);
                Object obj3 = list.get(1);
                kk4 kk4Var3 = (x92.j(obj3, bool) || obj3 == null) ? null : (kk4) bg1Var.k(obj3);
                Object obj4 = list.get(2);
                kk4 kk4Var4 = (x92.j(obj4, bool) || obj4 == null) ? null : (kk4) bg1Var.k(obj4);
                Object obj5 = list.get(3);
                if (!x92.j(obj5, bool) && obj5 != null) {
                    kk4Var = (kk4) bg1Var.k(obj5);
                }
                return new vv4(kk4Var2, kk4Var3, kk4Var4, kk4Var);
            case 24:
                obj.getClass();
                List list2 = (List) obj;
                Object obj6 = list2.get(1);
                List list3 = (x92.j(obj6, Boolean.FALSE) || obj6 == null) ? null : (List) ((bg1) r64.a.q).k(obj6);
                Object obj7 = list2.get(0);
                String str = obj7 != null ? (String) obj7 : null;
                str.getClass();
                return new rg(list3, str);
            case 25:
                obj.getClass();
                return new yt4(((Integer) obj).intValue());
            case 26:
                obj.getClass();
                List list4 = (List) obj;
                return new dv4(((Number) list4.get(0)).floatValue(), ((Number) list4.get(1)).floatValue());
            case 27:
                obj.getClass();
                List list5 = (List) obj;
                Object obj8 = list5.get(0);
                mw4[] mw4VarArr = lw4.b;
                bg1 bg1Var2 = r64.v.p;
                Boolean bool2 = Boolean.FALSE;
                x92.j(obj8, bool2);
                lw4 lw4Var = obj8 != null ? (lw4) bg1Var2.k(obj8) : null;
                lw4Var.getClass();
                long j = lw4Var.a;
                Object obj9 = list5.get(1);
                x92.j(obj9, bool2);
                lw4 lw4Var2 = obj9 != null ? (lw4) bg1Var2.k(obj9) : null;
                lw4Var2.getClass();
                return new ev4(j, lw4Var2.a);
            case 28:
                obj.getClass();
                return new qe1(((Integer) obj).intValue());
            default:
                obj.getClass();
                return new jx(((Float) obj).floatValue());
        }
    }

    public /* synthetic */ tf2(byte b) {
        this.o = b;
    }
}
