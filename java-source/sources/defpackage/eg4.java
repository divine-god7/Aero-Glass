package defpackage;

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class eg4 {
    public static final z90 b;
    public final Context a;

    static {
        y90 b2 = z90.b(eg4.class);
        b2.a(yu0.b(w43.class));
        b2.a(yu0.b(Context.class));
        b2.f = o63.C;
        b = b2.b();
    }

    public eg4(Context context) {
        this.a = context;
    }

    public final synchronized String a() {
        String string = this.a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        this.a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }
}
