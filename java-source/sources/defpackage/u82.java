package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class u82 implements Iterable, uc2 {
    public final int o;
    public final int p;
    public final int q;

    public u82(int i, int i2, int i3) {
        if (i3 == 0) {
            kp.q("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            kp.q("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.o = i;
        this.p = x92.C(i, i2, i3);
        this.q = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u82)) {
            return false;
        }
        if (isEmpty() && ((u82) obj).isEmpty()) {
            return true;
        }
        u82 u82Var = (u82) obj;
        return this.o == u82Var.o && this.p == u82Var.p && this.q == u82Var.q;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.o * 31) + this.p) * 31) + this.q;
    }

    public boolean isEmpty() {
        int i = this.p;
        int i2 = this.q;
        int i3 = this.o;
        return i2 > 0 ? i3 > i : i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new v82(this.o, this.p, this.q);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.p;
        int i2 = this.q;
        int i3 = this.o;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
