package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l35 {
    public static final l35 o;
    public static final l35 p;
    public static final l35 q;
    public static final l35 r;
    public static final /* synthetic */ l35[] s;

    static {
        l35 l35Var = new l35("SUCCESSFUL", 0);
        o = l35Var;
        l35 l35Var2 = new l35("REREGISTER", 1);
        p = l35Var2;
        l35 l35Var3 = new l35("CANCELLED", 2);
        q = l35Var3;
        l35 l35Var4 = new l35("ALREADY_SELECTED", 3);
        r = l35Var4;
        s = new l35[]{l35Var, l35Var2, l35Var3, l35Var4};
    }

    public static l35 valueOf(String str) {
        return (l35) Enum.valueOf(l35.class, str);
    }

    public static l35[] values() {
        return (l35[]) s.clone();
    }
}
