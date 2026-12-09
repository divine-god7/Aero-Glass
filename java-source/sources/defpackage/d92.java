package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d92 implements Parcelable {
    public static final Parcelable.Creator<d92> CREATOR = new a3((byte) 2);
    public final IntentSender o;
    public final Intent p;
    public final int q;
    public final int r;

    public d92(IntentSender intentSender, Intent intent, int i, int i2) {
        intentSender.getClass();
        this.o = intentSender;
        this.p = intent;
        this.q = i;
        this.r = i2;
    }

    public final Intent a() {
        return this.p;
    }

    public final int b() {
        return this.q;
    }

    public final int c() {
        return this.r;
    }

    public final IntentSender d() {
        return this.o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.o, i);
        parcel.writeParcelable(this.p, i);
        parcel.writeInt(this.q);
        parcel.writeInt(this.r);
    }
}
