package defpackage;

import android.os.Looper;
import java.util.Random;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e61 extends ThreadLocal {
    public final /* synthetic */ byte a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case u42.s /* 0 */:
                return new Random();
            case 1:
                return new Random();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                sq5 sq5Var = new sq5();
                sq5Var.o = 0;
                return sq5Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return 0L;
            default:
                Thread.currentThread();
                if (bj6.b == null) {
                    bj6.b = Looper.getMainLooper().getThread();
                }
                s77 s77Var = new s77();
                s77Var.a = false;
                s77Var.b = null;
                Thread currentThread = Thread.currentThread();
                WeakHashMap weakHashMap = i77.b;
                synchronized (weakHashMap) {
                    weakHashMap.put(currentThread, s77Var);
                }
                return s77Var;
        }
    }
}
