package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nw6 extends g1 {
    public static final Parcelable.Creator<nw6> CREATOR = new fw5((byte) 22);
    public final List o;

    public nw6(ArrayList arrayList) {
        this.o = arrayList;
    }

    public static nw6 b(xe6... xe6VarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(xe6VarArr[0].o));
        return new nw6(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        List list = this.o;
        if (list != null) {
            int n2 = m36.n(parcel, 1);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(((Integer) list.get(i2)).intValue());
            }
            m36.o(parcel, n2);
        }
        m36.o(parcel, n);
    }
}
