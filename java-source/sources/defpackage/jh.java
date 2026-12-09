package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jh extends g1 {
    public static final Parcelable.Creator<jh> CREATOR = new a3((byte) 18);
    public final List o;
    public final boolean p;
    public final String q;
    public final String r;

    public jh(ArrayList arrayList, boolean z, String str, String str2) {
        o35.t(arrayList);
        this.o = arrayList;
        this.p = z;
        this.q = str;
        this.r = str2;
    }

    public static jh b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(cd1.t);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((gi3) it.next()).b());
        }
        return new jh(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof jh)) {
            return false;
        }
        jh jhVar = (jh) obj;
        return this.p == jhVar.p && ft2.a(this.o, jhVar.o) && ft2.a(this.q, jhVar.q) && ft2.a(this.r, jhVar.r);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.p), this.o, this.q, this.r});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.l(parcel, 1, this.o);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p ? 1 : 0);
        m36.j(parcel, 3, this.q);
        m36.j(parcel, 4, this.r);
        m36.o(parcel, n);
    }
}
