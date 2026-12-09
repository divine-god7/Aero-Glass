package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ys6 extends g1 {
    public static final Parcelable.Creator<ys6> CREATOR = new fw5((byte) 18);
    public final List o;

    public ys6(ArrayList arrayList) {
        this.o = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ys6) {
            return this.o.equals(((ys6) obj).o);
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlagOverrides(");
        boolean z = true;
        for (rs6 rs6Var : this.o) {
            if (!z) {
                sb.append(", ");
            }
            rs6Var.b(sb);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.l(parcel, 2, this.o);
        m36.o(parcel, n);
    }
}
