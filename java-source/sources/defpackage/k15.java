package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class k15 {
    public static final k15 o;
    public static final k15 p;
    public static final /* synthetic */ k15[] q;

    static {
        k15 k15Var = new k15("DEFERRED", 0);
        o = k15Var;
        k15 k15Var2 = new k15("IMMEDIATE", 1);
        p = k15Var2;
        q = new k15[]{k15Var, k15Var2, new k15("EXCLUSIVE", 2)};
    }

    public static k15 valueOf(String str) {
        return (k15) Enum.valueOf(k15.class, str);
    }

    public static k15[] values() {
        return (k15[]) q.clone();
    }
}
