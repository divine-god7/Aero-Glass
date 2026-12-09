package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m03 implements Cloneable {
    public /* synthetic */ boolean o;
    public /* synthetic */ long[] p;
    public /* synthetic */ Object[] q;
    public /* synthetic */ int r;

    public m03(int i) {
        if (i == 0) {
            this.p = w70.b;
            this.q = w70.c;
            return;
        }
        int i2 = i * 8;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 8;
        this.p = new long[i5];
        this.q = new Object[i5];
    }

    public final Object a(long j) {
        Object obj;
        int n = w70.n(this.p, this.r, j);
        if (n < 0 || (obj = this.q[n]) == z36.a) {
            return null;
        }
        return obj;
    }

    public final long b(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.r)) {
            u26.c("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.o) {
            long[] jArr = this.p;
            Object[] objArr = this.q;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != z36.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.o = false;
            this.r = i3;
        }
        return this.p[i];
    }

    public final void c(long j, Object obj) {
        int n = w70.n(this.p, this.r, j);
        if (n >= 0) {
            this.q[n] = obj;
            return;
        }
        int i = ~n;
        int i2 = this.r;
        Object obj2 = z36.a;
        if (i < i2) {
            Object[] objArr = this.q;
            if (objArr[i] == obj2) {
                this.p[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.o) {
            long[] jArr = this.p;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.q;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.o = false;
                this.r = i3;
                i = ~w70.n(this.p, i3, j);
            }
        }
        int i5 = this.r;
        if (i5 >= this.p.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            this.p = Arrays.copyOf(this.p, i9);
            this.q = Arrays.copyOf(this.q, i9);
        }
        int i10 = this.r;
        if (i10 - i != 0) {
            long[] jArr2 = this.p;
            int i11 = i + 1;
            aq.o0(jArr2, jArr2, i11, i, i10);
            Object[] objArr3 = this.q;
            aq.m0(i11, i, this.r, objArr3, objArr3);
        }
        this.p[i] = j;
        this.q[i] = obj;
        this.r++;
    }

    public final Object clone() {
        Object clone = super.clone();
        clone.getClass();
        m03 m03Var = (m03) clone;
        m03Var.p = (long[]) this.p.clone();
        m03Var.q = (Object[]) this.q.clone();
        return m03Var;
    }

    public final void d(long j) {
        int n = w70.n(this.p, this.r, j);
        if (n >= 0) {
            Object[] objArr = this.q;
            Object obj = objArr[n];
            Object obj2 = z36.a;
            if (obj != obj2) {
                objArr[n] = obj2;
                this.o = true;
            }
        }
    }

    public final int e() {
        if (this.o) {
            int i = this.r;
            long[] jArr = this.p;
            Object[] objArr = this.q;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != z36.a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.o = false;
            this.r = i2;
        }
        return this.r;
    }

    public final Object f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.r)) {
            u26.c("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.o) {
            long[] jArr = this.p;
            Object[] objArr = this.q;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != z36.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.o = false;
            this.r = i3;
        }
        return this.q[i];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.r * 28);
        sb.append('{');
        int i = this.r;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(b(i2));
            sb.append('=');
            Object f = f(i2);
            if (f != sb) {
                sb.append(f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ m03() {
        this(10);
    }
}
