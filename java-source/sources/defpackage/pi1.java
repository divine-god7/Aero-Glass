package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pi1 extends g1 {
    public boolean A;
    public final String B;
    public final int o;
    public final int p;
    public final int q;
    public String r;
    public IBinder s;
    public Scope[] t;
    public Bundle u;
    public Account v;
    public j61[] w;
    public j61[] x;
    public final boolean y;
    public final int z;
    public static final Parcelable.Creator<pi1> CREATOR = new fw5((byte) 20);
    public static final Scope[] C = new Scope[0];
    public static final j61[] D = new j61[0];

    public pi1(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, j61[] j61VarArr, j61[] j61VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? C : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        j61[] j61VarArr3 = D;
        j61[] j61VarArr4 = j61VarArr == null ? j61VarArr3 : j61VarArr;
        j61VarArr3 = j61VarArr2 != null ? j61VarArr2 : j61VarArr3;
        this.o = i;
        this.p = i2;
        this.q = i3;
        if ("com.google.android.gms".equals(str)) {
            this.r = "com.google.android.gms";
        } else {
            this.r = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = v2.e;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                d32 p57Var = queryLocalInterface instanceof d32 ? (d32) queryLocalInterface : new p57(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 1);
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        p57 p57Var2 = (p57) p57Var;
                        Parcel b = p57Var2.b(p57Var2.I(), 2);
                        Account account3 = (Account) i06.a(b, Account.CREATOR);
                        b.recycle();
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.s = iBinder;
            account2 = account;
        }
        this.v = account2;
        this.t = scopeArr2;
        this.u = bundle2;
        this.w = j61VarArr4;
        this.x = j61VarArr3;
        this.y = z;
        this.z = i4;
        this.A = z2;
        this.B = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        fw5.a(this, parcel, i);
    }
}
