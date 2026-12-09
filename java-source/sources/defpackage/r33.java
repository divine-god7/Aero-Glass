package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r33 extends Handler {
    public boolean a;
    public final /* synthetic */ x9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r33(x9 x9Var, Looper looper) {
        super(looper);
        this.b = x9Var;
        this.a = false;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        y9 y9Var = this.b.d;
        if (this.a) {
            switch (message.what) {
                case 1:
                    a43.a(message.getData());
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    a43.a((Bundle) message.obj);
                    break;
                case 9:
                    ((Integer) message.obj).getClass();
                    y9Var.j();
                    break;
                case 11:
                    ((Boolean) message.obj).getClass();
                    break;
                case w17.c /* 12 */:
                    ((Integer) message.obj).getClass();
                    y9Var.j();
                    break;
                case 13:
                    y9Var.j();
                    break;
            }
        }
    }
}
