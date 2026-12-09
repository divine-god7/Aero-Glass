package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ds6 extends g1 {
    public static final Parcelable.Creator<ds6> CREATOR = new fw5((byte) 15);
    public final String o;
    public final byte[] p;
    public final byte[][] q;
    public final byte[][] r;
    public final byte[][] s;
    public final byte[][] t;
    public final int[] u;
    public final byte[][] v;
    public final int[] w;
    public final byte[][] x;

    public ds6(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6, int[] iArr2, byte[][] bArr7) {
        this.o = str;
        this.p = bArr;
        this.q = bArr2;
        this.r = bArr3;
        this.s = bArr4;
        this.t = bArr5;
        this.u = iArr;
        this.v = bArr6;
        this.w = iArr2;
        this.x = bArr7;
    }

    public static void b(StringBuilder sb, String str, byte[][] bArr) {
        sb.append(str);
        sb.append('=');
        if (bArr == null) {
            sb.append("null");
            return;
        }
        sb.append('(');
        boolean z = true;
        int i = 0;
        while (i < bArr.length) {
            byte[] bArr2 = bArr[i];
            if (!z) {
                sb.append(", ");
            }
            sb.append('\'');
            o35.t(bArr2);
            sb.append(Base64.encodeToString(bArr2, 3));
            sb.append('\'');
            i++;
            z = false;
        }
        sb.append(')');
    }

    public static Set e(byte[][] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet c = m46.c(length);
        for (byte[] bArr2 : bArr) {
            o35.t(bArr2);
            c.add(Base64.encodeToString(bArr2, 3));
        }
        return c;
    }

    public static List f(int[] iArr) {
        if (iArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(iArr.length >> 1);
        for (int i = 0; i < iArr.length; i += 2) {
            arrayList.add(new bt6(iArr[i], iArr[i + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final Set d() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.v;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.p;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return e((byte[][]) arrayList.toArray(new byte[0][]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    public final boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        int length;
        int length2;
        if (obj instanceof ds6) {
            ds6 ds6Var = (ds6) obj;
            if (is6.b(this.o, ds6Var.o) && is6.b(d(), ds6Var.d()) && is6.b(e(this.q), e(ds6Var.q)) && is6.b(e(this.r), e(ds6Var.r)) && is6.b(e(this.s), e(ds6Var.s)) && is6.b(e(this.t), e(ds6Var.t))) {
                int[] iArr = this.u;
                if (iArr == null || (length2 = iArr.length) == 0) {
                    obj2 = Collections.EMPTY_SET;
                } else {
                    obj2 = m46.c(length2);
                    for (int i : iArr) {
                        obj2.add(Integer.valueOf(i));
                    }
                }
                int[] iArr2 = ds6Var.u;
                if (iArr2 == null || (length = iArr2.length) == 0) {
                    obj3 = Collections.EMPTY_SET;
                } else {
                    obj3 = m46.c(length);
                    for (int i2 : iArr2) {
                        obj3.add(Integer.valueOf(i2));
                    }
                }
                if (is6.b(obj2, obj3) && is6.b(f(this.w), f(ds6Var.w)) && is6.b(e(this.x), e(ds6Var.x))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        String sb;
        StringBuilder sb2 = new StringBuilder("ExperimentTokens");
        sb2.append('(');
        String str = this.o;
        if (str == null) {
            sb = "null";
        } else {
            StringBuilder sb3 = new StringBuilder(str.length() + 2);
            sb3.append('\'');
            sb3.append(str);
            sb3.append('\'');
            sb = sb3.toString();
        }
        sb2.append(sb);
        sb2.append(", direct==");
        byte[] bArr = this.p;
        if (bArr == null) {
            sb2.append("null");
        } else {
            sb2.append('\'');
            sb2.append(Base64.encodeToString(bArr, 3));
            sb2.append('\'');
        }
        sb2.append(", ");
        b(sb2, "GAIA=", this.q);
        sb2.append(", ");
        b(sb2, "PSEUDO=", this.r);
        sb2.append(", ");
        b(sb2, "ALWAYS=", this.s);
        sb2.append(", ");
        b(sb2, "OTHER=", this.t);
        sb2.append(", weak=");
        sb2.append(Arrays.toString(this.u));
        sb2.append(", ");
        b(sb2, "directs=", this.v);
        sb2.append(", genDims=");
        sb2.append(Arrays.toString(f(this.w).toArray()));
        sb2.append(", ");
        b(sb2, "external=", this.x);
        sb2.append(')');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.j(parcel, 2, this.o);
        m36.d(parcel, 3, this.p);
        m36.e(parcel, 4, this.q);
        m36.e(parcel, 5, this.r);
        m36.e(parcel, 6, this.s);
        m36.e(parcel, 7, this.t);
        m36.h(parcel, 8, this.u);
        m36.e(parcel, 9, this.v);
        m36.h(parcel, 10, this.w);
        m36.e(parcel, 11, this.x);
        m36.o(parcel, n);
    }
}
