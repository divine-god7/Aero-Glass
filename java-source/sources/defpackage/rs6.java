package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rs6 extends g1 {
    public static final Parcelable.Creator<rs6> CREATOR = new fw5((byte) 17);
    public final String o;
    public final String p;
    public final ls6 q;
    public final boolean r;

    public rs6(String str, String str2, ls6 ls6Var, boolean z) {
        this.o = str;
        this.p = str2;
        this.q = ls6Var;
        this.r = z;
    }

    public final void b(StringBuilder sb) {
        sb.append("FlagOverride(");
        sb.append(this.o);
        sb.append(", ");
        sb.append(this.p);
        sb.append(", ");
        this.q.b(sb);
        sb.append(", ");
        sb.append(this.r);
        sb.append(')');
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rs6)) {
            return false;
        }
        rs6 rs6Var = (rs6) obj;
        return is6.b(this.o, rs6Var.o) && is6.b(this.p, rs6Var.p) && is6.b(this.q, rs6Var.q) && this.r == rs6Var.r;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        b(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.j(parcel, 2, this.o);
        m36.j(parcel, 3, this.p);
        m36.i(parcel, 4, this.q, i);
        m36.m(parcel, 5, 4);
        parcel.writeInt(this.r ? 1 : 0);
        m36.o(parcel, n);
    }
}
