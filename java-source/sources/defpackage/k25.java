package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k25 {
    public static final k25 o;
    public static final k25 p;
    public static final k25 q;
    public static final /* synthetic */ k25[] r;

    static {
        k25 k25Var = new k25("ContinueTraversal", 0);
        o = k25Var;
        k25 k25Var2 = new k25("SkipSubtreeAndContinueTraversal", 1);
        p = k25Var2;
        k25 k25Var3 = new k25("CancelTraversal", 2);
        q = k25Var3;
        r = new k25[]{k25Var, k25Var2, k25Var3};
    }

    public static k25 valueOf(String str) {
        return (k25) Enum.valueOf(k25.class, str);
    }

    public static k25[] values() {
        return (k25[]) r.clone();
    }
}
