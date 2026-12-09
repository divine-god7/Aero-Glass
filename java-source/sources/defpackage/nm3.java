package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class nm3 {
    public static final void a(final bk bkVar, final String str, final si1 si1Var, final s32 s32Var, final bg1 bg1Var, final zf1 zf1Var, g53 g53Var, final yf yfVar, ih1 ih1Var, final int i) {
        final g53 g53Var2;
        ih1 ih1Var2;
        boolean z;
        List list;
        Iterator it;
        boolean z2;
        ih1 ih1Var3 = ih1Var;
        String str2 = bkVar.b;
        s32Var.getClass();
        bg1Var.getClass();
        zf1Var.getClass();
        ih1Var3.e0(1908656007);
        int i2 = (i & 6) == 0 ? (ih1Var3.f(bkVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= ih1Var3.f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var3.f(si1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var3.f(s32Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var3.h(bg1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ih1Var3.h(zf1Var) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i3 |= (16777216 & i) == 0 ? ih1Var3.f(yfVar) : ih1Var3.h(yfVar) ? 8388608 : 4194304;
        }
        int i4 = i3;
        if (ih1Var3.U(i4 & 1, (4793491 & i4) != 4793490)) {
            boolean f = ih1Var3.f(bkVar.a);
            Object P = ih1Var3.P();
            g70 g70Var = yb0.a;
            Object obj = P;
            if (f || P == g70Var) {
                tm3 x = ux5.x("");
                ih1Var3.m0(x);
                obj = x;
            }
            w83 w83Var = (w83) obj;
            int i5 = i4 & 112;
            boolean z3 = ((i4 & 7168) == 2048) | (i5 == 32);
            Object P2 = ih1Var3.P();
            char c = ' ';
            byte b = 3;
            ne0 ne0Var = null;
            Object obj2 = P2;
            if (z3 || P2 == g70Var) {
                o9 o9Var = new o9(s32Var, str, ne0Var, b);
                ih1Var3.m0(o9Var);
                obj2 = o9Var;
            }
            boolean z4 = false;
            w83 Q = or4.Q(null, str, s32Var, (pg1) obj2, ih1Var3, ((i4 >> 3) & 896) | i5 | 6);
            boolean f2 = ih1Var3.f((List) Q.getValue()) | ih1Var3.f((String) w83Var.getValue()) | ih1Var3.f(str2);
            Object P3 = ih1Var3.P();
            if (f2 || P3 == g70Var) {
                List list2 = (List) Q.getValue();
                if (list2 != null) {
                    String str3 = (String) w83Var.getValue();
                    str2.getClass();
                    str3.getClass();
                    String lowerCase = str3.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    List K = ko4.K(lowerCase, new char[]{' '}, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : K) {
                        if (!ko4.C((String) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        String lowerCase2 = ko4.S(so4.o((String) next, '_', c)).toString().toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i6 = 0;
                            while (i6 < size) {
                                Object obj4 = arrayList.get(i6);
                                i6++;
                                String str4 = (String) obj4;
                                it = it2;
                                z2 = false;
                                if (!ko4.t(lowerCase2, str4, false)) {
                                    break;
                                } else {
                                    it2 = it;
                                }
                            }
                        }
                        it = it2;
                        z2 = false;
                        arrayList2.add(next);
                        c = ' ';
                        z4 = z2;
                        it2 = it;
                    }
                    String lowerCase3 = str2.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    z = true;
                    char[] cArr = new char[1];
                    cArr[z4 ? 1 : 0] = ' ';
                    List K2 = ko4.K(lowerCase3, cArr, 6);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj5 : K2) {
                        if (((String) obj5).length() >= 3) {
                            arrayList3.add(obj5);
                        }
                    }
                    list = v70.J0(arrayList2, new tm(arrayList3, (byte) 7));
                } else {
                    z = true;
                    list = null;
                }
                ih1Var3.m0(list);
                P3 = list;
            } else {
                z = true;
            }
            List list3 = (List) P3;
            c81 c81Var = th4.c;
            Object P4 = ih1Var3.P();
            Object obj6 = P4;
            if (P4 == g70Var) {
                fj fjVar = fj.c;
                ih1Var3.m0(fjVar);
                obj6 = fjVar;
            }
            g53 a = tq4.a(c81Var, t45.a, (PointerInputEventHandler) obj6);
            i33 c2 = wz.c(g70.w, false);
            int hashCode = Long.hashCode(ih1Var3.T);
            to3 l = ih1Var3.l();
            g53 U = w70.U(ih1Var3, a);
            sb0.d.getClass();
            ih1Var3.g0();
            if (ih1Var3.S) {
                ih1Var3.k(gl2.g0);
            } else {
                ih1Var3.p0();
            }
            lo4.d(c53.t, ih1Var3, c2);
            lo4.d(c53.s, ih1Var3, l);
            lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode));
            lo4.c(ih1Var3);
            lo4.d(c53.r, ih1Var3, U);
            b33.d(yfVar, null, ih1Var3, (i4 >> 21) & 14);
            int i7 = i4 >> 6;
            ih1 ih1Var4 = ih1Var3;
            rm1.d(si1Var, kp0.V(u42.G(or4.e0(c81Var), 0.0f, 10.0f, 0.0f, 0.0f, 13), "chooseIcon"), ho4.d(2131755164, ih1Var3), zf1Var, null, true, null, yfVar, null, d7.I(1158245366, new j60(w83Var, si1Var, bkVar, bg1Var, list3, str, s32Var), ih1Var3), ih1Var4, (i7 & 7168) | (i7 & 14) | 805502976 | (29360128 & i4), 336);
            ih1Var4.q(z);
            g53Var2 = d53.a;
            ih1Var2 = ih1Var4;
        } else {
            ih1Var3.X();
            g53Var2 = g53Var;
            ih1Var2 = ih1Var3;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1() { // from class: k60
                @Override // defpackage.pg1
                public final Object f(Object obj7, Object obj8) {
                    ((Integer) obj8).getClass();
                    nm3.a(bk.this, str, si1Var, s32Var, bg1Var, zf1Var, g53Var2, yfVar, (ih1) obj7, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void b(String str, ih1 ih1Var, int i) {
        ih1Var.e0(1377292119);
        int i2 = i | (ih1Var.f(str) ? 4 : 2);
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            nv4.b(str, u42.G(th4.d(d53.a, 1.0f), 0.0f, 48.0f, 0.0f, 0.0f, 13), 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.f, ih1Var, (i2 & 14) | 48, 0, 130044);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ir1(str, i, (byte) 4);
        }
    }

    public static final ay4 c(f53 f53Var, bg1 bg1Var) {
        gl2 X = x92.X(f53Var);
        int i = X.p;
        xy3 rectManager = ((n6) jl2.a(X)).getRectManager();
        by4 by4Var = rectManager.d;
        by4Var.getClass();
        s73 s73Var = by4Var.a;
        ay4 ay4Var = new ay4(by4Var, i, f53Var, bg1Var);
        Object b = s73Var.b(i);
        if (b == null) {
            s73Var.i(i, ay4Var);
            b = ay4Var;
        }
        ay4 ay4Var2 = (ay4) b;
        if (ay4Var2 != ay4Var) {
            while (true) {
                ay4 ay4Var3 = ay4Var2.d;
                if (ay4Var3 == null) {
                    break;
                }
                ay4Var2 = ay4Var3;
            }
            ay4Var2.d = ay4Var;
        }
        gl2 X2 = x92.X(f53Var.o);
        if (X2.u != -4) {
            v73 v73Var = rectManager.c;
            int d = rectManager.d(X2);
            long[] jArr = (long[]) v73Var.b;
            int i2 = d + 2;
            jArr[i2] = (jArr[i2] & 8070450532247928831L) | (-8070450532247928832L);
        }
        rectManager.f = true;
        rectManager.j();
        return ay4Var;
    }
}
