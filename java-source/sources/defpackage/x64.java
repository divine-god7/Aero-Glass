package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x64 {
    public static final x64 o;
    public static final x64 p;
    public static final x64 q;
    public static final /* synthetic */ x64[] r;

    static {
        x64 x64Var = new x64("NETWORK_UNMETERED", 0);
        o = x64Var;
        x64 x64Var2 = new x64("DEVICE_IDLE", 1);
        p = x64Var2;
        x64 x64Var3 = new x64("DEVICE_CHARGING", 2);
        q = x64Var3;
        r = new x64[]{x64Var, x64Var2, x64Var3};
    }

    public static x64 valueOf(String str) {
        return (x64) Enum.valueOf(x64.class, str);
    }

    public static x64[] values() {
        return (x64[]) r.clone();
    }
}
