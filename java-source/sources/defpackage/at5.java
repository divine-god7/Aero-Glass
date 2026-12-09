package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class at5 extends g1 {
    public static final Parcelable.Creator<at5> CREATOR = new n67((byte) 1);
    public String o;
    public String p;
    public ky6 q;
    public long r;
    public boolean s;
    public String t;
    public final ey5 u;
    public long v;
    public ey5 w;
    public final long x;
    public final ey5 y;

    public at5(at5 at5Var) {
        o35.t(at5Var);
        this.o = at5Var.o;
        this.p = at5Var.p;
        this.q = at5Var.q;
        this.r = at5Var.r;
        this.s = at5Var.s;
        this.t = at5Var.t;
        this.u = at5Var.u;
        this.v = at5Var.v;
        this.w = at5Var.w;
        this.x = at5Var.x;
        this.y = at5Var.y;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.j(parcel, 2, this.o);
        m36.j(parcel, 3, this.p);
        m36.i(parcel, 4, this.q, i);
        long j = this.r;
        m36.m(parcel, 5, 8);
        parcel.writeLong(j);
        boolean z = this.s;
        m36.m(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        m36.j(parcel, 7, this.t);
        m36.i(parcel, 8, this.u, i);
        long j2 = this.v;
        m36.m(parcel, 9, 8);
        parcel.writeLong(j2);
        m36.i(parcel, 10, this.w, i);
        m36.m(parcel, 11, 8);
        parcel.writeLong(this.x);
        m36.i(parcel, 12, this.y, i);
        m36.o(parcel, n);
    }

    public at5(String str, String str2, ky6 ky6Var, long j, boolean z, String str3, ey5 ey5Var, long j2, ey5 ey5Var2, long j3, ey5 ey5Var3) {
        this.o = str;
        this.p = str2;
        this.q = ky6Var;
        this.r = j;
        this.s = z;
        this.t = str3;
        this.u = ey5Var;
        this.v = j2;
        this.w = ey5Var2;
        this.x = j3;
        this.y = ey5Var3;
    }
}
