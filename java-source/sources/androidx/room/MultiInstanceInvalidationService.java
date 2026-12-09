package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.p63;
import defpackage.q63;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int o;
    public final LinkedHashMap p = new LinkedHashMap();
    public final q63 q = new q63(this);
    public final p63 r = new p63(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        return this.r;
    }
}
