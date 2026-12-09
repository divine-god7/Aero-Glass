package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class jn5 extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn5(Looper looper, byte b) {
        super(looper);
        switch (b) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                super(looper);
                Looper.getMainLooper();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                super(looper);
                Looper.getMainLooper();
                break;
            default:
                Looper.getMainLooper();
                break;
        }
    }
}
