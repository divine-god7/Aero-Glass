package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ls6 extends g1 implements Comparable {
    public static final Parcelable.Creator<ls6> CREATOR = new fw5((byte) 16);
    public final String o;
    public final long p;
    public final boolean q;
    public final double r;
    public final String s;
    public final byte[] t;
    public final int u;
    public final int v;
    public final int w;

    public ls6(String str, long j, boolean z, double d, String str2, byte[] bArr, int i, int i2, int i3) {
        this.o = str;
        this.p = j;
        this.q = z;
        this.r = d;
        this.s = str2;
        this.t = bArr;
        this.u = i;
        this.v = i2;
        this.w = i3;
    }

    public final void b(StringBuilder sb) {
        sb.append("Flag(");
        String str = this.o;
        sb.append(str);
        sb.append(", ");
        int i = this.u;
        if (i == 1) {
            sb.append(this.p);
        } else if (i == 2) {
            sb.append(this.q);
        } else if (i == 3) {
            sb.append(this.r);
        } else if (i == 4) {
            sb.append('\'');
            String str2 = this.s;
            o35.t(str2);
            sb.append(str2);
            sb.append('\'');
        } else {
            if (i != 5) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(i).length());
                sb2.append("Invalid type: ");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(i);
                throw new AssertionError(sb2.toString());
            }
            sb.append('\'');
            byte[] bArr = this.t;
            o35.t(bArr);
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append('\'');
        }
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(this.v);
        sb.append(", ");
        sb.append(this.w);
        sb.append(')');
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5 A[RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(java.lang.Object r8) {
        /*
            r7 = this;
            ls6 r8 = (defpackage.ls6) r8
            java.lang.String r0 = r8.o
            java.lang.String r1 = r7.o
            int r0 = r1.compareTo(r0)
            if (r0 == 0) goto Ld
            return r0
        Ld:
            int r0 = r8.u
            r1 = -1
            r2 = 0
            r3 = 1
            int r4 = r7.u
            if (r4 >= r0) goto L18
            r0 = r1
            goto L1d
        L18:
            if (r4 == r0) goto L1c
            r0 = r3
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 == 0) goto L20
            return r0
        L20:
            if (r4 == r3) goto L99
            r0 = 2
            if (r4 == r0) goto L8f
            r0 = 3
            if (r4 == r0) goto L86
            r0 = 4
            if (r4 == r0) goto L74
            r0 = 5
            if (r4 != r0) goto L59
            byte[] r8 = r8.t
            byte[] r7 = r7.t
            if (r7 != r8) goto L36
            goto La4
        L36:
            if (r7 != 0) goto L3a
            goto La1
        L3a:
            if (r8 != 0) goto L3e
            goto La5
        L3e:
            r0 = r2
        L3f:
            int r4 = r8.length
            int r5 = r7.length
            int r6 = java.lang.Math.min(r5, r4)
            if (r0 >= r6) goto L52
            r4 = r7[r0]
            r5 = r8[r0]
            int r4 = r4 - r5
            if (r4 == 0) goto L4f
            return r4
        L4f:
            int r0 = r0 + 1
            goto L3f
        L52:
            if (r5 >= r4) goto L55
            return r1
        L55:
            if (r5 == r4) goto L58
            return r3
        L58:
            return r2
        L59:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            java.lang.String r8 = java.lang.String.valueOf(r4)
            int r8 = r8.length()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r8 = r8 + 20
            r0.<init>(r8)
            java.lang.String r8 = "Invalid enum value: "
            java.lang.String r8 = defpackage.ge.h(r4, r8, r0)
            r7.<init>(r8)
            throw r7
        L74:
            java.lang.String r8 = r8.s
            java.lang.String r7 = r7.s
            if (r7 != r8) goto L7b
            goto La4
        L7b:
            if (r7 != 0) goto L7e
            goto La1
        L7e:
            if (r8 != 0) goto L81
            goto La5
        L81:
            int r7 = r7.compareTo(r8)
            return r7
        L86:
            double r0 = r7.r
            double r7 = r8.r
            int r7 = java.lang.Double.compare(r0, r7)
            return r7
        L8f:
            boolean r8 = r8.q
            boolean r7 = r7.q
            if (r7 != r8) goto L96
            goto La4
        L96:
            if (r7 == 0) goto La1
            goto La5
        L99:
            long r4 = r7.p
            long r7 = r8.p
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 >= 0) goto La2
        La1:
            return r1
        La2:
            if (r7 != 0) goto La5
        La4:
            return r2
        La5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls6.compareTo(java.lang.Object):int");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ls6) {
            ls6 ls6Var = (ls6) obj;
            if (is6.b(this.o, ls6Var.o)) {
                int i = ls6Var.u;
                int i2 = this.u;
                if (i2 == i && this.v == ls6Var.v && this.w == ls6Var.w) {
                    if (i2 == 1) {
                        return this.p == ls6Var.p;
                    }
                    if (i2 == 2) {
                        return this.q == ls6Var.q;
                    }
                    if (i2 == 3) {
                        return this.r == ls6Var.r;
                    }
                    if (i2 == 4) {
                        return is6.b(this.s, ls6Var.s);
                    }
                    if (i2 == 5) {
                        return Arrays.equals(this.t, ls6Var.t);
                    }
                    throw new AssertionError(ge.h(i2, "Invalid enum value: ", new StringBuilder(String.valueOf(i2).length() + 20)));
                }
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        b(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.o;
        boolean z = str == null;
        int n = m36.n(parcel, 20293);
        if (!z) {
            m36.j(parcel, 2, str);
        }
        long j = this.p;
        if (j != 0) {
            m36.m(parcel, 3, 8);
            parcel.writeLong(j);
        }
        if (this.q) {
            m36.m(parcel, 4, 4);
            parcel.writeInt(1);
        }
        double d = this.r;
        if (d != 0.0d) {
            m36.m(parcel, 5, 8);
            parcel.writeDouble(d);
        }
        String str2 = this.s;
        if (str2 != null) {
            m36.j(parcel, 6, str2);
        }
        byte[] bArr = this.t;
        if (bArr != null) {
            m36.d(parcel, 7, bArr);
        }
        int i2 = this.u;
        if (i2 != 0) {
            m36.m(parcel, 8, 4);
            parcel.writeInt(i2);
        }
        int i3 = this.v;
        if (i3 != 0) {
            m36.m(parcel, 9, 4);
            parcel.writeInt(i3);
        }
        int i4 = this.w;
        if (i4 != 0) {
            m36.m(parcel, 10, 4);
            parcel.writeInt(i4);
        }
        m36.o(parcel, n);
    }
}
