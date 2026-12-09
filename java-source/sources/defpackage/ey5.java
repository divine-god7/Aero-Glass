package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ey5 extends g1 {
    public static final Parcelable.Creator<ey5> CREATOR = new fw5(5);
    public final String o;
    public final rx5 p;
    public final String q;
    public final long r;
    public final long s;

    public ey5(ey5 ey5Var, long j, long j2) {
        o35.t(ey5Var);
        this.o = ey5Var.o;
        this.p = ey5Var.p;
        this.q = ey5Var.q;
        this.r = j;
        this.s = j2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.p);
        String str = this.q;
        int length = String.valueOf(str).length();
        String str2 = this.o;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + valueOf.length());
        ru3.y(sb, "origin=", str, ",name=", str2);
        return ru3.q(sb, ",params=", valueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.j(parcel, 2, this.o);
        m36.i(parcel, 3, this.p, i);
        m36.j(parcel, 4, this.q);
        m36.m(parcel, 5, 8);
        parcel.writeLong(this.r);
        m36.m(parcel, 6, 8);
        parcel.writeLong(this.s);
        m36.o(parcel, n);
    }

    public ey5(String str, rx5 rx5Var, String str2, long j, long j2) {
        this.o = str;
        this.p = rx5Var;
        this.q = str2;
        this.r = j;
        this.s = j2;
    }
}
