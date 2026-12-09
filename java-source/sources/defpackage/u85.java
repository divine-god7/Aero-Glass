package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u85 {
    public static final u85 o;
    public static final u85 p;
    public static final u85 q;
    public static final /* synthetic */ u85[] r;

    static {
        u85 u85Var = new u85("HIDDEN", 0);
        o = u85Var;
        u85 u85Var2 = new u85("WIDE", 1);
        p = u85Var2;
        u85 u85Var3 = new u85("SLIM", 2);
        q = u85Var3;
        r = new u85[]{u85Var, u85Var2, u85Var3};
    }

    public static u85 valueOf(String str) {
        return (u85) Enum.valueOf(u85.class, str);
    }

    public static u85[] values() {
        return (u85[]) r.clone();
    }
}
