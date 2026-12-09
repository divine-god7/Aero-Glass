package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class j36 {
    public static Bundle a(Parcel parcel, int i) {
        int o = o(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (o == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + o);
        return readBundle;
    }

    public static byte[] b(Parcel parcel, int i) {
        int o = o(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (o == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + o);
        return createByteArray;
    }

    public static byte[][] c(Parcel parcel, int i) {
        int o = o(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (o == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        byte[][] bArr = new byte[readInt][];
        for (int i2 = 0; i2 < readInt; i2++) {
            bArr[i2] = parcel.createByteArray();
        }
        parcel.setDataPosition(dataPosition + o);
        return bArr;
    }

    public static int[] d(Parcel parcel, int i) {
        int o = o(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (o == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + o);
        return createIntArray;
    }

    public static Parcelable e(Parcel parcel, int i, Parcelable.Creator creator) {
        int o = o(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (o == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + o);
        return parcelable;
    }

    public static String f(Parcel parcel, int i) {
        int o = o(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (o == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + o);
        return readString;
    }

    public static Object[] g(Parcel parcel, int i, Parcelable.Creator creator) {
        int o = o(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (o == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + o);
        return createTypedArray;
    }

    public static ArrayList h(Parcel parcel, int i, Parcelable.Creator creator) {
        int o = o(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (o == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + o);
        return createTypedArrayList;
    }

    public static void i(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new q54(ge.h(i, "Overread allowed size end=", new StringBuilder(String.valueOf(i).length() + 26)), parcel);
        }
    }

    public static final g53 j(g53 g53Var, bg1 bg1Var) {
        return g53Var.f(new id2(null, bg1Var));
    }

    public static boolean k(Parcel parcel, int i) {
        r(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder l(Parcel parcel, int i) {
        int o = o(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (o == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + o);
        return readStrongBinder;
    }

    public static int m(Parcel parcel, int i) {
        r(parcel, i, 4);
        return parcel.readInt();
    }

    public static long n(Parcel parcel, int i) {
        r(parcel, i, 8);
        return parcel.readLong();
    }

    public static int o(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void p(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + o(parcel, i));
    }

    public static int q(Parcel parcel) {
        int readInt = parcel.readInt();
        int o = o(parcel, readInt);
        char c = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new q54("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
        }
        int i = o + dataPosition;
        if (i >= dataPosition && i <= parcel.dataSize()) {
            return i;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataPosition).length() + 32 + String.valueOf(i).length());
        sb.append("Size read is invalid start=");
        sb.append(dataPosition);
        sb.append(" end=");
        sb.append(i);
        throw new q54(sb.toString(), parcel);
    }

    public static void r(Parcel parcel, int i, int i2) {
        int o = o(parcel, i);
        if (o == i2) {
            return;
        }
        String hexString = Integer.toHexString(o);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(o).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(o);
        throw new q54(yk2.f(sb, " (0x", hexString, ")"), parcel);
    }

    public static void s(Parcel parcel, int i, int i2) {
        if (i == i2) {
            return;
        }
        String hexString = Integer.toHexString(i);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(i);
        throw new q54(yk2.f(sb, " (0x", hexString, ")"), parcel);
    }
}
