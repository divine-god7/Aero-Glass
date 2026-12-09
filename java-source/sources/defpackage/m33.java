package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m33 {
    public final int a;
    public final List b;
    public final long c;
    public final Object d;
    public final fy e;
    public final gy f;
    public final pk2 g;
    public final boolean h;
    public final int i;
    public final int[] j;
    public int k;
    public int l;

    public m33(int i, int i2, List list, long j, Object obj, li3 li3Var, fy fyVar, gy gyVar, pk2 pk2Var) {
        this.a = i;
        this.b = list;
        this.c = j;
        this.d = obj;
        this.e = fyVar;
        this.f = gyVar;
        this.g = pk2Var;
        this.h = li3Var == li3.o;
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            ar3 ar3Var = (ar3) list.get(i4);
            i3 = Math.max(i3, !this.h ? ar3Var.p : ar3Var.o);
        }
        this.i = i3;
        this.j = new int[this.b.size() * 2];
        this.l = Integer.MIN_VALUE;
    }

    public final void a(int i) {
        this.k += i;
        int[] iArr = this.j;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            boolean z = this.h;
            if ((z && i2 % 2 == 1) || (!z && i2 % 2 == 0)) {
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    public final void b(int i, int i2, int i3) {
        int i4;
        this.k = i;
        boolean z = this.h;
        this.l = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            ar3 ar3Var = (ar3) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.j;
            if (z) {
                fy fyVar = this.e;
                if (fyVar == null) {
                    throw ru3.A("null horizontalAlignment");
                }
                iArr[i6] = fyVar.a(ar3Var.o, i2, this.g);
                iArr[i6 + 1] = i;
                i4 = ar3Var.p;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                gy gyVar = this.f;
                if (gyVar == null) {
                    throw ru3.A("null verticalAlignment");
                }
                iArr[i7] = gyVar.a(ar3Var.p, i3);
                i4 = ar3Var.o;
            }
            i += i4;
        }
    }
}
