package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ib4 {
    public static final Comparator[] a;
    public static final nk3 b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new tm(new tm(i == 0 ? cd1.r : cd1.q, (byte) 11), (byte) 12);
            i++;
        }
        a = comparatorArr;
        b = new nk3((byte) 24);
    }

    public static final void a(ya4 ya4Var, ArrayList arrayList, w wVar, v6 v6Var, s73 s73Var) {
        List i;
        List i2;
        ta4 ta4Var = ya4Var.d;
        Object g = ta4Var.o.g(db4.m);
        if (g == null) {
            g = Boolean.FALSE;
        }
        boolean booleanValue = ((Boolean) g).booleanValue();
        if ((booleanValue || ((Boolean) v6Var.k(ya4Var)).booleanValue()) && ((Boolean) wVar.k(ya4Var)).booleanValue()) {
            arrayList.add(ya4Var);
        }
        if (booleanValue) {
            int i3 = ya4Var.f;
            i2 = ya4Var.i((r3 & 1) != 0 ? !ya4Var.b : false, (r3 & 2) == 0);
            s73Var.i(i3, b(ya4Var, wVar, v6Var, i2));
        } else {
            i = ya4Var.i((r3 & 1) != 0 ? !ya4Var.b : false, (r3 & 2) == 0);
            int size = i.size();
            for (int i4 = 0; i4 < size; i4++) {
                a((ya4) i.get(i4), arrayList, wVar, v6Var, s73Var);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f0 A[LOOP:1: B:11:0x0049->B:29:0x00f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f8 A[EDGE_INSN: B:30:0x00f8->B:31:0x00f8 BREAK  A[LOOP:1: B:11:0x0049->B:29:0x00f0], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.ArrayList b(defpackage.ya4 r17, defpackage.w r18, defpackage.v6 r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib4.b(ya4, w, v6, java.util.List):java.util.ArrayList");
    }
}
