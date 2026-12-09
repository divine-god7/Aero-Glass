package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o51 implements dx3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ o51(byte b) {
        this.a = b;
    }

    @Override // defpackage.cx3
    public final Object get() {
        switch (this.a) {
            case u42.s /* 0 */:
                return new ru1(Executors.newSingleThreadExecutor());
            default:
                av1 av1Var = new av1((byte) 26);
                HashMap hashMap = new HashMap();
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    kp.t("Null flags");
                    return null;
                }
                hashMap.put(jv3.o, new iv(30000L, 86400000L, set));
                if (set == null) {
                    kp.t("Null flags");
                    return null;
                }
                hashMap.put(jv3.q, new iv(1000L, 86400000L, set));
                if (set == null) {
                    kp.t("Null flags");
                    return null;
                }
                Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(x64.p)));
                if (unmodifiableSet == null) {
                    kp.t("Null flags");
                    return null;
                }
                hashMap.put(jv3.p, new iv(86400000L, 86400000L, unmodifiableSet));
                if (hashMap.keySet().size() >= jv3.values().length) {
                    new HashMap();
                    return new hv(av1Var, hashMap);
                }
                kp.w("Not all priorities have been configured");
                return null;
        }
    }
}
