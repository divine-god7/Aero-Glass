package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rx5 extends g1 implements Iterable {
    public static final Parcelable.Creator<rx5> CREATOR = new fw5(2);
    public final Bundle o;

    public rx5(Bundle bundle) {
        this.o = bundle;
    }

    public final Object b(String str) {
        return this.o.get(str);
    }

    public final Double d() {
        return Double.valueOf(this.o.getDouble("value"));
    }

    public final String e() {
        return this.o.getString("currency");
    }

    public final Bundle f() {
        return new Bundle(this.o);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ox5(this);
    }

    public final String toString() {
        return this.o.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.c(parcel, 2, f());
        m36.o(parcel, n);
    }
}
