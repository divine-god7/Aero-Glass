package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.provider.Settings;
import com.siddastic.launcher.overlay.OverlayService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class aj3 {
    public static boolean a(Context context) {
        context.getClass();
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
        if (string != null) {
            ComponentName componentName = new ComponentName(context, (Class<?>) OverlayService.class);
            List K = ko4.K(string, new char[]{':'}, 6);
            if (!(K instanceof Collection) || !K.isEmpty()) {
                Iterator it = K.iterator();
                while (it.hasNext()) {
                    if (x92.j(ComponentName.unflattenFromString((String) it.next()), componentName)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean b() {
        Object k24Var;
        OverlayService overlayService = OverlayService.S;
        if (overlayService == null) {
            return false;
        }
        try {
            overlayService.disableSelf();
            k24Var = t45.a;
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        return !(k24Var instanceof k24);
    }
}
