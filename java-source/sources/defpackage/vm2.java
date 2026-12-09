package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vm2 {
    public final gm2 a;
    public final ArrayList b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final ArrayList g;
    public List h;
    public int i;

    public vm2(gm2 gm2Var) {
        this.a = gm2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new tm2(0, 0));
        this.b = arrayList;
        this.f = -1;
        this.g = new ArrayList();
        this.h = s31.o;
    }

    public final int a() {
        return ((int) Math.sqrt((d() * 1.0d) / this.i)) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
    
        if (r9 < r7) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.v90 b(int r13) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm2.b(int):v90");
    }

    public final int c(int i) {
        int i2;
        if (d() <= 0) {
            return 0;
        }
        if (i >= d()) {
            k72.a("ItemIndex > total count");
        }
        if (!this.a.l) {
            return i / this.i;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        w70.a0(arrayList.size(), size);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + i3) >>> 1;
            int i5 = ((tm2) arrayList.get(i2)).a - i;
            if (i5 >= 0) {
                if (i5 <= 0) {
                    break;
                }
                i3 = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 < 0) {
            i2 = (-i2) - 2;
        }
        int a = a() * i2;
        int i6 = ((tm2) arrayList.get(i2)).a;
        if (i6 > i) {
            k72.a("currentItemIndex > itemIndex");
        }
        int i7 = 0;
        while (i6 < i) {
            int i8 = i6 + 1;
            int e = e(i6);
            i7 += e;
            int i9 = this.i;
            if (i7 >= i9) {
                if (i7 == i9) {
                    a++;
                    i7 = 0;
                } else {
                    a++;
                    i7 = e;
                }
            }
            if (a % a() == 0 && a / a() >= arrayList.size()) {
                arrayList.add(new tm2(i8 - (i7 > 0 ? 1 : 0), 0));
            }
            i6 = i8;
        }
        return e(i) + i7 > this.i ? a + 1 : a;
    }

    public final int d() {
        return this.a.k.a;
    }

    public final int e(int i) {
        um2.b = this.i;
        n92 b = this.a.k.b(i);
        int i2 = i - b.a;
        return (int) ((bu1) ((em2) b.c).b.f(um2.a, Integer.valueOf(i2))).a;
    }
}
