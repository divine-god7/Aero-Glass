package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j61 extends g1 {
    public static final Parcelable.Creator<j61> CREATOR = new fw5(4);
    public final String o;
    public final int p;
    public final long q;
    public final boolean r;

    public j61(String str, int i, long j, boolean z) {
        this.o = str;
        this.p = i;
        this.q = j;
        this.r = z;
    }

    public final long b() {
        long j = this.q;
        return j == -1 ? this.p : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j61) {
            j61 j61Var = (j61) obj;
            if (ft2.a(this.o, j61Var.o) && b() == j61Var.b() && this.r == j61Var.r) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.o, Long.valueOf(b()), Boolean.valueOf(this.r)});
    }

    public final String toString() {
        q72 q72Var = new q72(this);
        q72Var.e(this.o, "name");
        q72Var.e(Long.valueOf(b()), "version");
        q72Var.e(Boolean.valueOf(this.r), "is_fully_rolled_out");
        return q72Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.j(parcel, 1, this.o);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p);
        long b = b();
        m36.m(parcel, 3, 8);
        parcel.writeLong(b);
        m36.m(parcel, 4, 4);
        parcel.writeInt(this.r ? 1 : 0);
        m36.o(parcel, n);
    }

    public j61(String str, long j) {
        this(str, -1, j, false);
    }
}
