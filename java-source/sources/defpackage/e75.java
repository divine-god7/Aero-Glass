package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public interface e75 {
    public static final d75 a = d75.a;

    static /* synthetic */ boolean a(e75 e75Var) {
        String str = Build.MANUFACTURER;
        str.getClass();
        String str2 = Build.BRAND;
        str2.getClass();
        return e75Var.c(str, str2);
    }

    List b(Context context);

    boolean c(String str, String str2);

    Boolean d(Context context);
}
