package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mh1 {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final s73 e;
    public final gr4 f;

    public mh1(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
        if (i < 0) {
            cu3.a("Invalid start index");
        }
        this.d = new ArrayList();
        s73 s73Var = new s73();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            hd2 hd2Var = (hd2) this.a.get(i3);
            int i4 = hd2Var.c;
            int i5 = hd2Var.d;
            s73Var.i(i4, new gu1(i3, i2, i5));
            i2 += i5;
        }
        this.e = s73Var;
        this.f = new gr4(new lh1(this, (byte) 0));
    }

    public final boolean a(int i, int i2) {
        gu1 gu1Var;
        int i3;
        int i4;
        s73 s73Var = this.e;
        gu1 gu1Var2 = (gu1) s73Var.b(i);
        if (gu1Var2 == null) {
            return false;
        }
        int i5 = gu1Var2.b;
        int i6 = i2 - gu1Var2.c;
        gu1Var2.c = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = s73Var.c;
        long[] jArr = s73Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (gu1Var = (gu1) objArr[(i7 << 3) + i9]).b) >= i5 && gu1Var != gu1Var2 && (i4 = i3 + i6) >= 0) {
                        gu1Var.b = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
