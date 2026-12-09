package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pk0 {
    public static final pk0 o;
    public static final pk0 p;
    public static final pk0 q;
    public static final /* synthetic */ pk0[] r;

    static {
        pk0 pk0Var = new pk0("CROSSED", 0);
        o = pk0Var;
        pk0 pk0Var2 = new pk0("NOT_CROSSED", 1);
        p = pk0Var2;
        pk0 pk0Var3 = new pk0("COLLAPSED", 2);
        q = pk0Var3;
        r = new pk0[]{pk0Var, pk0Var2, pk0Var3};
    }

    public static pk0 valueOf(String str) {
        return (pk0) Enum.valueOf(pk0.class, str);
    }

    public static pk0[] values() {
        return (pk0[]) r.clone();
    }
}
