package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s33 extends Binder implements IInterface {
    public final WeakReference d;

    public s33(x9 x9Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.d = new WeakReference(x9Var);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        switch (i) {
            case 1:
                String readString = parcel.readString();
                Bundle bundle = (Bundle) o07.a(parcel, Bundle.CREATOR);
                x9 x9Var = (x9) this.d.get();
                if (x9Var != null) {
                    x9Var.a(1, readString, bundle);
                }
                return true;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                throw new AssertionError();
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                PlaybackStateCompat playbackStateCompat = (PlaybackStateCompat) o07.a(parcel, PlaybackStateCompat.CREATOR);
                x9 x9Var2 = (x9) this.d.get();
                if (x9Var2 != null) {
                    x9Var2.a(2, playbackStateCompat, null);
                }
                return true;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                throw new AssertionError();
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                throw new AssertionError();
            case 6:
                throw new AssertionError();
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                throw new AssertionError();
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                throw new AssertionError();
            case 9:
                int readInt = parcel.readInt();
                x9 x9Var3 = (x9) this.d.get();
                if (x9Var3 != null) {
                    x9Var3.a(9, Integer.valueOf(readInt), null);
                }
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                x9 x9Var4 = (x9) this.d.get();
                if (x9Var4 != null) {
                    x9Var4.a(11, Boolean.valueOf(z), null);
                }
                return true;
            case w17.c /* 12 */:
                int readInt2 = parcel.readInt();
                x9 x9Var5 = (x9) this.d.get();
                if (x9Var5 != null) {
                    x9Var5.a(12, Integer.valueOf(readInt2), null);
                }
                return true;
            case 13:
                x9 x9Var6 = (x9) this.d.get();
                if (x9Var6 != null) {
                    x9Var6.a(13, null, null);
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
