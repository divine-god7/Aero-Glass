package defpackage;

import android.app.PendingIntent;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class cm5 extends Binder implements IInterface {
    public final /* synthetic */ byte d;

    public cm5(String str, byte b) {
        this.d = b;
        switch (b) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    public boolean I(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        switch (i) {
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                jm5.b(parcel);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                jm5.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                jm5.b(parcel);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                jm5.b(parcel);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                bn5 bn5Var = (bn5) jm5.a(parcel, bn5.CREATOR);
                jm5.b(parcel);
                qm5 qm5Var = (qm5) this;
                qm5Var.f.post(new m30(qm5Var, bn5Var, z, (byte) 6));
                break;
            case 9:
                jm5.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }

    public boolean J(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.d;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (this.d) {
            case u42.s /* 0 */:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return I(i, parcel, parcel2);
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                ne6 ne6Var = (ne6) this;
                byte b = 0;
                if (i != 2) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                int i3 = d06.a;
                Bundle bundle = (Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel));
                int dataAvail = parcel.dataAvail();
                if (dataAvail > 0) {
                    throw new BadParcelableException(ru3.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                o57 o57Var = ne6Var.g.a;
                if (o57Var != null) {
                    ms4 ms4Var = ne6Var.f;
                    synchronized (o57Var.f) {
                        o57Var.e.remove(ms4Var);
                    }
                    o57Var.a().post(new iv6(o57Var, b));
                }
                ne6Var.e.a("onGetLaunchReviewFlowInfo", new Object[0]);
                ne6Var.f.b(new pn5((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
                return true;
            default:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return J(i, parcel, parcel2);
        }
    }
}
