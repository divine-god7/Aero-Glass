package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class tb4 extends ub4 {
    public static rb4 c0(Iterator it) {
        it.getClass();
        return new nd0(new bq(it, (byte) 3));
    }

    public static final t91 d0(rb4 rb4Var) {
        c84 c84Var = new c84((byte) 4);
        return rb4Var instanceof s15 ? ((s15) rb4Var).b(c84Var) : new t91(rb4Var, new c84((byte) 5), c84Var);
    }

    public static rb4 e0(Object obj, bg1 bg1Var) {
        return obj == null ? w31.a : new xh1(new vf3(obj, (byte) 6), bg1Var);
    }

    public static rb4 f0(rb4 rb4Var, int i) {
        if (i >= 0) {
            return i == 0 ? w31.a : rb4Var instanceof n11 ? ((n11) rb4Var).a(i) : new ur4(rb4Var, i);
        }
        k64.a(ru3.k(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static List g0(rb4 rb4Var) {
        rb4Var.getClass();
        Iterator it = rb4Var.iterator();
        if (!it.hasNext()) {
            return s31.o;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return w70.Q(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
