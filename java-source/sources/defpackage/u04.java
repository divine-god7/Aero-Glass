package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u04 {
    public static final u04 o;
    public static final u04 p;
    public static final u04 q;
    public static final /* synthetic */ u04[] r;

    static {
        u04 u04Var = new u04("OFF", 0);
        o = u04Var;
        u04 u04Var2 = new u04("ALL", 1);
        p = u04Var2;
        u04 u04Var3 = new u04("ONE", 2);
        q = u04Var3;
        r = new u04[]{u04Var, u04Var2, u04Var3};
    }

    public static u04 valueOf(String str) {
        return (u04) Enum.valueOf(u04.class, str);
    }

    public static u04[] values() {
        return (u04[]) r.clone();
    }
}
