package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k67 extends g1 {
    public static final Parcelable.Creator<k67> CREATOR = new fw5((byte) 29);
    public final List o;
    public final float[] p;
    public final Bitmap q;
    public final List r;

    public k67(ArrayList arrayList, float[] fArr, Bitmap bitmap, ArrayList arrayList2) {
        this.o = arrayList;
        this.p = fArr;
        this.q = bitmap;
        this.r = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.l(parcel, 1, this.o);
        float[] fArr = this.p;
        if (fArr != null) {
            int n2 = m36.n(parcel, 2);
            parcel.writeFloatArray(fArr);
            m36.o(parcel, n2);
        }
        m36.i(parcel, 3, this.q, i);
        List list = this.r;
        if (list != null) {
            int n3 = m36.n(parcel, 4);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeFloat(((Float) list.get(i2)).floatValue());
            }
            m36.o(parcel, n3);
        }
        m36.o(parcel, n);
    }
}
