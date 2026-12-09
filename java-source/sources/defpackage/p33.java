package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p33 {
    public static final p33 o;
    public static final p33 p;
    public static final /* synthetic */ p33[] q;

    static {
        p33 p33Var = new p33("Width", 0);
        o = p33Var;
        p33 p33Var2 = new p33("Height", 1);
        p = p33Var2;
        q = new p33[]{p33Var, p33Var2};
    }

    public static p33 valueOf(String str) {
        return (p33) Enum.valueOf(p33.class, str);
    }

    public static p33[] values() {
        return (p33[]) q.clone();
    }
}
