package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qk4 implements Cloneable {
    public /* synthetic */ int[] o;
    public /* synthetic */ Object[] p;
    public /* synthetic */ int q;

    public qk4(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.o = new int[i5];
        this.p = new Object[i5];
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final qk4 clone() {
        Object clone = super.clone();
        clone.getClass();
        qk4 qk4Var = (qk4) clone;
        qk4Var.o = (int[]) this.o.clone();
        qk4Var.p = (Object[]) this.p.clone();
        return qk4Var;
    }

    public final void b(int i, Object obj) {
        int m = w70.m(this.o, this.q, i);
        if (m >= 0) {
            this.p[m] = obj;
            return;
        }
        int i2 = ~m;
        int i3 = this.q;
        if (i2 < i3) {
            Object[] objArr = this.p;
            if (objArr[i2] == or4.g) {
                this.o[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.o.length) {
            int i4 = (i3 + 1) * 4;
            int i5 = 4;
            while (true) {
                if (i5 >= 32) {
                    break;
                }
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
                i5++;
            }
            int i7 = i4 / 4;
            this.o = Arrays.copyOf(this.o, i7);
            this.p = Arrays.copyOf(this.p, i7);
        }
        int i8 = this.q;
        if (i8 - i2 != 0) {
            int[] iArr = this.o;
            int i9 = i2 + 1;
            aq.n0(iArr, iArr, i9, i2, i8);
            Object[] objArr2 = this.p;
            aq.m0(i9, i2, this.q, objArr2, objArr2);
        }
        this.o[i2] = i;
        this.p[i2] = obj;
        this.q++;
    }

    public final Object c(int i) {
        Object[] objArr = this.p;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        int i = this.q;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.q;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.o[i3]);
            sb.append('=');
            Object c = c(i3);
            if (c != this) {
                sb.append(c);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
