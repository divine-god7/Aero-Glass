package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hn5 extends cm5 implements IInterface {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ms4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn5(ms4 ms4Var, byte b) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", (byte) 0);
        this.e = b;
        this.f = ms4Var;
    }

    @Override // defpackage.cm5
    public final boolean I(int i, Parcel parcel, Parcel parcel2) {
        ms4 ms4Var = this.f;
        byte b = this.e;
        if (i == 1) {
            Status status = (Status) jm5.a(parcel, Status.CREATOR);
            n53 n53Var = (n53) jm5.a(parcel, n53.CREATOR);
            jm5.b(parcel);
            switch (b) {
                case u42.s /* 0 */:
                    bh6.a(status, n53Var, ms4Var);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        if (i == 2) {
            Status status2 = (Status) jm5.a(parcel, Status.CREATOR);
            p53 p53Var = (p53) jm5.a(parcel, p53.CREATOR);
            jm5.b(parcel);
            switch (b) {
                case 1:
                    bh6.a(status2, p53Var, ms4Var);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        if (i == 3) {
            jm5.b(parcel);
            throw new UnsupportedOperationException();
        }
        if (i != 4) {
            return false;
        }
        jm5.b(parcel);
        throw new UnsupportedOperationException();
    }
}
