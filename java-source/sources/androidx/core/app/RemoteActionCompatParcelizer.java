package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.g75;
import defpackage.h75;
import defpackage.i75;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(g75 g75Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        i75 i75Var = remoteActionCompat.a;
        boolean z = true;
        if (g75Var.e(1)) {
            i75Var = g75Var.h();
        }
        remoteActionCompat.a = (IconCompat) i75Var;
        CharSequence charSequence = remoteActionCompat.b;
        if (g75Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((h75) g75Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (g75Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((h75) g75Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) g75Var.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (g75Var.e(5)) {
            z2 = ((h75) g75Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!g75Var.e(6)) {
            z = z3;
        } else if (((h75) g75Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, g75 g75Var) {
        g75Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        g75Var.i(1);
        g75Var.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        g75Var.i(2);
        Parcel parcel = ((h75) g75Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        g75Var.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        g75Var.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        g75Var.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        g75Var.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
