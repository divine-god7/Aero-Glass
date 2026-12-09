package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class t51 implements zw3 {
    public final /* synthetic */ byte a;

    @Override // defpackage.zw3
    public final Object get() {
        switch (this.a) {
            case u42.s /* 0 */:
                zl2 zl2Var = ExecutorsRegistrar.a;
                StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                detectNetwork.detectResourceMismatches();
                detectNetwork.detectUnbufferedIo();
                return new nr0(Executors.newFixedThreadPool(4, new el0("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 1:
                zl2 zl2Var2 = ExecutorsRegistrar.a;
                return new nr0(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new el0("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                zl2 zl2Var3 = ExecutorsRegistrar.a;
                return new nr0(Executors.newCachedThreadPool(new el0("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                zl2 zl2Var4 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new el0("Firebase Scheduler", 0, null));
            default:
                return null;
        }
    }
}
