package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.AndroidRuntimeException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class pl6 {
    public static final r35 a(String str, ih1 ih1Var, int i) {
        str.getClass();
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = new r35(str);
            ih1Var.m0(P);
        }
        r35 r35Var = (r35) P;
        boolean z = (((i & 14) ^ 6) > 4 && ih1Var.f(str)) || (i & 6) == 4;
        Object P2 = ih1Var.P();
        if (z || P2 == g70Var) {
            P2 = new fj2(r35Var, str, null, (byte) 14);
            ih1Var.m0(P2);
        }
        kp0.o(r35Var, str, (pg1) P2, ih1Var);
        return r35Var;
    }

    public static final me2 b(Context context, Intent intent) {
        ActivityInfo activityInfo;
        context.getClass();
        intent.getClass();
        me2 c = c(context, intent);
        if (c == me2.q) {
            ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
            String str = (resolveActivity == null || (activityInfo = resolveActivity.activityInfo) == null) ? null : activityInfo.packageName;
            if (str != null) {
                PackageManager packageManager = context.getPackageManager();
                packageManager.getClass();
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
                if (launchIntentForPackage != null) {
                    return c(context, launchIntentForPackage);
                }
            }
        }
        return c;
    }

    public static final me2 c(Context context, Intent intent) {
        me2 me2Var = me2.q;
        context.getClass();
        intent.getClass();
        try {
            context.startActivity(intent.addFlags(268435456));
            return me2.o;
        } catch (ActivityNotFoundException unused) {
            return me2.p;
        } catch (AndroidRuntimeException | SecurityException unused2) {
            return me2Var;
        }
    }
}
