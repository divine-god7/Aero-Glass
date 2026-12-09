package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s92 {
    public static final s92 o;
    public static final s92 p;
    public static final /* synthetic */ s92[] q;

    static {
        s92 s92Var = new s92("Min", 0);
        o = s92Var;
        s92 s92Var2 = new s92("Max", 1);
        p = s92Var2;
        q = new s92[]{s92Var, s92Var2};
    }

    public static s92 valueOf(String str) {
        return (s92) Enum.valueOf(s92.class, str);
    }

    public static s92[] values() {
        return (s92[]) q.clone();
    }
}
