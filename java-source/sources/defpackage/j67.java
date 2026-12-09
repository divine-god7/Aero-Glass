package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j67 extends g1 {
    public static final Parcelable.Creator<j67> CREATOR = new fw5((byte) 28);
    public final float[] o;
    public final Bitmap p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;

    public j67(float[] fArr, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        this.o = fArr;
        this.p = bitmap;
        this.q = i;
        this.r = i2;
        this.s = i3;
        this.t = i4;
        this.u = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        float[] fArr = this.o;
        if (fArr != null) {
            int n2 = m36.n(parcel, 1);
            parcel.writeFloatArray(fArr);
            m36.o(parcel, n2);
        }
        m36.i(parcel, 2, this.p, i);
        m36.m(parcel, 3, 4);
        parcel.writeInt(this.q);
        m36.m(parcel, 4, 4);
        parcel.writeInt(this.r);
        m36.m(parcel, 5, 4);
        parcel.writeInt(this.s);
        m36.m(parcel, 6, 4);
        parcel.writeInt(this.t);
        m36.m(parcel, 7, 4);
        parcel.writeInt(this.u);
        m36.o(parcel, n);
    }
}
