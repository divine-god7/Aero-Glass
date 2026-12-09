package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c06 extends ResultReceiver {
    public final /* synthetic */ ms4 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c06(Handler handler, ms4 ms4Var) {
        super(handler);
        this.o = ms4Var;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        this.o.b(null);
    }
}
