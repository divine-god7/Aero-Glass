package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xf3 {
    public static final f44 a = ux5.w(new se0((byte) 29), new zd3((byte) 12));

    public static final void a(final zf1 zf1Var, g53 g53Var, zf1 zf1Var2, zf1 zf1Var3, bg1 bg1Var, sg1 sg1Var, rg1 rg1Var, rg1 rg1Var2, boolean z, final boolean z2, zf3 zf3Var, ih1 ih1Var, int i) {
        boolean z3;
        zf1 zf1Var4;
        zf3 zf3Var2;
        ih1 ih1Var2;
        final zf3 zf3Var3;
        int i2;
        w83 w83Var;
        String str;
        Context context;
        boolean z4;
        ArrayList arrayList;
        df4 df4Var;
        List list;
        int i3;
        yf3 yf3Var;
        y4 y4Var;
        w83 w83Var2;
        final qm3 qm3Var;
        Context context2;
        w83 w83Var3;
        ih1 ih1Var3;
        bg1 bg1Var2;
        zf3 zf3Var4;
        boolean z5;
        Object obj;
        bg1 bg1Var3 = bg1Var;
        final byte b = 0;
        Integer num = 0;
        zf1Var.getClass();
        ih1Var.e0(650332867);
        int i4 = i | (ih1Var.h(zf1Var) ? 4 : 2) | (ih1Var.f(g53Var) ? 32 : 16) | (ih1Var.h(zf1Var2) ? 256 : 128) | (ih1Var.h(zf1Var3) ? 2048 : 1024) | (ih1Var.h(bg1Var3) ? 16384 : 8192) | (ih1Var.g(z) ? 67108864 : 33554432) | (ih1Var.g(z2) ? 536870912 : 268435456);
        if (ih1Var.U(i4 & 1, (306783379 & i4) != 306783378)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                i85 a2 = bu2.a(ih1Var);
                if (a2 == null) {
                    kp.w("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    c85 k = tn4.k(fz3.a(zf3.class), a2, null, x92.Q(wn4.h(a2), ih1Var), wn4.g(a2), ih1Var);
                    ih1Var2 = ih1Var;
                    zf3Var3 = (zf3) k;
                }
            } else {
                ih1Var.X();
                zf3Var3 = zf3Var;
                ih1Var2 = ih1Var;
            }
            ih1Var2.r();
            Context context3 = (Context) ih1Var2.j(e7.b);
            y4 y4Var2 = (y4) ih1Var2.j(g5.a);
            Object[] objArr = new Object[0];
            boolean h = ih1Var2.h(zf3Var3);
            Object P = ih1Var2.P();
            Object obj2 = yb0.a;
            if (h || P == obj2) {
                P = new zf1() { // from class: uf3
                    @Override // defpackage.zf1
                    public final Object a() {
                        byte b2 = b;
                        zf3 zf3Var5 = zf3Var3;
                        switch (b2) {
                            case u42.s /* 0 */:
                                u7 u7Var = zf3Var5.f;
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it = yf3.z.iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    if (((yf3) next) != yf3.v || (!u7Var.d() && u7Var.f() != null)) {
                                        arrayList2.add(next);
                                    }
                                }
                                return o35.Y(arrayList2);
                            default:
                                return Boolean.valueOf(!zf3Var5.d.e());
                        }
                    }
                };
                ih1Var2.m0(P);
            }
            final s52 s52Var = (s52) ux5.E(objArr, a, (zf1) P, ih1Var2, 0);
            Object P2 = ih1Var2.P();
            if (P2 == obj2) {
                xf2 xf2Var = (xf2) zf3Var3.b.c.o.getValue();
                if (xf2Var != null) {
                    Iterator it = yf3.z.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        } else {
                            obj = it.next();
                            if (x92.j(((yf3) obj).name(), xf2Var.u)) {
                                break;
                            }
                        }
                    }
                    yf3 yf3Var2 = (yf3) obj;
                    if (yf3Var2 != null) {
                        P2 = new ye4(yf3Var2, xf2Var.v);
                        ih1Var2.m0(P2);
                    }
                }
                P2 = null;
                ih1Var2.m0(P2);
            }
            ye4 ye4Var = (ye4) P2;
            Object[] objArr2 = new Object[0];
            boolean h2 = ih1Var2.h(ye4Var) | ih1Var2.f(s52Var);
            Object P3 = ih1Var2.P();
            if (h2 || P3 == obj2) {
                P3 = new ti1(ye4Var, s52Var, (byte) 28);
                ih1Var2.m0(P3);
            }
            qm3 qm3Var2 = (qm3) ux5.C(objArr2, (zf1) P3, ih1Var2, 0);
            int h3 = qm3Var2.h();
            w82 F = w70.F(s52Var);
            int i5 = F.p;
            if (F.isEmpty()) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: " + F + '.');
            }
            if (h3 < num.intValue()) {
                h3 = num.intValue();
            } else if (h3 > Integer.valueOf(i5).intValue()) {
                h3 = Integer.valueOf(i5).intValue();
            }
            yf3 yf3Var3 = (yf3) s52Var.get(h3);
            boolean z6 = ye4Var != null && ye4Var.a.compareTo(yf3.r) > 0;
            Object[] objArr3 = new Object[0];
            boolean h4 = ih1Var2.h(zf3Var3);
            Object P4 = ih1Var2.P();
            if (h4 || P4 == obj2) {
                i2 = i4;
                final byte b2 = 1;
                P4 = new zf1() { // from class: uf3
                    @Override // defpackage.zf1
                    public final Object a() {
                        byte b22 = b2;
                        zf3 zf3Var5 = zf3Var3;
                        switch (b22) {
                            case u42.s /* 0 */:
                                u7 u7Var = zf3Var5.f;
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = yf3.z.iterator();
                                while (it2.hasNext()) {
                                    Object next = it2.next();
                                    if (((yf3) next) != yf3.v || (!u7Var.d() && u7Var.f() != null)) {
                                        arrayList2.add(next);
                                    }
                                }
                                return o35.Y(arrayList2);
                            default:
                                return Boolean.valueOf(!zf3Var5.d.e());
                        }
                    }
                };
                ih1Var2.m0(P4);
            } else {
                i2 = i4;
            }
            boolean booleanValue = ((Boolean) ux5.C(objArr3, (zf1) P4, ih1Var2, 0)).booleanValue();
            boolean f = ih1Var2.f(context3);
            Object P5 = ih1Var2.P();
            if (f || P5 == obj2) {
                P5 = xk.e(context3);
                ih1Var2.m0(P5);
            }
            String str2 = (String) P5;
            boolean f2 = ih1Var2.f(str2);
            Object P6 = ih1Var2.P();
            if (f2 || P6 == obj2) {
                P6 = v70.J0(xk.a, new tm(str2, (byte) 10));
                ih1Var2.m0(P6);
            }
            List list2 = (List) P6;
            Object[] objArr4 = new Object[0];
            boolean h5 = ih1Var2.h(context3);
            Object P7 = ih1Var2.P();
            if (h5 || P7 == obj2) {
                P7 = new bo0(context3, (byte) 9);
                ih1Var2.m0(P7);
            }
            w83 w83Var4 = (w83) ux5.C(objArr4, (zf1) P7, ih1Var2, 0);
            int i6 = i2 & 1879048192;
            boolean z7 = i6 == 536870912;
            Object P8 = ih1Var2.P();
            if (z7 || P8 == obj2) {
                if (z2) {
                    fb5 fb5Var = (fb5) zf3Var3.c.k.o.getValue();
                    if (fb5Var instanceof cb5) {
                        bb5 bb5Var = ((cb5) fb5Var).a.b;
                        if (bb5Var instanceof za5) {
                            context = context3;
                            df4Var = new df4(((za5) bb5Var).a, 2);
                        } else {
                            context = context3;
                            if (!bb5Var.equals(ab5.a)) {
                                g24.c();
                                return;
                            }
                            df4Var = new df4(null, 1);
                        }
                    } else {
                        context = context3;
                        df4Var = new df4(null, 3);
                    }
                    ArrayList arrayList2 = jf4.a;
                    List Q = w70.Q(df4Var);
                    ArrayList arrayList3 = jf4.a;
                    str = str2;
                    ArrayList arrayList4 = new ArrayList();
                    w83Var = w83Var4;
                    int size = arrayList3.size();
                    z4 = z6;
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = size;
                        Object obj3 = arrayList3.get(i7);
                        int i9 = i7 + 1;
                        ArrayList arrayList5 = arrayList3;
                        ef4 ef4Var = (ef4) obj3;
                        cf4 cf4Var = ef4Var instanceof cf4 ? (cf4) ef4Var : null;
                        if ((cf4Var != null ? cf4Var.a : null) != df4Var.a) {
                            arrayList4.add(obj3);
                        }
                        size = i8;
                        arrayList3 = arrayList5;
                        i7 = i9;
                    }
                    arrayList = v70.F0(Q, v70.K0(arrayList4, arrayList3.size() - 1));
                } else {
                    w83Var = w83Var4;
                    str = str2;
                    context = context3;
                    z4 = z6;
                    zf3Var3.getClass();
                    arrayList = jf4.a;
                }
                P8 = arrayList;
                ih1Var2.m0(P8);
            } else {
                w83Var = w83Var4;
                str = str2;
                context = context3;
                z4 = z6;
            }
            List list3 = (List) P8;
            Object[] objArr5 = new Object[0];
            boolean h6 = ih1Var2.h(list3) | ih1Var2.h(ye4Var);
            Object P9 = ih1Var2.P();
            if (h6 || P9 == obj2) {
                P9 = new ti1(list3, ye4Var, (byte) 29);
                ih1Var2.m0(P9);
            }
            w83 w83Var5 = (w83) ux5.C(objArr5, (zf1) P9, ih1Var2, 0);
            ef4 a3 = jf4.a((String) w83Var5.getValue(), list3);
            if (a3 == null) {
                a3 = (ef4) v70.v0(list3);
            }
            Object[] objArr6 = new Object[0];
            boolean f3 = ih1Var2.f(a3);
            Object P10 = ih1Var2.P();
            if (f3 || P10 == obj2) {
                P10 = new la(a3, (byte) 29);
                ih1Var2.m0(P10);
            }
            w83 w83Var6 = (w83) ux5.C(objArr6, (zf1) P10, ih1Var2, 0);
            Object[] objArr7 = new Object[0];
            boolean h7 = ih1Var2.h(ye4Var);
            Object P11 = ih1Var2.P();
            if (h7 || P11 == obj2) {
                list = list3;
                i3 = 0;
                P11 = new vf3(ye4Var, (byte) 0);
                ih1Var2.m0(P11);
            } else {
                list = list3;
                i3 = 0;
            }
            qm3 qm3Var3 = (qm3) ux5.C(objArr7, (zf1) P11, ih1Var2, i3);
            Object[] objArr8 = new Object[i3];
            Object P12 = ih1Var2.P();
            if (P12 == obj2) {
                P12 = new zw1((byte) 28);
                ih1Var2.m0(P12);
            }
            w83 w83Var7 = (w83) ux5.C(objArr8, (zf1) P12, ih1Var2, 48);
            Object P13 = ih1Var2.P();
            if (P13 == obj2) {
                P13 = ux5.x(null);
                ih1Var2.m0(P13);
            }
            w83 w83Var8 = (w83) P13;
            w83 F2 = ux5.F(zf1Var2, ih1Var2);
            Object P14 = ih1Var2.P();
            if (P14 == obj2) {
                P14 = kp0.y(ih1Var2);
                ih1Var2.m0(P14);
            }
            final ai0 ai0Var = (ai0) P14;
            boolean h8 = ih1Var2.h(zf3Var3) | ih1Var2.d(yf3Var3.ordinal()) | ih1Var2.f(a3) | ih1Var2.f(qm3Var3) | ih1Var2.h(y4Var2) | ih1Var2.f(w83Var7) | ih1Var2.f(F2);
            Object P15 = ih1Var2.P();
            if (h8 || P15 == obj2) {
                P15 = new vx1(zf3Var3, yf3Var3, a3, y4Var2, qm3Var3, w83Var7, w83Var8, F2, (ne0) null);
                yf3Var = yf3Var3;
                y4Var = y4Var2;
                w83Var2 = w83Var8;
                ih1Var2.m0(P15);
            } else {
                y4Var = y4Var2;
                w83Var2 = w83Var8;
                yf3Var = yf3Var3;
            }
            kp0.n((pg1) P15, ih1Var2, yf3Var);
            Object P16 = ih1Var2.P();
            if (P16 == obj2) {
                P16 = ux5.x(Boolean.FALSE);
                ih1Var2.m0(P16);
            }
            final w83 w83Var9 = (w83) P16;
            boolean h9 = ih1Var2.h(zf3Var3) | (i6 == 536870912);
            Object P17 = ih1Var2.P();
            if (h9 || P17 == obj2) {
                P17 = new ij1(zf3Var3, z2, w83Var2, (byte) 5);
                ih1Var2.m0(P17);
            }
            final bg1 bg1Var4 = (bg1) P17;
            final boolean z8 = z4;
            boolean f4 = ih1Var2.f(qm3Var2) | ih1Var2.f(s52Var) | ih1Var2.h(ai0Var) | ih1Var2.g(z8) | ih1Var2.f(bg1Var4) | ih1Var2.f(a3) | ih1Var2.h(zf3Var3) | (i6 == 536870912) | ((i2 & 14) == 4);
            Object P18 = ih1Var2.P();
            if (f4 || P18 == obj2) {
                qm3Var = qm3Var2;
                context2 = context;
                w83Var3 = w83Var6;
                final ef4 ef4Var2 = a3;
                final w83 w83Var10 = w83Var2;
                final zf3 zf3Var5 = zf3Var3;
                ih1Var3 = ih1Var2;
                zf1 zf1Var5 = new zf1() { // from class: wf3
                    @Override // defpackage.zf1
                    public final Object a() {
                        qm3 qm3Var4 = qm3Var;
                        if (qm3Var4.h() < s52.this.size() - 1) {
                            qm3Var4.i(qm3Var4.h() + 1);
                        } else {
                            w83 w83Var11 = w83Var9;
                            if (!((Boolean) w83Var11.getValue()).booleanValue()) {
                                w83Var11.setValue(Boolean.TRUE);
                                kp0.M(ai0Var, null, new jw1(z8, bg1Var4, ef4Var2, zf3Var5, z2, zf1Var, w83Var10, null), 3);
                            }
                        }
                        return t45.a;
                    }
                };
                bg1Var2 = bg1Var4;
                zf3Var3 = zf3Var5;
                ih1Var3.m0(zf1Var5);
                P18 = zf1Var5;
            } else {
                bg1Var2 = bg1Var4;
                ih1Var3 = ih1Var2;
                w83Var3 = w83Var6;
                qm3Var = qm3Var2;
                context2 = context;
            }
            zf1 zf1Var6 = (zf1) P18;
            boolean z9 = (qm3Var.h() <= 0 || yf3Var == yf3.x || ((Boolean) w83Var9.getValue()).booleanValue()) ? false : true;
            boolean f5 = ih1Var3.f(qm3Var);
            Object P19 = ih1Var3.P();
            if (f5 || P19 == obj2) {
                P19 = new zk(qm3Var, (byte) 2);
                ih1Var3.m0(P19);
            }
            n63.a(z9, (zf1) P19, ih1Var3, 0, 0);
            String str3 = (String) w83Var.getValue();
            boolean h10 = ih1Var3.h(zf3Var3);
            Object P20 = ih1Var3.P();
            if (h10 || P20 == obj2) {
                P20 = new wc1(2, zf3Var3, zf3.class, "currentPicture", "currentPicture-viCIZxY(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 3);
                ih1Var3.m0(P20);
            }
            tc2 tc2Var = (ah1) P20;
            w83 w83Var11 = w83Var;
            String str4 = str;
            yf3 yf3Var4 = yf3Var;
            boolean f6 = ((i2 & 57344) == 16384) | ih1Var3.f(w83Var11) | ih1Var3.f(str4) | ih1Var3.h(y4Var);
            Object P21 = ih1Var3.P();
            if (f6 || P21 == obj2) {
                bg1Var3 = bg1Var;
                P21 = new ne(y4Var, bg1Var3, w83Var11, str4);
                ih1Var3.m0(P21);
            } else {
                bg1Var3 = bg1Var;
            }
            bg1 bg1Var5 = (bg1) P21;
            boolean f7 = ih1Var3.f(w83Var5) | ih1Var3.f(w83Var3);
            Object P22 = ih1Var3.P();
            if (f7 || P22 == obj2) {
                P22 = new h80(w83Var5, w83Var3, (byte) 11);
                ih1Var3.m0(P22);
            }
            bg1 bg1Var6 = (bg1) P22;
            boolean f8 = ih1Var3.f(bg1Var2) | ih1Var3.f(a3) | ih1Var3.f(w83Var3) | ih1Var3.h(y4Var) | ih1Var3.f(zf1Var6);
            Object P23 = ih1Var3.P();
            if (f8 || P23 == obj2) {
                P23 = new sa(bg1Var2, a3, y4Var, zf1Var6, w83Var3);
                ih1Var3.m0(P23);
            }
            zf1 zf1Var7 = (zf1) P23;
            boolean h11 = ih1Var3.h(y4Var) | ih1Var3.h(context2) | ih1Var3.h(zf3Var3) | ih1Var3.f(zf1Var6);
            Object P24 = ih1Var3.P();
            if (h11 || P24 == obj2) {
                zf3 zf3Var6 = zf3Var3;
                P24 = new j5(y4Var, context2, zf3Var6, zf1Var6, (byte) 11);
                zf3Var4 = zf3Var6;
                ih1Var3.m0(P24);
            } else {
                zf3Var4 = zf3Var3;
            }
            zf1 zf1Var8 = (zf1) P24;
            boolean h12 = ih1Var3.h(y4Var) | ih1Var3.f(zf1Var6);
            Object P25 = ih1Var3.P();
            if (h12 || P25 == obj2) {
                P25 = new tf3(y4Var, zf1Var6, (byte) 1);
                ih1Var3.m0(P25);
            }
            zf1 zf1Var9 = (zf1) P25;
            boolean h13 = ih1Var3.h(y4Var);
            Object P26 = ih1Var3.P();
            if (h13 || P26 == obj2) {
                z5 = true;
                P26 = new gg0(y4Var, (byte) 1);
                ih1Var3.m0(P26);
            } else {
                z5 = true;
            }
            bg1 bg1Var7 = (bg1) P26;
            boolean h14 = ih1Var3.h(y4Var) | ((i2 & 234881024) == 67108864 ? z5 : false);
            Object P27 = ih1Var3.P();
            if (h14 || P27 == obj2) {
                z3 = z;
                P27 = new rz4(y4Var, z3, (byte) 5);
                ih1Var3.m0(P27);
            } else {
                z3 = z;
            }
            pg1 pg1Var = (pg1) P27;
            int i10 = i2;
            boolean h15 = ih1Var3.h(y4Var) | ((i10 & 7168) == 2048) | ih1Var3.f(zf1Var6);
            Object P28 = ih1Var3.P();
            if (h15 || P28 == obj2) {
                zf1Var4 = zf1Var3;
                P28 = new sf3(y4Var, zf1Var4, zf1Var6, (byte) 0);
                ih1Var3.m0(P28);
            } else {
                zf1Var4 = zf1Var3;
            }
            zf1 zf1Var10 = (zf1) P28;
            boolean h16 = ih1Var3.h(y4Var) | ih1Var3.f(zf1Var6);
            Object P29 = ih1Var3.P();
            if (h16 || P29 == obj2) {
                P29 = new tf3(y4Var, zf1Var6, (byte) 0);
                ih1Var3.m0(P29);
            }
            rf3.p(yf3Var4, zf1Var6, g53Var, list2, str3, bg1Var5, list, a3, bg1Var6, zf1Var7, booleanValue, zf1Var8, zf1Var9, bg1Var7, pg1Var, zf1Var10, (zf1) P29, null, null, false, sg1Var, rg1Var, rg1Var2, (pg1) tc2Var, ih1Var3, (i10 << 3) & 896, 438);
            zf3Var2 = zf3Var4;
        } else {
            z3 = z;
            zf1Var4 = zf1Var3;
            ih1Var.X();
            zf3Var2 = zf3Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new xv2(zf1Var, g53Var, zf1Var2, zf1Var4, bg1Var3, sg1Var, rg1Var, rg1Var2, z3, z2, zf3Var2, i);
        }
    }
}
