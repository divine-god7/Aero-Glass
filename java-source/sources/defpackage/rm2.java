package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rm2 {
    public final int a;
    public final qm2[] b;
    public final q72 c;
    public final List d;
    public final int e;
    public final int f;
    public final int g;

    public rm2(int i, qm2[] qm2VarArr, q72 q72Var, List list, int i2) {
        this.a = i;
        this.b = qm2VarArr;
        this.c = q72Var;
        this.d = list;
        this.e = i2;
        int i3 = 0;
        for (qm2 qm2Var : qm2VarArr) {
            i3 = Math.max(i3, qm2Var.k);
        }
        this.f = i3;
        int i4 = i3 + this.e;
        this.g = i4 >= 0 ? i4 : 0;
    }

    public final qm2[] a(int i, int i2, int i3) {
        qm2[] qm2VarArr = this.b;
        int length = qm2VarArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            qm2 qm2Var = qm2VarArr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((bu1) this.d.get(i5)).a;
            qm2Var.k(i, ((int[]) this.c.q)[i6], i2, i3, this.a, i6);
            i6 += i8;
            i4++;
            i5 = i7;
        }
        return qm2VarArr;
    }
}
