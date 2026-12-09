package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class gs6 {
    public static final m7 a(String str) {
        return new m7(ux5.I(str));
    }

    public static final String[] b(ee0 ee0Var) {
        ee0Var.getClass();
        return (String[]) ((m7) ee0Var).b.toArray(new String[0]);
    }

    public static String c(Context context, String str) {
        o35.t(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str)) {
            str = ur6.b(context);
        }
        int identifier = resources.getIdentifier("google_app_id", "string", str);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    public static String d(String str, String[] strArr, String[] strArr2) {
        int min = Math.min(strArr.length, strArr2.length);
        for (int i = 0; i < min; i++) {
            String str2 = strArr[i];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i];
            }
        }
        return null;
    }
}
