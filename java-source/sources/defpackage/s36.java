package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s36 extends g1 {
    public static final Parcelable.Creator<s36> CREATOR = new fw5((byte) 8);
    public final int o;
    public final String p;
    public final Intent q;

    public s36(int i, String str, Intent intent) {
        this.o = i;
        this.p = str;
        this.q = intent;
    }

    public static s36 b(Activity activity) {
        return new s36(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s36)) {
            return false;
        }
        s36 s36Var = (s36) obj;
        return this.o == s36Var.o && Objects.equals(this.p, s36Var.p) && Objects.equals(this.q, s36Var.q);
    }

    public final int hashCode() {
        return this.o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.j(parcel, 2, this.p);
        m36.i(parcel, 3, this.q, i);
        m36.o(parcel, n);
    }
}
