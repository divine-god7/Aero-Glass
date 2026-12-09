package defpackage;

import android.os.Parcel;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r91 implements k04 {
    public String o;

    public r91(String str) {
        this.o = ru3.n("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat(str);
    }

    public static String c(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return ru3.o(str, " : ", str2);
    }

    public void a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", c(this.o, str, objArr));
        }
    }

    @Override // defpackage.k04
    public void accept(Object obj, Object obj2) {
        int i = ju6.j;
        ot6 ot6Var = new ot6((ms4) obj2);
        zu6 zu6Var = (zu6) ((cv6) obj).s();
        String str = this.o;
        Parcel I = zu6Var.I();
        gz5.c(I, ot6Var);
        I.writeString(str);
        I.writeString("");
        I.writeString(null);
        zu6Var.K(I, 11);
    }

    public void b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            Log.w("PlayCore", c(this.o, str, objArr));
        }
    }

    public /* synthetic */ r91(String str, boolean z) {
        this.o = str;
    }
}
