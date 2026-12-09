package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class u36 {
    public static final ji0 a = new ji0(3);

    public static final List a(int i, int i2, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return s31.o;
        }
        ArrayList arrayList2 = new ArrayList(list);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            tn2 tn2Var = (tn2) arrayList.get(i3);
            int index = tn2Var.getIndex();
            if (i <= index && index <= i2) {
                arrayList2.add(tn2Var);
            }
        }
        z70.j0(arrayList2, a);
        return arrayList2;
    }

    public static final void b(ya4 ya4Var, int i, q74 q74Var) {
        ya4 ya4Var2;
        z83 z83Var = new z83(new ya4[16]);
        List i2 = ya4Var.i(false, false);
        while (true) {
            z83Var.d(z83Var.q, i2);
            while (true) {
                int i3 = z83Var.q;
                if (i3 == 0) {
                    return;
                }
                ya4Var2 = (ya4) z83Var.k(i3 - 1);
                boolean J = kp0.J(ya4Var2);
                ta4 ta4Var = ya4Var2.d;
                q83 q83Var = ta4Var.o;
                if (!J && !q83Var.c(db4.j)) {
                    cb3 d = ya4Var2.d();
                    if (d == null) {
                        throw ru3.d("Expected semantics node to have a coordinator.");
                    }
                    x82 c0 = w70.c0(w70.p(d, true));
                    if (c0.a < c0.c && c0.b < c0.d) {
                        Object g = ta4Var.o.g(sa4.e);
                        if (g == null) {
                            g = null;
                        }
                        pg1 pg1Var = (pg1) g;
                        Object g2 = q83Var.g(db4.v);
                        p74 p74Var = (p74) (g2 != null ? g2 : null);
                        if (pg1Var != null && p74Var != null && ((Number) p74Var.b.a()).floatValue() > 0.0f) {
                            int i4 = 1 + i;
                            q74Var.k(new r74(ya4Var2, i4, c0, d));
                            b(ya4Var2, i4, q74Var);
                        }
                    }
                }
            }
            i2 = ya4Var2.i(false, false);
        }
    }
}
