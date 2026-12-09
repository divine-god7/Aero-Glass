package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mh3 extends ci3 {
    public static final mh3 c = new mh3(1, 0, 2);

    @Override // defpackage.ci3
    public final void a(r70 r70Var, xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        int[] iArr;
        dh1 dh1Var;
        int c2;
        int b = r70Var.b(0);
        if (fi4Var.n != 0) {
            cc0.a("Cannot move a group while inserting");
        }
        if (b < 0) {
            cc0.a("Parameter offset is out of bounds");
        }
        if (b == 0) {
            return;
        }
        int i = fi4Var.t;
        int i2 = fi4Var.v;
        int i3 = fi4Var.u;
        int i4 = i;
        while (true) {
            iArr = fi4Var.b;
            if (b <= 0) {
                break;
            }
            i4 += iArr[(fi4Var.q(i4) * 5) + 3];
            if (i4 > i3) {
                cc0.a("Parameter offset is out of bounds");
            }
            b--;
        }
        int i5 = iArr[(fi4Var.q(i4) * 5) + 3];
        int f = fi4Var.f(fi4Var.b, fi4Var.q(fi4Var.t));
        int f2 = fi4Var.f(fi4Var.b, fi4Var.q(i4));
        int i6 = i4 + i5;
        int f3 = fi4Var.f(fi4Var.b, fi4Var.q(i6));
        int i7 = f3 - f2;
        fi4Var.w(i7, Math.max(fi4Var.t - 1, 0));
        fi4Var.v(i5);
        int[] iArr2 = fi4Var.b;
        int q = fi4Var.q(i6) * 5;
        aq.n0(iArr2, iArr2, fi4Var.q(i) * 5, q, (i5 * 5) + q);
        if (i7 > 0) {
            Object[] objArr = fi4Var.c;
            int g = fi4Var.g(f2 + i7);
            System.arraycopy(objArr, g, objArr, f, fi4Var.g(f3 + i7) - g);
        }
        int i8 = f2 + i7;
        int i9 = i8 - f;
        int i10 = fi4Var.k;
        int i11 = fi4Var.l;
        int length = fi4Var.c.length;
        int i12 = fi4Var.m;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int q2 = fi4Var.q(i14);
            int i15 = i9;
            int[] iArr3 = iArr2;
            iArr3[(q2 * 5) + 4] = fi4.h(fi4.h(fi4Var.f(iArr2, q2) - i15, i12 < q2 ? 0 : i10, i11, length), fi4Var.k, fi4Var.l, fi4Var.c.length);
            i14++;
            i9 = i15;
            iArr2 = iArr3;
            i10 = i10;
        }
        int i16 = i6 + i5;
        int o = fi4Var.o();
        int b2 = ei4.b(fi4Var.d, i6, o);
        ArrayList arrayList = new ArrayList();
        if (b2 >= 0) {
            while (b2 < fi4Var.d.size() && (c2 = fi4Var.c((dh1Var = (dh1) fi4Var.d.get(b2)))) >= i6 && c2 < i16) {
                arrayList.add(dh1Var);
            }
        }
        int i17 = i - i6;
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            dh1 dh1Var2 = (dh1) arrayList.get(i18);
            int c3 = fi4Var.c(dh1Var2) + i17;
            if (c3 >= fi4Var.g) {
                dh1Var2.a = -(o - c3);
            } else {
                dh1Var2.a = c3;
            }
            fi4Var.d.add(ei4.b(fi4Var.d, c3, o), dh1Var2);
        }
        if (fi4Var.J(i6, i5)) {
            cc0.a("Unexpectedly removed anchors");
        }
        fi4Var.l(i2, fi4Var.u, i);
        if (i7 > 0) {
            fi4Var.K(i8, i7, i6 - 1);
        }
    }
}
