package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fp5 extends lp5 {
    public final fp6 b;
    public final fp6 c;
    public final int[] d;
    public final int e;

    public fp5(fp6 fp6Var, fp6 fp6Var2) {
        this.b = fp6Var;
        this.c = fp6Var2;
        int b = fp6Var2.b();
        if (!(b <= 28)) {
            kp.q("metadata size too large");
            throw null;
        }
        int[] iArr = new int[b];
        this.d = iArr;
        long j = 0;
        int i = 0;
        int i2 = 0;
        while (i < b) {
            fo5 d = d(i);
            long j2 = d.e | j;
            if (j2 == j) {
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        i3 = -1;
                        break;
                    } else if (d.equals(d(iArr[i3] & 31))) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 != -1) {
                    iArr[i3] = d.c ? iArr[i3] | (1 << (i + 4)) : i;
                    i++;
                    j = j2;
                }
            }
            iArr[i2] = i;
            i2++;
            i++;
            j = j2;
        }
        this.e = i2;
    }

    @Override // defpackage.lp5
    public final void a(bp5 bp5Var, wo5 wo5Var) {
        for (int i = 0; i < this.e; i++) {
            int i2 = this.d[i];
            fo5 d = d(i2 & 31);
            if (d.c) {
                bp5Var.b(d, new ep5(this, d, i2), wo5Var);
            } else {
                fp6 fp6Var = this.b;
                int b = fp6Var.b();
                if (i2 >= b) {
                    fp6Var = this.c;
                    i2 -= b;
                }
                bp5Var.a(d, d.b.cast(fp6Var.d(i2)), wo5Var);
            }
        }
    }

    @Override // defpackage.lp5
    public final int b() {
        return this.e;
    }

    @Override // defpackage.lp5
    public final Set c() {
        return new sp(this, (byte) 2);
    }

    public final fo5 d(int i) {
        fp6 fp6Var = this.b;
        int b = fp6Var.b();
        return i >= b ? this.c.c(i - b) : fp6Var.c(i);
    }
}
