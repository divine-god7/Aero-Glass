package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class in5 extends g1 {
    public static final Parcelable.Creator<in5> CREATOR = new a3((byte) 24);
    public final int o;
    public final Account p;
    public final int q;
    public final GoogleSignInAccount r;

    public in5(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.o = i;
        this.p = account;
        this.q = i2;
        this.r = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.i(parcel, 2, this.p, i);
        m36.m(parcel, 3, 4);
        parcel.writeInt(this.q);
        m36.i(parcel, 4, this.r, i);
        m36.o(parcel, n);
    }
}
