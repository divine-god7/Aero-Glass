package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hz6 implements Comparable {
    public final long o;
    public final String p;
    public final int q;
    public final long r;
    public final Object s;
    public final RuntimeException t;

    public hz6(long j, String str, int i, long j2, Object obj) {
        uy5.b(((j > 0L ? 1 : (j == 0L ? 0 : -1)) == 0) == (str != null));
        this.o = j;
        this.p = str;
        this.q = i;
        this.r = j2;
        this.s = obj;
        if (i != 5) {
            this.t = null;
            return;
        }
        if (obj == null) {
            this.t = new NullPointerException("Null stringOrBytes");
        } else if ((obj instanceof byte[]) || (obj instanceof ir5)) {
            this.t = null;
        } else {
            this.t = new RuntimeException("Wrong stringOrBytes type: ".concat(String.valueOf(obj.getClass())));
        }
    }

    public final Object a() {
        int i = this.q;
        if (i == 0) {
            return Boolean.FALSE;
        }
        if (i == 1) {
            return Boolean.TRUE;
        }
        long j = this.r;
        if (i == 2) {
            return Long.valueOf(j);
        }
        if (i == 3) {
            return Double.valueOf(Double.longBitsToDouble(j));
        }
        Object obj = this.s;
        if (i == 4) {
            obj.getClass();
            return obj;
        }
        if (i != 5) {
            throw new AssertionError("Impossible, this was validated when parsed or created");
        }
        obj.getClass();
        try {
            return obj instanceof byte[] ? (byte[]) obj : ((ir5) obj).p();
        } catch (Throwable th) {
            RuntimeException runtimeException = this.t;
            if (runtimeException != null) {
                th.addSuppressed(runtimeException);
            }
            throw th;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        hz6 hz6Var = (hz6) obj;
        long j = hz6Var.o;
        long j2 = this.o;
        int compare = Long.compare(j2, j);
        if (compare != 0) {
            return compare;
        }
        if (j2 != 0) {
            return 0;
        }
        String str = this.p;
        str.getClass();
        String str2 = hz6Var.p;
        str2.getClass();
        return str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz6)) {
            return false;
        }
        hz6 hz6Var = (hz6) obj;
        return this.o == hz6Var.o && Objects.equals(this.p, hz6Var.p);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.o), this.p);
    }

    public final String toString() {
        String str = this.p;
        if (str == null) {
            str = Long.toString(this.o);
        }
        String valueOf = String.valueOf(a());
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + valueOf.length());
        sb.append(str);
        sb.append(':');
        sb.append(valueOf);
        return sb.toString();
    }
}
