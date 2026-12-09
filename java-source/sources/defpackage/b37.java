package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class b37 {
    public static final List a(y57 y57Var, int i, int i2, ArrayList arrayList, r73 r73Var, int i3, int i4, int i5, bg1 bg1Var) {
        int i6;
        r73 r73Var2;
        int i7;
        int c;
        Object obj;
        if (y57Var == null || arrayList.isEmpty() || (i6 = r73Var.b) == 0) {
            return s31.o;
        }
        int i8 = -1;
        if (i2 - i < 0 || i6 == 0) {
            r73Var2 = p82.a;
        } else {
            w82 g0 = b33.g0(0, i6);
            int i9 = g0.o;
            int i10 = g0.p;
            int i11 = -1;
            if (i9 <= i10) {
                while (r73Var.b(i9) <= i) {
                    i11 = r73Var.b(i9);
                    if (i9 == i10) {
                        break;
                    }
                    i9++;
                }
            }
            if (i11 == -1) {
                r73Var2 = p82.a;
            } else {
                r73 r73Var3 = p82.a;
                r73Var2 = new r73(1);
                r73Var2.a(i11);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj2 = arrayList.get(i12);
            int index = ((tn2) obj2).getIndex();
            int[] iArr = r73Var.a;
            int i13 = r73Var.b;
            int i14 = 0;
            while (true) {
                if (i14 >= i13) {
                    break;
                }
                if (iArr[i14] == index) {
                    arrayList3.add(obj2);
                    break;
                }
                i14++;
            }
        }
        int[] iArr2 = r73Var2.a;
        int i15 = r73Var2.b;
        int i16 = 0;
        while (i16 < i15) {
            int i17 = iArr2[i16];
            int size2 = arrayList.size();
            int i18 = 0;
            int i19 = 0;
            while (true) {
                if (i19 >= size2) {
                    i18 = i8;
                    break;
                }
                Object obj3 = arrayList.get(i19);
                i19++;
                if (((tn2) obj3).getIndex() == i17) {
                    break;
                }
                i18++;
            }
            tn2 tn2Var = i18 == i8 ? (tn2) bg1Var.k(Integer.valueOf(i17)) : (tn2) arrayList.remove(i18);
            int h = tn2Var.h() + tn2Var.e();
            if (i18 == i8) {
                i7 = h;
                c = Integer.MIN_VALUE;
            } else {
                i7 = h;
                c = (int) (tn2Var.c(0) & 4294967295L);
            }
            int size3 = arrayList3.size();
            int i20 = 0;
            while (true) {
                if (i20 >= size3) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i20);
                if (((tn2) obj).getIndex() != i17) {
                    break;
                }
                i20++;
            }
            tn2 tn2Var2 = (tn2) obj;
            int c2 = tn2Var2 != null ? (int) (tn2Var2.c(0) & 4294967295L) : Integer.MIN_VALUE;
            int max = c == Integer.MIN_VALUE ? -i3 : Math.max(-i3, c);
            if (c2 != Integer.MIN_VALUE) {
                max = Math.min(max, c2 - i7);
            }
            tn2Var.f();
            tn2Var.b(max, i4, i5);
            arrayList2.add(tn2Var);
            i16++;
            i8 = -1;
        }
        return arrayList2;
    }
}
