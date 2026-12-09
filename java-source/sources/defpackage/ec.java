package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ec {
    public static final y57 a = new y57((byte) 13);

    public static final int a(int i, List list) {
        int i2;
        int i3 = ((hm3) v70.C0(list)).c;
        if (i > ((hm3) v70.C0(list)).c) {
            i72.a("Index " + i + " should be less or equal than last line's end " + i3);
        }
        int size = list.size() - 1;
        int i4 = 0;
        while (true) {
            if (i4 > size) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + size) >>> 1;
            hm3 hm3Var = (hm3) list.get(i2);
            char c = hm3Var.b > i ? (char) 1 : hm3Var.c <= i ? (char) 65535 : (char) 0;
            if (c >= 0) {
                if (c <= 0) {
                    break;
                }
                size = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 >= 0 && i2 < list.size()) {
            return i2;
        }
        int size2 = list.size();
        String a2 = at2.a(list, null, new ku2((byte) 25), 31);
        StringBuilder s = ru3.s("Found paragraph index ", i2, " should be in range [0, ", size2, ").\nDebug info: index=");
        s.append(i);
        s.append(", paragraphs=[");
        s.append(a2);
        s.append("]");
        i72.a(s.toString());
        return i2;
    }

    public static final int b(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            hm3 hm3Var = (hm3) list.get(i3);
            char c = hm3Var.d > i ? (char) 1 : hm3Var.e <= i ? (char) 65535 : (char) 0;
            if (c < 0) {
                i2 = i3 + 1;
            } else {
                if (c <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int c(ArrayList arrayList, float f) {
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= ((hm3) v70.C0(arrayList)).g) {
            return arrayList.size() - 1;
        }
        int size = arrayList.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            hm3 hm3Var = (hm3) arrayList.get(i2);
            char c = hm3Var.f > f ? (char) 1 : hm3Var.g <= f ? (char) 65535 : (char) 0;
            if (c < 0) {
                i = i2 + 1;
            } else {
                if (c <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final void d(ArrayList arrayList, long j, bg1 bg1Var) {
        int size = arrayList.size();
        for (int a2 = a(aw4.f(j), arrayList); a2 < size; a2++) {
            hm3 hm3Var = (hm3) arrayList.get(a2);
            if (hm3Var.b >= aw4.e(j)) {
                return;
            }
            if (hm3Var.b != hm3Var.c) {
                bg1Var.k(hm3Var);
            }
        }
    }

    public static final void e(y75 y75Var, gl2 gl2Var) {
        long U = gl2Var.T.c.U(0L);
        int round = Math.round(Float.intBitsToFloat((int) (U >> 32)));
        int round2 = Math.round(Float.intBitsToFloat((int) (U & 4294967295L)));
        y75Var.layout(round, round2, y75Var.getMeasuredWidth() + round, y75Var.getMeasuredHeight() + round2);
    }
}
