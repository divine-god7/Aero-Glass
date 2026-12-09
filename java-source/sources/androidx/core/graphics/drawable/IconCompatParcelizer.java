package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.g75;
import defpackage.h75;
import defpackage.kp;
import defpackage.su3;
import defpackage.u42;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(g75 g75Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = -1;
        iconCompat.c = null;
        iconCompat.d = null;
        iconCompat.e = 0;
        iconCompat.f = 0;
        iconCompat.g = null;
        iconCompat.h = IconCompat.k;
        iconCompat.i = null;
        iconCompat.a = g75Var.f(-1, 1);
        byte[] bArr = iconCompat.c;
        if (g75Var.e(2)) {
            Parcel parcel = ((h75) g75Var).e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = g75Var.g(iconCompat.d, 3);
        iconCompat.e = g75Var.f(iconCompat.e, 4);
        iconCompat.f = g75Var.f(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) g75Var.g(iconCompat.g, 6);
        String str = iconCompat.i;
        if (g75Var.e(7)) {
            str = ((h75) g75Var).e.readString();
        }
        iconCompat.i = str;
        String str2 = iconCompat.j;
        if (g75Var.e(8)) {
            str2 = ((h75) g75Var).e.readString();
        }
        iconCompat.j = str2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable != null) {
                    iconCompat.b = parcelable;
                    return iconCompat;
                }
                kp.q("Invalid icon");
                return null;
            case u42.s /* 0 */:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.c;
                iconCompat.b = bArr3;
                iconCompat.a = 3;
                iconCompat.e = 0;
                iconCompat.f = bArr3.length;
                return iconCompat;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
            case su3.LONG_FIELD_NUMBER /* 4 */:
            case 6:
                String str3 = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str3;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, g75 g75Var) {
        g75Var.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            g75Var.j(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            g75Var.i(2);
            Parcel parcel = ((h75) g75Var).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            g75Var.k(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            g75Var.j(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            g75Var.j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            g75Var.k(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            g75Var.i(7);
            ((h75) g75Var).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            g75Var.i(8);
            ((h75) g75Var).e.writeString(str2);
        }
    }
}
