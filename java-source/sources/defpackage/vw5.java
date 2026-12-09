package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vw5 extends g1 {
    public static final Parcelable.Creator<vw5> CREATOR = new fw5((byte) 1);
    public final String o;
    public final String p;
    public final int q;
    public final long r;

    public vw5(int i, long j, String str, String str2) {
        this.o = str;
        this.p = str2;
        this.q = i;
        this.r = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw5)) {
            return false;
        }
        vw5 vw5Var = (vw5) obj;
        return Objects.equals(this.o, vw5Var.o) && Objects.equals(this.p, vw5Var.p) && this.q == vw5Var.q && this.r == vw5Var.r;
    }

    public final int hashCode() {
        return Objects.hash(this.o, this.p, Integer.valueOf(this.q), Long.valueOf(this.r));
    }

    public final String toString() {
        String str = this.o;
        int length = String.valueOf(str).length();
        String str2 = this.p;
        int length2 = String.valueOf(str2).length();
        int i = this.q;
        int length3 = String.valueOf(i).length();
        long j = this.r;
        StringBuilder sb = new StringBuilder(length + 54 + length2 + 9 + length3 + 6 + String.valueOf(j).length() + 1);
        ru3.y(sb, "DiagnosticSignalParcel{signalName='", str, "', signalMetadata='", str2);
        sb.append("', count=");
        sb.append(i);
        sb.append(", sum=");
        sb.append(j);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.j(parcel, 2, this.o);
        m36.j(parcel, 3, this.p);
        m36.m(parcel, 4, 4);
        parcel.writeInt(this.q);
        m36.m(parcel, 5, 8);
        parcel.writeLong(this.r);
        m36.o(parcel, n);
    }
}
