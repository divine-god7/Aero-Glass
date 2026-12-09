package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bt6 extends g1 implements Comparable {
    public static final Parcelable.Creator<bt6> CREATOR = new fw5((byte) 19);
    public final int o;
    public final int p;

    public bt6(int i, int i2) {
        this.o = i;
        this.p = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        bt6 bt6Var = (bt6) obj;
        int i = bt6Var.o;
        int i2 = this.o;
        if (i2 < i) {
            return -1;
        }
        if (i2 > i) {
            return 1;
        }
        int i3 = bt6Var.p;
        int i4 = this.p;
        if (i4 < i3) {
            return -1;
        }
        return i4 > i3 ? 1 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0004, code lost:
    
        r0 = (r3 = (defpackage.bt6) r3).o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
    
        r3 = r3.p;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof defpackage.bt6
            if (r0 == 0) goto L1c
            bt6 r3 = (defpackage.bt6) r3
            int r0 = r3.o
            int r1 = r2.o
            if (r1 >= r0) goto Ld
            goto L1c
        Ld:
            if (r1 <= r0) goto L10
            goto L1c
        L10:
            int r3 = r3.p
            int r2 = r2.p
            if (r2 >= r3) goto L17
            goto L1c
        L17:
            if (r2 <= r3) goto L1a
            goto L1c
        L1a:
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bt6.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (this.o * 31) + this.p;
    }

    public final String toString() {
        int i = this.o;
        int length = String.valueOf(i).length();
        int i2 = this.p;
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(i2).length() + 1);
        sb.append("GenericDimension(");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p);
        m36.o(parcel, n);
    }
}
