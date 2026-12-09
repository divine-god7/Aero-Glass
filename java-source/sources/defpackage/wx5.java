package defpackage;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wx5 implements Callable {
    public static final /* synthetic */ wx5 b = new wx5(0);
    public static final /* synthetic */ wx5 c = new wx5(1);
    public static final /* synthetic */ wx5 d = new wx5(2);
    public final /* synthetic */ byte a;

    public /* synthetic */ wx5(byte b2) {
        this.a = b2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case u42.s /* 0 */:
                rv0 rv0Var = b53.s;
                return null;
            case 1:
                lv6 lv6Var = new lv6("internal.platform", (byte) 4);
                lv6Var.p.put("getVersion", new lv6("getVersion", (byte) 3));
                return lv6Var;
            default:
                return null;
        }
    }
}
