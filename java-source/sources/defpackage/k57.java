package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k57 extends g1 {
    public static final Parcelable.Creator<k57> CREATOR = new fw5((byte) 26);
    public final int A;
    public final boolean B;
    public final boolean C;
    public final Boolean D;
    public final long E;
    public final List F;
    public final String G;
    public final String H;
    public final String I;
    public final boolean J;
    public final long K;
    public final int L;
    public final String M;
    public final int N;
    public final long O;
    public final String P;
    public final String Q;
    public final long R;
    public final int S;
    public final long T;
    public final long U;
    public final boolean V;
    public final long W;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final long s;
    public final long t;
    public final String u;
    public final boolean v;
    public final boolean w;
    public final long x;
    public final String y;
    public final long z;

    public k57(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, int i, boolean z3, boolean z4, Boolean bool, long j5, List list, String str7, String str8, String str9, boolean z5, long j6, int i2, String str10, int i3, long j7, String str11, String str12, long j8, int i4, long j9, long j10, boolean z6, long j11) {
        o35.q(str);
        this.o = str;
        this.p = true == TextUtils.isEmpty(str2) ? null : str2;
        this.q = str3;
        this.x = j;
        this.r = str4;
        this.s = j2;
        this.t = j3;
        this.u = str5;
        this.v = z;
        this.w = z2;
        this.y = str6;
        this.z = j4;
        this.A = i;
        this.B = z3;
        this.C = z4;
        this.D = bool;
        this.E = j5;
        this.F = list;
        this.G = str7;
        this.H = str8;
        this.I = str9;
        this.J = z5;
        this.K = j6;
        this.L = i2;
        this.M = str10;
        this.N = i3;
        this.O = j7;
        this.P = str11;
        this.Q = str12;
        this.R = j8;
        this.S = i4;
        this.T = j9;
        this.U = j10;
        this.V = z6;
        this.W = j11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.j(parcel, 2, this.o);
        m36.j(parcel, 3, this.p);
        m36.j(parcel, 4, this.q);
        m36.j(parcel, 5, this.r);
        m36.m(parcel, 6, 8);
        parcel.writeLong(this.s);
        m36.m(parcel, 7, 8);
        parcel.writeLong(this.t);
        m36.j(parcel, 8, this.u);
        m36.m(parcel, 9, 4);
        parcel.writeInt(this.v ? 1 : 0);
        m36.m(parcel, 10, 4);
        parcel.writeInt(this.w ? 1 : 0);
        m36.m(parcel, 11, 8);
        parcel.writeLong(this.x);
        m36.j(parcel, 12, this.y);
        m36.m(parcel, 14, 8);
        parcel.writeLong(this.z);
        m36.m(parcel, 15, 4);
        parcel.writeInt(this.A);
        m36.m(parcel, 16, 4);
        parcel.writeInt(this.B ? 1 : 0);
        m36.m(parcel, 18, 4);
        parcel.writeInt(this.C ? 1 : 0);
        Boolean bool = this.D;
        if (bool != null) {
            m36.m(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        m36.m(parcel, 22, 8);
        parcel.writeLong(this.E);
        List<String> list = this.F;
        if (list != null) {
            int n2 = m36.n(parcel, 23);
            parcel.writeStringList(list);
            m36.o(parcel, n2);
        }
        m36.j(parcel, 25, this.G);
        m36.j(parcel, 26, this.H);
        m36.j(parcel, 27, this.I);
        m36.m(parcel, 28, 4);
        parcel.writeInt(this.J ? 1 : 0);
        m36.m(parcel, 29, 8);
        parcel.writeLong(this.K);
        m36.m(parcel, 30, 4);
        parcel.writeInt(this.L);
        m36.j(parcel, 31, this.M);
        m36.m(parcel, 32, 4);
        parcel.writeInt(this.N);
        m36.m(parcel, 34, 8);
        parcel.writeLong(this.O);
        m36.j(parcel, 35, this.P);
        m36.j(parcel, 36, this.Q);
        m36.m(parcel, 37, 8);
        parcel.writeLong(this.R);
        m36.m(parcel, 38, 4);
        parcel.writeInt(this.S);
        m36.m(parcel, 39, 8);
        parcel.writeLong(this.T);
        m36.m(parcel, 40, 8);
        parcel.writeLong(this.U);
        m36.m(parcel, 41, 4);
        parcel.writeInt(this.V ? 1 : 0);
        m36.m(parcel, 42, 8);
        parcel.writeLong(this.W);
        m36.o(parcel, n);
    }

    public k57(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, int i, boolean z3, boolean z4, Boolean bool, long j5, ArrayList arrayList, String str7, String str8, String str9, boolean z5, long j6, int i2, String str10, int i3, long j7, String str11, String str12, long j8, int i4, long j9, long j10, boolean z6, long j11) {
        this.o = str;
        this.p = str2;
        this.q = str3;
        this.x = j3;
        this.r = str4;
        this.s = j;
        this.t = j2;
        this.u = str5;
        this.v = z;
        this.w = z2;
        this.y = str6;
        this.z = j4;
        this.A = i;
        this.B = z3;
        this.C = z4;
        this.D = bool;
        this.E = j5;
        this.F = arrayList;
        this.G = str7;
        this.H = str8;
        this.I = str9;
        this.J = z5;
        this.K = j6;
        this.L = i2;
        this.M = str10;
        this.N = i3;
        this.O = j7;
        this.P = str11;
        this.Q = str12;
        this.R = j8;
        this.S = i4;
        this.T = j9;
        this.U = j10;
        this.V = z6;
        this.W = j11;
    }
}
