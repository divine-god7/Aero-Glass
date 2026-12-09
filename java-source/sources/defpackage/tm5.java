package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tm5 extends jn5 {
    public final Context a;
    public final /* synthetic */ it1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm5(it1 it1Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 0);
        this.b = it1Var;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i);
            return;
        }
        int i2 = jt1.a;
        it1 it1Var = this.b;
        Context context = this.a;
        int b = it1Var.b(context, i2);
        int i3 = ot1.e;
        if (b == 1 || b == 2 || b == 3 || b == 9) {
            Intent a = it1Var.a(b, context, "n");
            it1Var.f(context, b, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
