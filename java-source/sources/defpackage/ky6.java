package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ky6 extends g1 {
    public static final Parcelable.Creator<ky6> CREATOR = new fw5(24);
    public final int o;
    public final String p;
    public final long q;
    public final Long r;
    public final String s;
    public final String t;
    public final Double u;

    public ky6(long j, Object obj, String str, String str2) {
        o35.q(str);
        this.o = 2;
        this.p = str;
        this.q = j;
        this.t = str2;
        if (obj == null) {
            this.r = null;
            this.u = null;
            this.s = null;
            return;
        }
        if (obj instanceof Long) {
            this.r = (Long) obj;
            this.u = null;
            this.s = null;
        } else if (obj instanceof String) {
            this.r = null;
            this.u = null;
            this.s = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                kp.q("User attribute given of un-supported type");
                throw null;
            }
            this.r = null;
            this.u = (Double) obj;
            this.s = null;
        }
    }

    public final Object b() {
        Long l = this.r;
        if (l != null) {
            return l;
        }
        Double d = this.u;
        if (d != null) {
            return d;
        }
        String str = this.s;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.j(parcel, 2, this.p);
        m36.m(parcel, 3, 8);
        parcel.writeLong(this.q);
        Long l = this.r;
        if (l != null) {
            m36.m(parcel, 4, 8);
            parcel.writeLong(l.longValue());
        }
        m36.j(parcel, 6, this.s);
        m36.j(parcel, 7, this.t);
        Double d = this.u;
        if (d != null) {
            m36.m(parcel, 8, 8);
            parcel.writeDouble(d.doubleValue());
        }
        m36.o(parcel, n);
    }

    public ky6(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.o = i;
        this.p = str;
        this.q = j;
        this.r = l;
        this.u = i == 1 ? f != null ? Double.valueOf(f.doubleValue()) : null : d;
        this.s = str2;
        this.t = str3;
    }

    public ky6(oy6 oy6Var) {
        this(oy6Var.d, oy6Var.e, oy6Var.c, oy6Var.b);
    }
}
