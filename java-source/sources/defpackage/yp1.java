package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yp1 extends ah1 implements zf1 {
    public static final yp1 v = new yp1(0, SystemClock.class, "uptimeMillis", "uptimeMillis()J", 0);

    @Override // defpackage.zf1
    public final Object a() {
        return Long.valueOf(SystemClock.uptimeMillis());
    }
}
