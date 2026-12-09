package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.fw5;
import defpackage.g1;
import defpackage.m36;
import defpackage.o35;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class Scope extends g1 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new fw5(6);
    public final int o;
    public final String p;

    public Scope(int i, String str) {
        o35.r(str, "scopeUri must not be null or empty");
        this.o = i;
        this.p = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.p.equals(((Scope) obj).p);
    }

    public final int hashCode() {
        return this.p.hashCode();
    }

    public final String toString() {
        return this.p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.j(parcel, 2, this.p);
        m36.o(parcel, n);
    }
}
