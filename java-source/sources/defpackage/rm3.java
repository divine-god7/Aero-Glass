package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rm3 extends rn4 implements Parcelable, jj4, hn4, w83 {
    public static final Parcelable.Creator<rm3> CREATOR = new om3((byte) 2);
    public ij4 p;

    public rm3(long j) {
        xi4 h = ej4.h();
        ij4 ij4Var = new ij4(h.g(), j);
        if (!(h instanceof ws1)) {
            ij4Var.b = new ij4(1L, j);
        }
        this.p = ij4Var;
    }

    @Override // defpackage.qn4
    public final sn4 b() {
        return this.p;
    }

    @Override // defpackage.jj4
    public final lj4 c() {
        return o63.y;
    }

    @Override // defpackage.qn4
    public final sn4 d(sn4 sn4Var, sn4 sn4Var2, sn4 sn4Var3) {
        if (((ij4) sn4Var2).c == ((ij4) sn4Var3).c) {
            return sn4Var2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.qn4
    public final void e(sn4 sn4Var) {
        this.p = (ij4) sn4Var;
    }

    @Override // defpackage.hn4
    public final Object getValue() {
        return Long.valueOf(h());
    }

    public final long h() {
        return ((ij4) ej4.s(this.p, this)).c;
    }

    public final void i(long j) {
        xi4 h;
        ij4 ij4Var = (ij4) ej4.f(this.p);
        if (ij4Var.c != j) {
            ij4 ij4Var2 = this.p;
            synchronized (ej4.c) {
                h = ej4.h();
                ((ij4) ej4.n(ij4Var2, this, h, ij4Var)).c = j;
            }
            ej4.l(h, this);
        }
    }

    @Override // defpackage.w83
    public final void setValue(Object obj) {
        i(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((ij4) ej4.f(this.p)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(h());
    }
}
