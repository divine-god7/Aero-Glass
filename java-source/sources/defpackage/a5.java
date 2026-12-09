package defpackage;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a5 implements z4 {
    public static volatile a5 c;
    public final AppMeasurementSdk a;
    public final ConcurrentHashMap b;

    public a5(AppMeasurementSdk appMeasurementSdk) {
        o35.t(appMeasurementSdk);
        this.a = appMeasurementSdk;
        this.b = new ConcurrentHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [lx5] */
    public final av6 a(String str, c23 c23Var) {
        k44 k44Var;
        if (!e06.c.contains(str)) {
            boolean isEmpty = str.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.b;
            if (isEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) {
                boolean equals = "fiam".equals(str);
                AppMeasurementSdk appMeasurementSdk = this.a;
                if (equals) {
                    k44Var = new lx5(appMeasurementSdk, c23Var);
                } else if ("clx".equals(str)) {
                    k44 k44Var2 = new k44();
                    k44Var2.o = c23Var;
                    appMeasurementSdk.a(new y26(k44Var2, (byte) 1));
                    k44Var = k44Var2;
                } else {
                    k44Var = null;
                }
                if (k44Var != null) {
                    concurrentHashMap.put(str, k44Var);
                    return new av6((byte) 13);
                }
            }
        }
        return null;
    }
}
