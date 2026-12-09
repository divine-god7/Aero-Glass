package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jr6 extends g1 implements Comparable {
    public static final Parcelable.Creator<jr6> CREATOR = new fw5((byte) 12);
    public final int o;
    public final ls6[] p;
    public final String[] q;
    public final TreeMap r = new TreeMap();

    public jr6(int i, ls6[] ls6VarArr, String[] strArr) {
        this.o = i;
        this.p = ls6VarArr;
        for (ls6 ls6Var : ls6VarArr) {
            this.r.put(ls6Var.o, ls6Var);
        }
        this.q = strArr;
        if (strArr != null) {
            Arrays.sort(strArr);
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.o - ((jr6) obj).o;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jr6)) {
            return false;
        }
        jr6 jr6Var = (jr6) obj;
        return this.o == jr6Var.o && is6.b(this.r, jr6Var.r) && Arrays.equals(this.q, jr6Var.q);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configuration(");
        sb.append(this.o);
        sb.append(", (");
        Iterator it = this.r.values().iterator();
        while (it.hasNext()) {
            sb.append((ls6) it.next());
            sb.append(", ");
        }
        sb.append("), (");
        String[] strArr = this.q;
        if (strArr != null) {
            for (String str : strArr) {
                sb.append(str);
                sb.append(", ");
            }
        } else {
            sb.append("null");
        }
        sb.append("))");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.o);
        m36.k(parcel, 3, this.p, i);
        String[] strArr = this.q;
        if (strArr != null) {
            int n2 = m36.n(parcel, 4);
            parcel.writeStringArray(strArr);
            m36.o(parcel, n2);
        }
        m36.o(parcel, n);
    }
}
