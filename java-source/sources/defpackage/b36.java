package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b36 extends cm5 {
    public ix e;
    public final int f;

    public b36(ix ixVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 2);
        this.e = ixVar;
        this.f = i;
    }

    @Override // defpackage.cm5
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) i06.a(parcel, Bundle.CREATOR);
            i06.c(parcel);
            o35.u(this.e, "onPostInitComplete can be called only once per call to getRemoteService");
            ix ixVar = this.e;
            int i2 = this.f;
            ixVar.getClass();
            c86 c86Var = new c86(ixVar, readInt, readStrongBinder, bundle);
            xx5 xx5Var = ixVar.t;
            xx5Var.sendMessage(xx5Var.obtainMessage(1, i2, -1, c86Var));
            this.e = null;
        } else if (i == 2) {
            parcel.readInt();
            i06.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            ok6 ok6Var = (ok6) i06.a(parcel, ok6.CREATOR);
            i06.c(parcel);
            ix ixVar2 = this.e;
            o35.u(ixVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            o35.t(ok6Var);
            ixVar2.J = ok6Var;
            if (ixVar2 instanceof ln5) {
                fd0 fd0Var = ok6Var.r;
                k44 k = k44.k();
                l44 l44Var = fd0Var == null ? null : fd0Var.o;
                synchronized (k) {
                    if (l44Var == null) {
                        l44Var = k44.q;
                    } else {
                        l44 l44Var2 = (l44) k.o;
                        if (l44Var2 != null) {
                            if (l44Var2.o < l44Var.o) {
                            }
                        }
                    }
                    k.o = l44Var;
                }
            }
            Bundle bundle2 = ok6Var.o;
            o35.u(this.e, "onPostInitComplete can be called only once per call to getRemoteService");
            ix ixVar3 = this.e;
            int i3 = this.f;
            ixVar3.getClass();
            c86 c86Var2 = new c86(ixVar3, readInt2, readStrongBinder2, bundle2);
            xx5 xx5Var2 = ixVar3.t;
            xx5Var2.sendMessage(xx5Var2.obtainMessage(1, i3, -1, c86Var2));
            this.e = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
