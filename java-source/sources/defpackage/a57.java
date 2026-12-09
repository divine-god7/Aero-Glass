package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class a57 {
    public static final ArrayList a(q92 q92Var) {
        q92Var.getClass();
        gl2 N0 = ((u03) q92Var).N0();
        boolean b = b(N0);
        List o = N0.o();
        y83 y83Var = (y83) o;
        ArrayList arrayList = new ArrayList(y83Var.o.q);
        int size = o.size();
        for (int i = 0; i < size; i++) {
            gl2 gl2Var = (gl2) y83Var.get(i);
            arrayList.add(b ? gl2Var.l() : gl2Var.m());
        }
        return arrayList;
    }

    public static final boolean b(gl2 gl2Var) {
        int ordinal = gl2Var.U.d.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            g24.c();
                            return false;
                        }
                        gl2 u = gl2Var.u();
                        if (u != null) {
                            return b(u);
                        }
                        kp.q("no parent for idle node");
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
