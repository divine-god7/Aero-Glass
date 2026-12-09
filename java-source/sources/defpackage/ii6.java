package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ii6 {
    public static int A(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof es5)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += ge.d((intValue >> 31) ^ (intValue + intValue), 9, 352) >>> 6;
                i++;
            }
            return i2;
        }
        es5 es5Var = (es5) list;
        int i3 = 0;
        while (i < size) {
            int e = es5Var.e(i);
            i3 += ge.d((e >> 31) ^ (e + e), 9, 352) >>> 6;
            i++;
        }
        return i3;
    }

    public static int B(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((ge.d(i << 3, 9, 352) >>> 6) + 4) * size;
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((ge.d(i << 3, 9, 352) >>> 6) + 8) * size;
    }

    public static int D(int i, br5 br5Var, jt5 jt5Var) {
        int numberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6;
        return numberOfLeadingZeros + numberOfLeadingZeros + br5Var.c(jt5Var);
    }

    public static boolean E(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final rg a(bv4 bv4Var) {
        rg rgVar = bv4Var.a;
        long j = bv4Var.b;
        rgVar.getClass();
        return rgVar.subSequence(aw4.f(j), aw4.e(j));
    }

    public static final rg b(bv4 bv4Var, int i) {
        rg rgVar = bv4Var.a;
        rg rgVar2 = bv4Var.a;
        long j = bv4Var.b;
        int e = aw4.e(j);
        int e2 = aw4.e(j);
        int i2 = e2 + i;
        if (((i ^ i2) & (e2 ^ i2)) < 0) {
            i2 = rgVar2.p.length();
        }
        return rgVar.subSequence(e, Math.min(i2, rgVar2.p.length()));
    }

    public static final rg c(bv4 bv4Var, int i) {
        rg rgVar = bv4Var.a;
        long j = bv4Var.b;
        int f = aw4.f(j);
        int i2 = f - i;
        if (((f ^ i2) & (i ^ f)) < 0) {
            i2 = 0;
        }
        return rgVar.subSequence(Math.max(0, i2), aw4.f(j));
    }

    public static void d(Object obj, Object obj2) {
        ds5 ds5Var = (ds5) obj;
        ot5 ot5Var = ds5Var.zzc;
        ot5 ot5Var2 = ((ds5) obj2).zzc;
        ot5 ot5Var3 = ot5.f;
        if (!ot5Var3.equals(ot5Var2)) {
            if (ot5Var3.equals(ot5Var)) {
                int i = ot5Var.a + ot5Var2.a;
                int[] copyOf = Arrays.copyOf(ot5Var.b, i);
                System.arraycopy(ot5Var2.b, 0, copyOf, ot5Var.a, ot5Var2.a);
                Object[] copyOf2 = Arrays.copyOf(ot5Var.c, i);
                System.arraycopy(ot5Var2.c, 0, copyOf2, ot5Var.a, ot5Var2.a);
                ot5Var = new ot5(i, copyOf, copyOf2, true);
            } else {
                ot5Var.getClass();
                if (!ot5Var2.equals(ot5Var3)) {
                    if (!ot5Var.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = ot5Var.a + ot5Var2.a;
                    ot5Var.e(i2);
                    System.arraycopy(ot5Var2.b, 0, ot5Var.b, ot5Var.a, ot5Var2.a);
                    System.arraycopy(ot5Var2.c, 0, ot5Var.c, ot5Var.a, ot5Var2.a);
                    ot5Var.a = i2;
                }
            }
        }
        ds5Var.zzc = ot5Var;
    }

    public static Object e(Object obj, int i, os5 os5Var, wq5 wq5Var, Object obj2) {
        if (wq5Var == null) {
            return obj2;
        }
        if (os5Var == null) {
            Iterator it = os5Var.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!wq5Var.a(intValue)) {
                    obj2 = f(i, intValue, obj, obj2);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = os5Var.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) os5Var.get(i3);
            int intValue2 = num.intValue();
            if (wq5Var.a(intValue2)) {
                if (i3 != i2) {
                    os5Var.set(i2, num);
                }
                i2++;
            } else {
                obj2 = f(i, intValue2, obj, obj2);
            }
        }
        if (i2 != size) {
            os5Var.subList(i2, size).clear();
        }
        return obj2;
    }

    public static Object f(int i, int i2, Object obj, Object obj2) {
        if (obj2 == null) {
            obj2 = y57.z(obj);
        }
        ((ot5) obj2).d(i << 3, Long.valueOf(i2));
        return obj2;
    }

    public static void g(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        if (list instanceof vr5) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ur5Var.C(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ur5Var.M(i3);
        while (i2 < list.size()) {
            ur5Var.P(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void h(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        if (list instanceof zr5) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ur5Var.z(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ur5Var.M(i3);
        while (i2 < list.size()) {
            ur5Var.N(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void i(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof us5)) {
            if (!z) {
                while (i2 < list.size()) {
                    ur5Var.A(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i4)).longValue()) * 9)) >>> 6;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                ur5Var.O(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        us5 us5Var = (us5) list;
        if (!z) {
            while (i2 < us5Var.q) {
                ur5Var.A(i, us5Var.d(i2));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < us5Var.q; i6++) {
            i5 += (640 - (Long.numberOfLeadingZeros(us5Var.d(i6)) * 9)) >>> 6;
        }
        ur5Var.M(i5);
        while (i2 < us5Var.q) {
            ur5Var.O(us5Var.d(i2));
            i2++;
        }
    }

    public static void j(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof us5)) {
            if (!z) {
                while (i2 < list.size()) {
                    ur5Var.A(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i4)).longValue()) * 9)) >>> 6;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                ur5Var.O(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        us5 us5Var = (us5) list;
        if (!z) {
            while (i2 < us5Var.q) {
                ur5Var.A(i, us5Var.d(i2));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < us5Var.q; i6++) {
            i5 += (640 - (Long.numberOfLeadingZeros(us5Var.d(i6)) * 9)) >>> 6;
        }
        ur5Var.M(i5);
        while (i2 < us5Var.q) {
            ur5Var.O(us5Var.d(i2));
            i2++;
        }
    }

    public static void k(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof us5)) {
            if (!z) {
                while (i2 < list.size()) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    ur5Var.A(i, (longValue >> 63) ^ (longValue + longValue));
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long longValue2 = ((Long) list.get(i4)).longValue();
                i3 += (640 - (Long.numberOfLeadingZeros((longValue2 >> 63) ^ (longValue2 + longValue2)) * 9)) >>> 6;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                ur5Var.O((longValue3 >> 63) ^ (longValue3 + longValue3));
                i2++;
            }
            return;
        }
        us5 us5Var = (us5) list;
        if (!z) {
            while (i2 < us5Var.q) {
                long d = us5Var.d(i2);
                ur5Var.A(i, (d >> 63) ^ (d + d));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < us5Var.q; i6++) {
            long d2 = us5Var.d(i6);
            i5 += (640 - (Long.numberOfLeadingZeros((d2 >> 63) ^ (d2 + d2)) * 9)) >>> 6;
        }
        ur5Var.M(i5);
        while (i2 < us5Var.q) {
            long d3 = us5Var.d(i2);
            ur5Var.O((d3 >> 63) ^ (d3 + d3));
            i2++;
        }
    }

    public static void l(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof us5)) {
            if (!z) {
                while (i2 < list.size()) {
                    ur5Var.C(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                ur5Var.P(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        us5 us5Var = (us5) list;
        if (!z) {
            while (i2 < us5Var.q) {
                ur5Var.C(i, us5Var.d(i2));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < us5Var.q; i6++) {
            us5Var.d(i6);
            i5 += 8;
        }
        ur5Var.M(i5);
        while (i2 < us5Var.q) {
            ur5Var.P(us5Var.d(i2));
            i2++;
        }
    }

    public static void m(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof us5)) {
            if (!z) {
                while (i2 < list.size()) {
                    ur5Var.C(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                ur5Var.P(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        us5 us5Var = (us5) list;
        if (!z) {
            while (i2 < us5Var.q) {
                ur5Var.C(i, us5Var.d(i2));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < us5Var.q; i6++) {
            us5Var.d(i6);
            i5 += 8;
        }
        ur5Var.M(i5);
        while (i2 < us5Var.q) {
            ur5Var.P(us5Var.d(i2));
            i2++;
        }
    }

    public static void n(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof es5)) {
            if (!z) {
                while (i2 < list.size()) {
                    ur5Var.t(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i4)).intValue()) * 9)) >>> 6;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                ur5Var.L(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        es5 es5Var = (es5) list;
        if (!z) {
            while (i2 < es5Var.q) {
                ur5Var.t(i, es5Var.e(i2));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < es5Var.q; i6++) {
            i5 += (640 - (Long.numberOfLeadingZeros(es5Var.e(i6)) * 9)) >>> 6;
        }
        ur5Var.M(i5);
        while (i2 < es5Var.q) {
            ur5Var.L(es5Var.e(i2));
            i2++;
        }
    }

    public static void o(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof es5)) {
            if (!z) {
                while (i2 < list.size()) {
                    ur5Var.v(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i4)).intValue()) * 9)) >>> 6;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                ur5Var.M(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        es5 es5Var = (es5) list;
        if (!z) {
            while (i2 < es5Var.q) {
                ur5Var.v(i, es5Var.e(i2));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < es5Var.q; i6++) {
            i5 += (352 - (Integer.numberOfLeadingZeros(es5Var.e(i6)) * 9)) >>> 6;
        }
        ur5Var.M(i5);
        while (i2 < es5Var.q) {
            ur5Var.M(es5Var.e(i2));
            i2++;
        }
    }

    public static void p(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof es5)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    ur5Var.v(i, (intValue >> 31) ^ (intValue + intValue));
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += ge.d((intValue2 >> 31) ^ (intValue2 + intValue2), 9, 352) >>> 6;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                ur5Var.M((intValue3 >> 31) ^ (intValue3 + intValue3));
                i2++;
            }
            return;
        }
        es5 es5Var = (es5) list;
        if (!z) {
            while (i2 < es5Var.q) {
                int e = es5Var.e(i2);
                ur5Var.v(i, (e >> 31) ^ (e + e));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < es5Var.q; i6++) {
            int e2 = es5Var.e(i6);
            i5 += ge.d((e2 >> 31) ^ (e2 + e2), 9, 352) >>> 6;
        }
        ur5Var.M(i5);
        while (i2 < es5Var.q) {
            int e3 = es5Var.e(i2);
            ur5Var.M((e3 >> 31) ^ (e3 + e3));
            i2++;
        }
    }

    public static void q(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof es5)) {
            if (!z) {
                while (i2 < list.size()) {
                    ur5Var.z(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                ur5Var.N(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        es5 es5Var = (es5) list;
        if (!z) {
            while (i2 < es5Var.q) {
                ur5Var.z(i, es5Var.e(i2));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < es5Var.q; i6++) {
            es5Var.e(i6);
            i5 += 4;
        }
        ur5Var.M(i5);
        while (i2 < es5Var.q) {
            ur5Var.N(es5Var.e(i2));
            i2++;
        }
    }

    public static void r(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof es5)) {
            if (!z) {
                while (i2 < list.size()) {
                    ur5Var.z(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                ur5Var.N(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        es5 es5Var = (es5) list;
        if (!z) {
            while (i2 < es5Var.q) {
                ur5Var.z(i, es5Var.e(i2));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < es5Var.q; i6++) {
            es5Var.e(i6);
            i5 += 4;
        }
        ur5Var.M(i5);
        while (i2 < es5Var.q) {
            ur5Var.N(es5Var.e(i2));
            i2++;
        }
    }

    public static void s(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 0;
        if (!(list instanceof es5)) {
            if (!z) {
                while (i2 < list.size()) {
                    ur5Var.t(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ur5Var.p(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i4)).intValue()) * 9)) >>> 6;
            }
            ur5Var.M(i3);
            while (i2 < list.size()) {
                ur5Var.L(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        es5 es5Var = (es5) list;
        if (!z) {
            while (i2 < es5Var.q) {
                ur5Var.t(i, es5Var.e(i2));
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < es5Var.q; i6++) {
            i5 += (640 - (Long.numberOfLeadingZeros(es5Var.e(i6)) * 9)) >>> 6;
        }
        ur5Var.M(i5);
        while (i2 < es5Var.q) {
            ur5Var.L(es5Var.e(i2));
            i2++;
        }
    }

    public static void t(int i, List list, k44 k44Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ur5 ur5Var = (ur5) k44Var.o;
        if (list instanceof er5) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ur5Var.D(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        ur5Var.p(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        ur5Var.M(i3);
        while (i2 < list.size()) {
            ur5Var.K(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static int u(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof us5)) {
            int i2 = 0;
            while (i < size) {
                i2 += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
                i++;
            }
            return i2;
        }
        us5 us5Var = (us5) list;
        int i3 = 0;
        while (i < size) {
            i3 += (640 - (Long.numberOfLeadingZeros(us5Var.d(i)) * 9)) >>> 6;
            i++;
        }
        return i3;
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof us5)) {
            int i2 = 0;
            while (i < size) {
                i2 += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
                i++;
            }
            return i2;
        }
        us5 us5Var = (us5) list;
        int i3 = 0;
        while (i < size) {
            i3 += (640 - (Long.numberOfLeadingZeros(us5Var.d(i)) * 9)) >>> 6;
            i++;
        }
        return i3;
    }

    public static int w(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof us5)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += (640 - (Long.numberOfLeadingZeros((longValue >> 63) ^ (longValue + longValue)) * 9)) >>> 6;
                i++;
            }
            return i2;
        }
        us5 us5Var = (us5) list;
        int i3 = 0;
        while (i < size) {
            long d = us5Var.d(i);
            i3 += (640 - (Long.numberOfLeadingZeros((d >> 63) ^ (d + d)) * 9)) >>> 6;
            i++;
        }
        return i3;
    }

    public static int x(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof es5)) {
            int i2 = 0;
            while (i < size) {
                i2 += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return i2;
        }
        es5 es5Var = (es5) list;
        int i3 = 0;
        while (i < size) {
            i3 += (640 - (Long.numberOfLeadingZeros(es5Var.e(i)) * 9)) >>> 6;
            i++;
        }
        return i3;
    }

    public static int y(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof es5)) {
            int i2 = 0;
            while (i < size) {
                i2 += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return i2;
        }
        es5 es5Var = (es5) list;
        int i3 = 0;
        while (i < size) {
            i3 += (640 - (Long.numberOfLeadingZeros(es5Var.e(i)) * 9)) >>> 6;
            i++;
        }
        return i3;
    }

    public static int z(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof es5)) {
            int i2 = 0;
            while (i < size) {
                i2 += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return i2;
        }
        es5 es5Var = (es5) list;
        int i3 = 0;
        while (i < size) {
            i3 += (352 - (Integer.numberOfLeadingZeros(es5Var.e(i)) * 9)) >>> 6;
            i++;
        }
        return i3;
    }
}
