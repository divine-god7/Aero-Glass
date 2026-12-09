package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class vg {
    public static final dm3 a;

    static {
        s31 s31Var = s31.o;
        a = new dm3(s31Var, s31Var);
    }

    public static final void a(rg rgVar, List list, ih1 ih1Var, int i) {
        ih1Var.e0(-1794596951);
        int i2 = (i & 6) == 0 ? (ih1Var.f(rgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(list) ? 32 : 16;
        }
        byte b = 0;
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                qg qgVar = (qg) list.get(i3);
                qg1 qg1Var = (qg1) qgVar.a;
                int i4 = qgVar.b;
                int i5 = qgVar.c;
                Object P = ih1Var.P();
                if (P == yb0.a) {
                    P = ab.c;
                    ih1Var.m0(P);
                }
                i33 i33Var = (i33) P;
                int hashCode = Long.hashCode(ih1Var.T);
                to3 l = ih1Var.l();
                g53 U = w70.U(ih1Var, d53.a);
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
                qg1Var.e(rgVar.subSequence(i4, i5).p, ih1Var, 0);
                ih1Var.q(true);
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new tg(rgVar, list, i, b);
        }
    }

    public static final boolean b(rg rgVar) {
        int length = rgVar.p.length();
        List list = rgVar.o;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                qg qgVar = (qg) list.get(i);
                if ((qgVar.f() instanceof eo4) && x92.j("androidx.compose.foundation.text.inlineContent", qgVar.h()) && sg.c(0, length, qgVar.g(), qgVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [s31] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public static final dm3 c(rg rgVar, Map map) {
        Collection collection;
        if (map == null || map.isEmpty()) {
            return a;
        }
        int length = rgVar.p.length();
        List list = rgVar.o;
        if (list != null) {
            collection = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                qg qgVar = (qg) list.get(i);
                Object obj = qgVar.a;
                int i2 = qgVar.c;
                int i3 = qgVar.b;
                String str = qgVar.d;
                if ((obj instanceof eo4) && "androidx.compose.foundation.text.inlineContent".equals(str) && sg.c(0, length, i3, i2)) {
                    Object obj2 = qgVar.a;
                    obj2.getClass();
                    collection.add(new qg(i3, i2, ((eo4) obj2).a, str));
                }
            }
        } else {
            collection = s31.o;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size2 = collection.size();
        for (int i4 = 0; i4 < size2; i4++) {
            if (map.get(((qg) collection.get(i4)).a) != null) {
                kp.x();
                return null;
            }
        }
        return new dm3(arrayList, arrayList2);
    }
}
