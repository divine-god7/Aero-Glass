package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x9 implements IBinder.DeathRecipient {
    public final q33 a = new q33(this);
    public r33 b;
    public s33 c;
    public final /* synthetic */ y9 d;

    public x9(y9 y9Var) {
        this.d = y9Var;
    }

    public final void a(int i, Object obj, Bundle bundle) {
        r33 r33Var = this.b;
        if (r33Var != null) {
            Message obtainMessage = r33Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void b(Handler handler) {
        if (handler != null) {
            r33 r33Var = new r33(this, handler.getLooper());
            this.b = r33Var;
            r33Var.a = true;
        } else {
            r33 r33Var2 = this.b;
            if (r33Var2 != null) {
                r33Var2.a = false;
                r33Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        a(8, null, null);
    }
}
