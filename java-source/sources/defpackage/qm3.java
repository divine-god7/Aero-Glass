package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qm3 extends rn4 implements Parcelable, jj4, w83, hn4 {
    public static final Parcelable.Creator<qm3> CREATOR = new om3((byte) 1);
    public hj4 p;

    public qm3(int i) {
        xi4 h = ej4.h();
        hj4 hj4Var = new hj4(i, h.g());
        if (!(h instanceof ws1)) {
            hj4Var.b = new hj4(i, 1L);
        }
        this.p = hj4Var;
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
        if (((hj4) sn4Var2).c == ((hj4) sn4Var3).c) {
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
        this.p = (hj4) sn4Var;
    }

    @Override // defpackage.hn4
    public Object getValue() {
        return Integer.valueOf(h());
    }

    public final int h() {
        return ((hj4) ej4.s(this.p, this)).c;
    }

    public final void i(int i) {
        xi4 h;
        hj4 hj4Var = (hj4) ej4.f(this.p);
        if (hj4Var.c != i) {
            hj4 hj4Var2 = this.p;
            synchronized (ej4.c) {
                h = ej4.h();
                ((hj4) ej4.n(hj4Var2, this, h, hj4Var)).c = i;
            }
            ej4.l(h, this);
        }
    }

    @Override // defpackage.w83
    public void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return ru3.i(((hj4) ej4.f(this.p)).c, hashCode(), "MutableIntState(value=", ")@");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(h());
    }
}
