package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qr6 extends g1 {
    public static final Parcelable.Creator<qr6> CREATOR = new fw5((byte) 13);
    public final String o;
    public final byte[] p;
    public final String q;
    public final jr6[] r;
    public final TreeMap s = new TreeMap();
    public final boolean t;
    public final long u;

    public qr6(String str, String str2, jr6[] jr6VarArr, boolean z, byte[] bArr, long j) {
        this.o = str;
        this.q = str2;
        this.r = jr6VarArr;
        this.t = z;
        this.p = bArr;
        this.u = j;
        for (jr6 jr6Var : jr6VarArr) {
            this.s.put(Integer.valueOf(jr6Var.o), jr6Var);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qr6)) {
            return false;
        }
        qr6 qr6Var = (qr6) obj;
        return is6.b(this.o, qr6Var.o) && is6.b(this.q, qr6Var.q) && this.s.equals(qr6Var.s) && this.t == qr6Var.t && Arrays.equals(this.p, qr6Var.p) && this.u == qr6Var.u;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.o, this.q, this.s, Boolean.valueOf(this.t), this.p, Long.valueOf(this.u)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configurations('");
        sb.append(this.o);
        sb.append("', '");
        sb.append(this.q);
        sb.append("', (");
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            sb.append((jr6) it.next());
            sb.append(", ");
        }
        sb.append("), ");
        sb.append(this.t);
        sb.append(", ");
        byte[] bArr = this.p;
        sb.append(bArr == null ? "null" : Base64.encodeToString(bArr, 3));
        sb.append(", ");
        sb.append(this.u);
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.j(parcel, 2, this.o);
        m36.j(parcel, 3, this.q);
        m36.k(parcel, 4, this.r, i);
        m36.m(parcel, 5, 4);
        parcel.writeInt(this.t ? 1 : 0);
        m36.d(parcel, 6, this.p);
        m36.m(parcel, 7, 8);
        parcel.writeLong(this.u);
        m36.o(parcel, n);
    }
}
