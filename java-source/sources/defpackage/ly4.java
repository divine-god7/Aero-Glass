package defpackage;

import android.content.Context;
import android.text.format.DateFormat;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ly4 {
    public static final t11 a = new t11(new sr3((byte) 17), (byte) 1);
    public static final t11 b = new t11(new sr3((byte) 18), (byte) 1);

    public static final t11 a() {
        return a;
    }

    public static final boolean b(ih1 ih1Var) {
        return c((Context) ih1Var.j(e7.b), (Boolean) ih1Var.j(a));
    }

    public static final boolean c(Context context, Boolean bool) {
        context.getClass();
        return bool != null ? bool.booleanValue() : DateFormat.is24HourFormat(context);
    }
}
