package defpackage;

import android.os.Debug;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ze2 extends ah1 implements zf1 {
    public static final ze2 v = new ze2(0, Debug.class, "isDebuggerConnected", "isDebuggerConnected()Z", 0);

    @Override // defpackage.zf1
    public final Object a() {
        return Boolean.valueOf(Debug.isDebuggerConnected());
    }
}
