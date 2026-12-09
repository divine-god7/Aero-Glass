package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v04 {
    public static final v04 o;
    public static final v04 p;
    public static final /* synthetic */ v04[] q;

    static {
        v04 v04Var = new v04("Restart", 0);
        o = v04Var;
        v04 v04Var2 = new v04("Reverse", 1);
        p = v04Var2;
        q = new v04[]{v04Var, v04Var2};
    }

    public static v04 valueOf(String str) {
        return (v04) Enum.valueOf(v04.class, str);
    }

    public static v04[] values() {
        return (v04[]) q.clone();
    }
}
