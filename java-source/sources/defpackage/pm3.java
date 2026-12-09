package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pm3 extends rn4 implements Parcelable, jj4, w83, hn4 {
    public static final Parcelable.Creator<pm3> CREATOR = new om3((byte) 0);
    public gj4 p;

    public pm3(float f) {
        xi4 h = ej4.h();
        gj4 gj4Var = new gj4(h.g(), f);
        if (!(h instanceof ws1)) {
            gj4Var.b = new gj4(1L, f);
        }
        this.p = gj4Var;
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
        if (((gj4) sn4Var2).c == ((gj4) sn4Var3).c) {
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
        this.p = (gj4) sn4Var;
    }

    @Override // defpackage.hn4
    public Object getValue() {
        return Float.valueOf(h());
    }

    public final float h() {
        return ((gj4) ej4.s(this.p, this)).c;
    }

    public final void i(float f) {
        xi4 h;
        gj4 gj4Var = (gj4) ej4.f(this.p);
        if (gj4Var.c == f) {
            return;
        }
        gj4 gj4Var2 = this.p;
        synchronized (ej4.c) {
            h = ej4.h();
            ((gj4) ej4.n(gj4Var2, this, h, gj4Var)).c = f;
        }
        ej4.l(h, this);
    }

    @Override // defpackage.w83
    public void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((gj4) ej4.f(this.p)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(h());
    }
}
