package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ot5 {
    public static final ot5 f = new ot5(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public ot5(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static ot5 a() {
        return new ot5(0, new int[8], new Object[8], true);
    }

    public final void b(k44 k44Var) {
        ur5 ur5Var = (ur5) k44Var.o;
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    ur5Var.A(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    ur5Var.C(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    ur5Var.F(i3, (ir5) obj);
                } else if (i4 == 3) {
                    ur5Var.p(i3, 3);
                    ((ot5) obj).b(k44Var);
                    ur5Var.p(i3, 4);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(new qs5());
                    }
                    ur5Var.z(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int c() {
        int numberOfLeadingZeros;
        int numberOfLeadingZeros2;
        int i;
        int i2 = this.d;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.a; i4++) {
            int i5 = this.b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 0) {
                if (i7 == 1) {
                    ((Long) this.c[i4]).getClass();
                    i = ((352 - (Integer.numberOfLeadingZeros(i6 << 3) * 9)) >>> 6) + 8;
                } else if (i7 == 2) {
                    int i8 = i6 << 3;
                    ir5 ir5Var = (ir5) this.c[i4];
                    int numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i8) * 9;
                    int d = ir5Var.d();
                    i = ((352 - numberOfLeadingZeros3) >>> 6) + (ge.d(d, 9, 352) >>> 6) + d;
                } else if (i7 == 3) {
                    int numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i6 << 3) * 9;
                    numberOfLeadingZeros2 = ((ot5) this.c[i4]).c();
                    int i9 = (352 - numberOfLeadingZeros4) >>> 6;
                    numberOfLeadingZeros = i9 + i9;
                } else {
                    if (i7 != 5) {
                        throw new IllegalStateException(new qs5());
                    }
                    ((Integer) this.c[i4]).getClass();
                    i = ((352 - (Integer.numberOfLeadingZeros(i6 << 3) * 9)) >>> 6) + 4;
                }
                i3 = i + i3;
            } else {
                long longValue = ((Long) this.c[i4]).longValue();
                numberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i6 << 3) * 9)) >>> 6;
                numberOfLeadingZeros2 = (640 - (Long.numberOfLeadingZeros(longValue) * 9)) >>> 6;
            }
            i = numberOfLeadingZeros + numberOfLeadingZeros2;
            i3 = i + i3;
        }
        this.d = i3;
        return i3;
    }

    public final void d(int i, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        e(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void e(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ot5)) {
            ot5 ot5Var = (ot5) obj;
            int i = this.a;
            if (i == ot5Var.a) {
                int[] iArr = this.b;
                int[] iArr2 = ot5Var.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        Object[] objArr = this.c;
                        Object[] objArr2 = ot5Var.c;
                        int i3 = this.a;
                        for (int i4 = 0; i4 < i3; i4++) {
                            if (objArr[i4].equals(objArr2[i4])) {
                            }
                        }
                        return true;
                    }
                    if (iArr[i2] != iArr2[i2]) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = ((i2 * 31) + i4) * 31;
        Object[] objArr = this.c;
        int i7 = this.a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
