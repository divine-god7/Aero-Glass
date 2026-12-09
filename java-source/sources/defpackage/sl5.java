package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sl5 implements e75 {
    public static final sl5 b = new sl5();

    public static Integer e(AppOpsManager appOpsManager, int i, String str) {
        try {
            Class cls = Integer.TYPE;
            Object invoke = AppOpsManager.class.getMethod("checkOpNoThrow", cls, cls, String.class).invoke(appOpsManager, Integer.valueOf(i), Integer.valueOf(Process.myUid()), str);
            if (invoke instanceof Integer) {
                return (Integer) invoke;
            }
            return null;
        } catch (ReflectiveOperationException | SecurityException unused) {
            return null;
        }
    }

    @Override // defpackage.e75
    public final List b(Context context) {
        context.getClass();
        return w70.R(new Intent("miui.intent.action.APP_PERM_EDITOR").setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity").putExtra("extra_pkgname", context.getPackageName()), new Intent("miui.intent.action.APP_PERM_EDITOR").setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity").putExtra("extra_pkgname", context.getPackageName()), new Intent("miui.intent.action.APP_PERM_EDITOR").putExtra("extra_pkgname", context.getPackageName()), jm6.d(context));
    }

    @Override // defpackage.e75
    public final boolean c(String str, String str2) {
        return str.equalsIgnoreCase("Xiaomi");
    }

    @Override // defpackage.e75
    public final Boolean d(Context context) {
        AppOpsManager appOpsManager;
        context.getClass();
        if (!e75.a(this) || (appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class)) == null) {
            return null;
        }
        String packageName = context.getPackageName();
        packageName.getClass();
        Integer e = e(appOpsManager, 10020, packageName);
        if (e == null) {
            return null;
        }
        int intValue = e.intValue();
        String packageName2 = context.getPackageName();
        packageName2.getClass();
        Integer e2 = e(appOpsManager, 10021, packageName2);
        if (e2 != null) {
            return Boolean.valueOf(intValue == 0 && e2.intValue() == 0);
        }
        return null;
    }
}
