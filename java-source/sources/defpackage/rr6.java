package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class rr6 {
    public static final void a(tu4 tu4Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        g53 f;
        ih1Var.e0(1533506138);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(tu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            ih1Var.d0(-885604480);
            if (tu4Var.i()) {
                ne0 ne0Var = null;
                f = new jt4(new mu4(tu4Var, ne0Var, b2)).f(new wt4(tu4Var.x, new nu4(tu4Var, null), new ou4(tu4Var, ne0Var, b2), new dh0(tu4Var, b)));
            } else {
                f = d53.a;
            }
            dy5.b(f, ab0Var, ih1Var, i2 & 112);
            ih1Var.q(false);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new l90(tu4Var, ab0Var, i, b2);
        }
    }

    public static iw5 b(Object obj) {
        if (obj == null) {
            return iw5.g;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (je6.b) {
                str = (String) je6.a.r(str);
            }
            return new ww5(str);
        }
        if (obj instanceof Double) {
            return new ys5((Double) obj);
        }
        if (obj instanceof Long) {
            return new ys5(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new ys5(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new or5((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                kp.q("Invalid value type");
                return null;
            }
            yq5 yq5Var = new yq5();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                yq5Var.t(yq5Var.r(), b(it.next()));
            }
            return yq5Var;
        }
        bw5 bw5Var = new bw5();
        Map map = (Map) obj;
        for (Object obj2 : map.keySet()) {
            iw5 b = b(map.get(obj2));
            if (obj2 != null) {
                if (!(obj2 instanceof String)) {
                    obj2 = obj2.toString();
                }
                bw5Var.h((String) obj2, b);
            }
        }
        return bw5Var;
    }

    public static iw5 c(gr6 gr6Var) {
        if (gr6Var == null) {
            return iw5.f;
        }
        int B = gr6Var.B() - 1;
        if (B == 1) {
            if (!gr6Var.v()) {
                return iw5.m;
            }
            String w = gr6Var.w();
            if (je6.b) {
                w = (String) je6.a.r(w);
            }
            return new ww5(w);
        }
        if (B == 2) {
            return gr6Var.z() ? new ys5(Double.valueOf(gr6Var.A())) : new ys5(null);
        }
        if (B == 3) {
            return gr6Var.x() ? new or5(Boolean.valueOf(gr6Var.y())) : new or5(null);
        }
        if (B != 4) {
            kp.q("Unknown type found. Cannot convert entity");
            return null;
        }
        List t = gr6Var.t();
        ArrayList arrayList = new ArrayList();
        Iterator it = t.iterator();
        while (it.hasNext()) {
            arrayList.add(c((gr6) it.next()));
        }
        return new mw5(gr6Var.u(), arrayList);
    }
}
