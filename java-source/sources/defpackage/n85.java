package defpackage;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n85 implements e75 {
    public static final n85 b = new n85();
    public static final List c = w70.R("com.vivo.permissionmanager.provider.permission", "com.iqoo.secure.provider.secureprovider");

    public static Boolean e(Context context, String str) {
        Boolean bool;
        Boolean bool2;
        Iterator it = c.iterator();
        do {
            bool = null;
            if (!it.hasNext()) {
                break;
            }
            Uri parse = Uri.parse("content://" + ((String) it.next()) + "/" + str);
            parse.getClass();
            try {
                Cursor query = context.getContentResolver().query(parse, null, "pkgname = ?", new String[]{context.getPackageName()}, null);
                if (query != null) {
                    try {
                        int columnIndex = query.getColumnIndex("currentstate");
                        if (columnIndex < 0 || !query.moveToFirst()) {
                            bool2 = null;
                        } else {
                            bool2 = Boolean.valueOf(query.getInt(columnIndex) == 0);
                        }
                        query.close();
                        bool = bool2;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            kp0.w(query, th);
                            throw th2;
                        }
                    }
                }
            } catch (SQLException | IllegalArgumentException | IllegalStateException | SecurityException unused) {
            }
        } while (bool == null);
        return bool;
    }

    @Override // defpackage.e75
    public final List b(Context context) {
        context.getClass();
        return w70.R(new Intent("secure.intent.action.softPermissionDetail").setClassName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity").putExtra("packagename", context.getPackageName()), new Intent().setClassName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.PurviewTabActivity").putExtra("packagename", context.getPackageName()).putExtra("tabId", "1"), new Intent().setClassName("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.FloatWindowManager"), jm6.d(context));
    }

    @Override // defpackage.e75
    public final boolean c(String str, String str2) {
        return str.equalsIgnoreCase("vivo") || str2.equalsIgnoreCase("vivo") || str2.equalsIgnoreCase("iQOO");
    }

    @Override // defpackage.e75
    public final Boolean d(Context context) {
        Boolean e;
        context.getClass();
        if (!e75.a(this) || (e = e(context, "control_locked_screen_action")) == null) {
            return null;
        }
        boolean booleanValue = e.booleanValue();
        Boolean e2 = e(context, "start_bg_activity");
        if (e2 != null) {
            return Boolean.valueOf(booleanValue && e2.booleanValue());
        }
        return null;
    }
}
