package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class cj4 implements Iterable, uc2 {
    public static final cj4 s = new cj4(0, 0, 0, null);
    public final long o;
    public final long p;
    public final long q;
    public final long[] r;

    public cj4(long j, long j2, long j3, long[] jArr) {
        this.o = j;
        this.p = j2;
        this.q = j3;
        this.r = jArr;
    }

    public final cj4 b(cj4 cj4Var) {
        long[] jArr;
        cj4 cj4Var2 = this;
        cj4 cj4Var3 = s;
        if (cj4Var == cj4Var3) {
            return cj4Var2;
        }
        if (cj4Var2 == cj4Var3) {
            return cj4Var3;
        }
        long j = cj4Var.q;
        long j2 = cj4Var.q;
        long[] jArr2 = cj4Var.r;
        long j3 = cj4Var.p;
        long j4 = cj4Var.o;
        long j5 = cj4Var2.q;
        if (j == j5 && jArr2 == (jArr = cj4Var2.r)) {
            return new cj4(cj4Var2.o & (~j4), cj4Var2.p & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                cj4Var2 = cj4Var2.d(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    cj4Var2 = cj4Var2.d(i + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    cj4Var2 = cj4Var2.d(i2 + j2 + 64);
                }
            }
        }
        return cj4Var2;
    }

    public final cj4 d(long j) {
        long[] jArr;
        int k;
        long[] jArr2;
        long j2 = j - this.q;
        if (x92.q(j2, 0L) >= 0 && x92.q(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.p;
            if ((j4 & j3) != 0) {
                return new cj4(this.o, j4 & (~j3), this.q, this.r);
            }
        } else if (x92.q(j2, 64L) >= 0 && x92.q(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.o;
            if ((j6 & j5) != 0) {
                return new cj4(j6 & (~j5), this.p, this.q, this.r);
            }
        } else if (x92.q(j2, 0L) < 0 && (jArr = this.r) != null && (k = n63.k(jArr, j)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (k > 0) {
                    aq.o0(jArr, jArr3, 0, 0, k);
                }
                if (k < i) {
                    aq.o0(jArr, jArr3, k, k + 1, length);
                }
                jArr2 = jArr3;
            }
            return new cj4(this.o, this.p, this.q, jArr2);
        }
        return this;
    }

    public final boolean e(long j) {
        long[] jArr;
        long j2 = j - this.q;
        return (x92.q(j2, 0L) < 0 || x92.q(j2, 64L) >= 0) ? (x92.q(j2, 64L) < 0 || x92.q(j2, 128L) >= 0) ? x92.q(j2, 0L) <= 0 && (jArr = this.r) != null && n63.k(jArr, j) >= 0 : ((1 << (((int) j2) + (-64))) & this.o) != 0 : ((1 << ((int) j2)) & this.p) != 0;
    }

    public final cj4 f(cj4 cj4Var) {
        cj4 cj4Var2;
        long[] jArr;
        cj4 cj4Var3 = this;
        cj4 cj4Var4 = s;
        if (cj4Var == cj4Var4) {
            return cj4Var3;
        }
        if (cj4Var3 == cj4Var4) {
            return cj4Var;
        }
        long j = cj4Var.q;
        long j2 = cj4Var.q;
        long[] jArr2 = cj4Var.r;
        long j3 = cj4Var.p;
        long j4 = cj4Var.o;
        long j5 = cj4Var3.q;
        long j6 = cj4Var3.p;
        long j7 = cj4Var3.o;
        if (j == j5 && jArr2 == (jArr = cj4Var3.r)) {
            return new cj4(j7 | j4, j6 | j3, j5, jArr);
        }
        int i = 0;
        long[] jArr3 = cj4Var3.r;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    cj4Var3 = cj4Var3.h(j8);
                }
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        cj4Var3 = cj4Var3.h(i2 + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        cj4Var3 = cj4Var3.h(i + j2 + 64);
                    }
                    i++;
                }
            }
            return cj4Var3;
        }
        if (jArr3 != null) {
            cj4Var2 = cj4Var;
            for (long j9 : jArr3) {
                cj4Var2 = cj4Var2.h(j9);
            }
        } else {
            cj4Var2 = cj4Var;
        }
        long j10 = cj4Var3.q;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    cj4Var2 = cj4Var2.h(i3 + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    cj4Var2 = cj4Var2.h(i + j10 + 64);
                }
                i++;
            }
        }
        return cj4Var2;
    }

    public final cj4 h(long j) {
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        long j4;
        long j5 = this.q;
        long j6 = j - j5;
        long j7 = 0;
        int q = x92.q(j6, 0L);
        long j8 = this.p;
        if (q < 0 || x92.q(j6, 64L) >= 0) {
            int q2 = x92.q(j6, 64L);
            long j9 = this.o;
            int i2 = 64;
            if (q2 < 0 || x92.q(j6, 128L) >= 0) {
                int q3 = x92.q(j6, 128L);
                long[] jArr3 = this.r;
                if (q3 < 0) {
                    if (jArr3 == null) {
                        return new cj4(this.o, this.p, this.q, new long[]{j});
                    }
                    int k = n63.k(jArr3, j);
                    if (k < 0) {
                        int i3 = -(k + 1);
                        int length = jArr3.length;
                        long[] jArr4 = new long[length + 1];
                        aq.o0(jArr3, jArr4, 0, 0, i3);
                        aq.o0(jArr3, jArr4, i3 + 1, i3, length);
                        jArr4[i3] = j;
                        return new cj4(this.o, this.p, this.q, jArr4);
                    }
                } else if (!e(j)) {
                    long j10 = ((j + 1) / 64) * 64;
                    if (x92.q(j10, 0L) < 0) {
                        j10 = 9223372036854775680L;
                    }
                    long j11 = j9;
                    m04 m04Var = null;
                    while (true) {
                        if (x92.q(j5, j10) >= 0) {
                            j2 = j5;
                            j3 = j8;
                            break;
                        }
                        if (j8 != j7) {
                            if (m04Var == null) {
                                m04Var = new m04(jArr3);
                            }
                            int i4 = 0;
                            i = i2;
                            while (i4 < i) {
                                if ((j8 & (1 << i4)) != j7) {
                                    j4 = j7;
                                    ((x73) m04Var.p).a(i4 + j5);
                                } else {
                                    j4 = j7;
                                }
                                i4++;
                                j7 = j4;
                            }
                        } else {
                            i = i2;
                        }
                        long j12 = j7;
                        if (j11 == j12) {
                            j2 = j10;
                            j3 = j12;
                            break;
                        }
                        j5 += 64;
                        j7 = j12;
                        j8 = j11;
                        i2 = i;
                        j11 = j7;
                    }
                    if (m04Var != null) {
                        x73 x73Var = (x73) m04Var.p;
                        int i5 = x73Var.b;
                        if (i5 == 0) {
                            jArr2 = null;
                        } else {
                            long[] jArr5 = new long[i5];
                            long[] jArr6 = x73Var.a;
                            for (int i6 = 0; i6 < i5; i6++) {
                                jArr5[i6] = jArr6[i6];
                            }
                            jArr2 = jArr5;
                        }
                        if (jArr2 != null) {
                            jArr = jArr2;
                            return new cj4(j11, j3, j2, jArr).h(j);
                        }
                    }
                    jArr = jArr3;
                    return new cj4(j11, j3, j2, jArr).h(j);
                }
            } else {
                long j13 = 1 << (((int) j6) - 64);
                if ((j9 & j13) == 0) {
                    return new cj4(j9 | j13, this.p, this.q, this.r);
                }
            }
        } else {
            long j14 = 1 << ((int) j6);
            if ((j8 & j14) == 0) {
                return new cj4(this.o, j8 | j14, this.q, this.r);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new bq(new bj4(this, null), (byte) 2).iterator();
    }

    public final String toString() {
        String obj = super.toString();
        ArrayList arrayList = new ArrayList(w70.s(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj2 != null ? obj2 instanceof CharSequence : true) {
                sb.append((CharSequence) obj2);
            } else if (obj2 instanceof Character) {
                sb.append(((Character) obj2).charValue());
            } else {
                sb.append((CharSequence) obj2.toString());
            }
        }
        sb.append((CharSequence) "");
        return obj + " [" + sb.toString() + "]";
    }
}
