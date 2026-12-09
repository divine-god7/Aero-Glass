package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ja2 {
    public static final ja2 o;
    public static final ja2 p;
    public static final ja2 q;
    public static final ja2 r;
    public static final /* synthetic */ ja2[] s;

    static {
        ja2 ja2Var = new ja2("IGNORED", 0);
        o = ja2Var;
        ja2 ja2Var2 = new ja2("SCHEDULED", 1);
        p = ja2Var2;
        ja2 ja2Var3 = new ja2("DEFERRED", 2);
        q = ja2Var3;
        ja2 ja2Var4 = new ja2("IMMINENT", 3);
        r = ja2Var4;
        s = new ja2[]{ja2Var, ja2Var2, ja2Var3, ja2Var4};
    }

    public static ja2 valueOf(String str) {
        return (ja2) Enum.valueOf(ja2.class, str);
    }

    public static ja2[] values() {
        return (ja2[]) s.clone();
    }
}
