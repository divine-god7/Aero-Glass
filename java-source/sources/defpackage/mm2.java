package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mm2 {
    public final q72 a;
    public final int b;
    public final int c;
    public final lm2 d;
    public final vm2 e;
    public final /* synthetic */ q72 f;

    public mm2(q72 q72Var, int i, int i2, lm2 lm2Var, vm2 vm2Var) {
        this.f = q72Var;
        this.a = q72Var;
        this.b = i;
        this.c = i2;
        this.d = lm2Var;
        this.e = vm2Var;
    }

    public final long a(int i, int i2) {
        int i3;
        q72 q72Var = this.a;
        int[] iArr = (int[]) q72Var.p;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = (int[]) q72Var.q;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 < 0) {
            j72.a("width must be >= 0");
        }
        return pd0.h(i3, i3, 0, Integer.MAX_VALUE);
    }

    public final rm2 b(int i) {
        v90 b = this.e.b(i);
        int i2 = b.b;
        int size = ((List) b.c).size();
        int i3 = 0;
        int i4 = (size == 0 || i2 + size == this.b) ? 0 : this.c;
        qm2[] qm2VarArr = new qm2[size];
        int i5 = 0;
        while (true) {
            List list = (List) b.c;
            if (i3 >= size) {
                return new rm2(i, qm2VarArr, this.f, list, i4);
            }
            int i6 = (int) ((bu1) list.get(i3)).a;
            qm2 S = this.d.S(i2 + i3, i5, i6, i4, a(i5, i6));
            i5 += i6;
            qm2VarArr[i3] = S;
            i3++;
        }
    }
}
