package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m50 implements Iterable, uc2 {
    public final char o;
    public final char p;

    static {
        new m50((char) 1, (char) 0);
    }

    public m50(char c, char c2) {
        this.o = c;
        this.p = (char) x92.C(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m50)) {
            return false;
        }
        if (isEmpty() && ((m50) obj).isEmpty()) {
            return true;
        }
        m50 m50Var = (m50) obj;
        return this.o == m50Var.o && this.p == m50Var.p;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.o * 31) + this.p;
    }

    public final boolean isEmpty() {
        return this.o > this.p;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new l50(this.o, this.p);
    }

    public final String toString() {
        return this.o + ".." + this.p;
    }
}
