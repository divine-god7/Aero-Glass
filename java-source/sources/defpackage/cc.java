package defpackage;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cc extends ContentObserver {
    public final /* synthetic */ dc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(dc dcVar, Handler handler) {
        super(handler);
        this.a = dcVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.b();
    }
}
