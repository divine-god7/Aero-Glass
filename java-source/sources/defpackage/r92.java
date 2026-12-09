package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r92 {
    public static final r92 o;
    public static final r92 p;
    public static final /* synthetic */ r92[] q;

    static {
        r92 r92Var = new r92("Min", 0);
        o = r92Var;
        r92 r92Var2 = new r92("Max", 1);
        p = r92Var2;
        q = new r92[]{r92Var, r92Var2};
    }

    public static r92 valueOf(String str) {
        return (r92) Enum.valueOf(r92.class, str);
    }

    public static r92[] values() {
        return (r92[]) q.clone();
    }
}
