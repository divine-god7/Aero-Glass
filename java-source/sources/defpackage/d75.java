package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d75 {
    public static final /* synthetic */ d75 a = new d75();
    public static final List b = w70.R(sl5.b, n85.b);

    public static e75 a(d75 d75Var) {
        Object obj;
        String str = Build.MANUFACTURER;
        str.getClass();
        String str2 = Build.BRAND;
        str2.getClass();
        d75Var.getClass();
        Iterator it = b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((e75) obj).c(str, str2)) {
                break;
            }
        }
        return (e75) obj;
    }

    public final Boolean b(Context context) {
        context.getClass();
        e75 a2 = a(this);
        if (a2 != null) {
            return a2.d(context);
        }
        return null;
    }

    public final List c(Context context) {
        context.getClass();
        e75 a2 = a(this);
        return a2 != null ? a2.b(context) : w70.Q(jm6.d(context));
    }
}
