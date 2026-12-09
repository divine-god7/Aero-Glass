package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kn5 extends g1 {
    public static final Parcelable.Creator<kn5> CREATOR = new a3((byte) 25);
    public final int o;
    public final IBinder p;
    public final ed0 q;
    public final boolean r;
    public final boolean s;

    public kn5(int i, IBinder iBinder, ed0 ed0Var, boolean z, boolean z2) {
        this.o = i;
        this.p = iBinder;
        this.q = ed0Var;
        this.r = z;
        this.s = z2;
    }

    public final boolean equals(Object obj) {
        Object p57Var;
        if (obj == null) {
            return false;
        }
        if (this != obj) {
            if (!(obj instanceof kn5)) {
                return false;
            }
            kn5 kn5Var = (kn5) obj;
            if (!this.q.equals(kn5Var.q)) {
                return false;
            }
            Object obj2 = null;
            IBinder iBinder = this.p;
            if (iBinder == null) {
                p57Var = null;
            } else {
                int i = v2.e;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                p57Var = queryLocalInterface instanceof d32 ? (d32) queryLocalInterface : new p57(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 1);
            }
            IBinder iBinder2 = kn5Var.p;
            if (iBinder2 != null) {
                int i2 = v2.e;
                IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                obj2 = queryLocalInterface2 instanceof d32 ? (d32) queryLocalInterface2 : new p57(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 1);
            }
            if (!ft2.a(p57Var, obj2)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.f(parcel, 2, this.p);
        m36.i(parcel, 3, this.q, i);
        m36.m(parcel, 4, 4);
        parcel.writeInt(this.r ? 1 : 0);
        m36.m(parcel, 5, 4);
        parcel.writeInt(this.s ? 1 : 0);
        m36.o(parcel, n);
    }
}
