package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class tk6 extends cm5 implements IInterface {
    public final int e;

    public tk6(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 2);
        o35.n(bArr.length == 25);
        this.e = Arrays.hashCode(bArr);
    }

    public static byte[] M(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.cm5
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            k32 L = L();
            parcel2.writeNoException();
            i06.b(parcel2, L);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.e);
        return true;
    }

    public abstract byte[] K();

    public final k32 L() {
        return new jc3(K());
    }

    public final boolean equals(Object obj) {
        k32 L;
        if (obj instanceof tk6) {
            try {
                tk6 tk6Var = (tk6) obj;
                if (tk6Var.e == this.e && (L = tk6Var.L()) != null) {
                    return Arrays.equals(K(), (byte[]) jc3.L(L));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e;
    }
}
