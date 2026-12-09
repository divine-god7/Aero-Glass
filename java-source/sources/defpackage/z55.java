package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z55 {
    public static final Pattern a = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static z55 b;

    public z55(av1 av1Var) {
    }

    public final boolean a(fv fvVar) {
        return TextUtils.isEmpty(fvVar.c) || fvVar.f + fvVar.e < (System.currentTimeMillis() / 1000) + 3600;
    }
}
