package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class bx6 {
    public static final void a(g53 g53Var, final mp mpVar, pp ppVar, gy gyVar, int i, int i2, final ab0 ab0Var, ih1 ih1Var, final int i3, final int i4) {
        int i5;
        final g53 g53Var2;
        final pp ppVar2;
        final int i6;
        final int i7;
        ih1Var.e0(-1303174015);
        int i8 = i4 & 1;
        if (i8 != 0) {
            i5 = i3 | 6;
        } else {
            i5 = (ih1Var.f(g53Var) ? 4 : 2) | i3;
        }
        int i9 = i4 & 4;
        if (i9 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= ih1Var.f(ppVar) ? 256 : 128;
        }
        int i10 = i5 | 224256;
        if (ih1Var.U(i10 & 1, (599187 & i10) != 599186)) {
            if (i8 != 0) {
                g53Var = d53.a;
            }
            g53 g53Var3 = g53Var;
            if (i9 != 0) {
                ppVar = x92.b;
            }
            pp ppVar3 = ppVar;
            gyVar = g70.y;
            b(g53Var3, mpVar, ppVar3, t57.t, ab0Var, ih1Var, (i10 & 14) | 1572912 | (i10 & 896) | 12807168);
            i6 = Integer.MAX_VALUE;
            i7 = Integer.MAX_VALUE;
            g53Var2 = g53Var3;
            ppVar2 = ppVar3;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            ppVar2 = ppVar;
            i6 = i;
            i7 = i2;
        }
        final gy gyVar2 = gyVar;
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: pb1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    bx6.a(g53.this, mpVar, ppVar2, gyVar2, i6, i7, ab0Var, (ih1) obj, e44.Z(i3 | 1), i4);
                    return t45.a;
                }
            };
        }
    }

    public static final void b(g53 g53Var, mp mpVar, pp ppVar, t57 t57Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        Object obj;
        boolean z;
        Object obj2;
        Object obj3 = g70.y;
        ih1Var.e0(-1956591841);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(mpVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(ppVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.f(obj3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.d(Integer.MAX_VALUE) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ih1Var.d(Integer.MAX_VALUE) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            obj = t57Var;
            i2 |= ih1Var.f(obj) ? 1048576 : 524288;
        } else {
            obj = t57Var;
        }
        if ((i & 12582912) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (ih1Var.U(i3 & 1, (i3 & 4793491) != 4793490)) {
            int i4 = i3 & 3670016;
            boolean z2 = i4 == 1048576;
            Object P = ih1Var.P();
            Object obj4 = yb0.a;
            if (z2 || P == obj4) {
                obj.getClass();
                P = new rb1();
                ih1Var.m0(P);
            }
            rb1 rb1Var = (rb1) P;
            int i5 = i3 >> 3;
            boolean f = ((((i5 & 896) ^ 384) > 256 && ih1Var.f(obj3)) || (i5 & 384) == 256) | ((((i5 & 14) ^ 6) > 4 && ih1Var.f(mpVar)) || (i5 & 6) == 4) | ((((i5 & 112) ^ 48) > 32 && ih1Var.f(ppVar)) || (i5 & 48) == 32) | ((((i5 & 7168) ^ 3072) > 2048 && ih1Var.d(Integer.MAX_VALUE)) || (i5 & 3072) == 2048) | ((((57344 & i5) ^ 24576) > 16384 && ih1Var.d(Integer.MAX_VALUE)) || (i5 & 24576) == 16384) | ih1Var.f(rb1Var);
            Object P2 = ih1Var.P();
            if (f || P2 == obj4) {
                Object tb1Var = new tb1(mpVar, ppVar, mpVar.b(), new ok0(), ppVar.b(), rb1Var);
                ih1Var.m0(tb1Var);
                P2 = tb1Var;
            }
            tb1 tb1Var2 = (tb1) P2;
            boolean z3 = (i4 == 1048576) | ((i3 & 29360128) == 8388608) | ((i3 & 458752) == 131072);
            Object P3 = ih1Var.P();
            if (z3 || P3 == obj4) {
                ArrayList arrayList = new ArrayList();
                z = true;
                arrayList.add(new ab0(-1192950673, true, new be4(ab0Var, (byte) 2)));
                t57Var.getClass();
                ih1Var.m0(arrayList);
                obj2 = arrayList;
            } else {
                z = true;
                obj2 = P3;
            }
            ab0 ab0Var2 = new ab0(1271844412, z, new iz4((List) obj2, (byte) 5));
            boolean f2 = ih1Var.f(tb1Var2);
            Object P4 = ih1Var.P();
            if (f2 || P4 == obj4) {
                P4 = new m63(tb1Var2);
                ih1Var.m0(P4);
            }
            i33 i33Var = (i33) P4;
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, g53Var);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, i33Var);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ab0Var2.f(ih1Var, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ya0(g53Var, mpVar, ppVar, t57Var, ab0Var, i);
        }
    }
}
