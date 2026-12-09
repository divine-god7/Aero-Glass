package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fb3 {
    public static final fb3 o;
    public static final fb3 p;
    public static final /* synthetic */ fb3[] q;

    static {
        fb3 fb3Var = new fb3("Min", 0);
        o = fb3Var;
        fb3 fb3Var2 = new fb3("Max", 1);
        p = fb3Var2;
        q = new fb3[]{fb3Var, fb3Var2};
    }

    public static fb3 valueOf(String str) {
        return (fb3) Enum.valueOf(fb3.class, str);
    }

    public static fb3[] values() {
        return (fb3[]) q.clone();
    }
}
