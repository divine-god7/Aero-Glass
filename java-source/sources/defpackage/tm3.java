package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class tm3 extends rn4 implements Parcelable, jj4 {
    public static final Parcelable.Creator<tm3> CREATOR = new sm3();
    public final lj4 p;
    public kj4 q;

    public tm3(Object obj, lj4 lj4Var) {
        this.p = lj4Var;
        xi4 h = ej4.h();
        kj4 kj4Var = new kj4(h.g(), obj);
        if (!(h instanceof ws1)) {
            kj4Var.b = new kj4(1L, obj);
        }
        this.q = kj4Var;
    }

    @Override // defpackage.qn4
    public final sn4 b() {
        return this.q;
    }

    @Override // defpackage.jj4
    public final lj4 c() {
        return this.p;
    }

    @Override // defpackage.qn4
    public final sn4 d(sn4 sn4Var, sn4 sn4Var2, sn4 sn4Var3) {
        if (this.p.a(((kj4) sn4Var2).c, ((kj4) sn4Var3).c)) {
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
        this.q = (kj4) sn4Var;
    }

    @Override // defpackage.hn4
    public final Object getValue() {
        return ((kj4) ej4.s(this.q, this)).c;
    }

    @Override // defpackage.w83
    public final void setValue(Object obj) {
        xi4 h;
        kj4 kj4Var = (kj4) ej4.f(this.q);
        if (this.p.a(kj4Var.c, obj)) {
            return;
        }
        kj4 kj4Var2 = this.q;
        synchronized (ej4.c) {
            h = ej4.h();
            ((kj4) ej4.n(kj4Var2, this, h, kj4Var)).c = obj;
        }
        ej4.l(h, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((kj4) ej4.f(this.q)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        c53 c53Var = c53.y;
        lj4 lj4Var = this.p;
        if (lj4Var.equals(c53Var)) {
            i2 = 0;
        } else if (lj4Var.equals(o63.y)) {
            i2 = 1;
        } else {
            if (!lj4Var.equals(za6.t)) {
                kp.w("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
