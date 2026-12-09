package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class kn6 {
    public static final void a(si1 si1Var, g53 g53Var, boolean z, zf1 zf1Var, pg1 pg1Var, fn fnVar, ih1 ih1Var, int i) {
        int i2;
        fn fnVar2;
        int i3;
        fn fnVar3;
        int i4;
        fn fnVar4;
        ih1Var.e0(598780555);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(si1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.h(pg1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= 65536;
        }
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                i85 a = bu2.a(ih1Var);
                if (a == null) {
                    kp.w("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i3 = 0;
                    fnVar3 = (fn) tn4.k(fz3.a(fn.class), a, null, x92.Q(wn4.h(a), ih1Var), wn4.g(a), ih1Var);
                    i4 = i2 & (-458753);
                }
            } else {
                ih1Var.X();
                i4 = i2 & (-458753);
                fnVar3 = fnVar;
                i3 = 0;
            }
            ih1Var.r();
            w83 l = u42.l(fnVar3.i, ih1Var, i3, 7);
            Object l2 = u42.l(fnVar3.j, ih1Var, i3, 7);
            Object obj = (Context) ih1Var.j(e7.b);
            Object d = ho4.d(2131755169, ih1Var);
            Object U = kp0.U(ih1Var);
            Object obj2 = (b32) ih1Var.j(rj1.a);
            y4 y4Var = (y4) ih1Var.j(g5.a);
            Object d2 = ho4.d(2131755509, ih1Var);
            Boolean valueOf = Boolean.valueOf(z);
            int i5 = i4;
            boolean h = ((i4 & 896) == 256) | ih1Var.h(y4Var);
            Object P = ih1Var.P();
            Object obj3 = yb0.a;
            if (h || P == obj3) {
                P = new sm(z, y4Var, null, (byte) 0);
                ih1Var.m0(P);
            }
            kp0.n((pg1) P, ih1Var, valueOf);
            um umVar = (um) l.getValue();
            l14 l14Var = fnVar3.b;
            boolean h2 = ih1Var.h(fnVar3);
            Object P2 = ih1Var.P();
            if (h2 || P2 == obj3) {
                P2 = new w8(1, fnVar3, fn.class, "onQueryChange", "onQueryChange(Ljava/lang/String;)V", 0, (byte) 2);
                ih1Var.m0(P2);
            }
            tc2 tc2Var = (ah1) P2;
            boolean h3 = ih1Var.h(fnVar3);
            Object P3 = ih1Var.P();
            if (h3 || P3 == obj3) {
                P3 = new w8(1, fnVar3, fn.class, "unhide", "unhide(Lcom/siddastic/launcher/core/model/AppEntry;)V", 0, (byte) 3);
                ih1Var.m0(P3);
            }
            tc2 tc2Var2 = (ah1) P3;
            bg1 bg1Var = (bg1) tc2Var;
            boolean h4 = ih1Var.h(fnVar3) | ih1Var.f(U) | ih1Var.h(y4Var) | ih1Var.f(obj2) | ih1Var.f(d2);
            Object P4 = ih1Var.P();
            if (h4 || P4 == obj3) {
                fn fnVar5 = fnVar3;
                P4 = new nl((Object) fnVar5, U, (Object) y4Var, obj2, d2, (byte) 1);
                fnVar4 = fnVar5;
                ih1Var.m0(P4);
            } else {
                fnVar4 = fnVar3;
            }
            pg1 pg1Var2 = (pg1) P4;
            boolean f = ih1Var.f(l2) | ih1Var.h(obj) | ih1Var.f(d);
            Object P5 = ih1Var.P();
            if (f || P5 == obj3) {
                P5 = new rd(obj, d, l2, (byte) 2);
                ih1Var.m0(P5);
            }
            bg1 bg1Var2 = (bg1) P5;
            bg1 bg1Var3 = (bg1) tc2Var2;
            boolean h5 = ih1Var.h(y4Var) | ih1Var.h(fnVar4);
            Object P6 = ih1Var.P();
            if (h5 || P6 == obj3) {
                P6 = new m(y4Var, fnVar4, (byte) 6);
                ih1Var.m0(P6);
            }
            int i6 = i5 << 12;
            qm.a(umVar, si1Var, l14Var, bg1Var, pg1Var2, g53Var, z, bg1Var2, bg1Var3, zf1Var, pg1Var, (bg1) P6, ih1Var, ((i5 << 3) & 112) | (458752 & i6) | (i6 & 3670016) | ((i5 << 18) & 1879048192), (i5 >> 12) & 14);
            fnVar2 = fnVar4;
        } else {
            ih1Var.X();
            fnVar2 = fnVar;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new rm(si1Var, g53Var, z, zf1Var, pg1Var, fnVar2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [s31] */
    public static lc5 b(String str) {
        ?? r5;
        if (str != null) {
            List D = ko4.D(str);
            ArrayList arrayList = new ArrayList(w70.s(D, 10));
            Iterator it = D.iterator();
            while (it.hasNext()) {
                arrayList.add(ko4.S((String) it.next()).toString());
            }
            r5 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((String) obj).length() > 0) {
                    r5.add(obj);
                }
            }
        } else {
            r5 = 0;
        }
        if (r5 == 0) {
            r5 = s31.o;
        }
        boolean j = x92.j(v70.w0(r5), "@one");
        return new lc5(v70.K0(v70.r0((Iterable) r5, j ? 1 : 0), 12), j);
    }
}
