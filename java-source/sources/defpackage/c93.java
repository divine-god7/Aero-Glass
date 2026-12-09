package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c93 {
    public static final c93 o;
    public static final /* synthetic */ c93[] p;

    static {
        c93 c93Var = new c93("Default", 0);
        o = c93Var;
        p = new c93[]{c93Var, new c93("UserInput", 1), new c93("PreventUserInput", 2)};
    }

    public static c93 valueOf(String str) {
        return (c93) Enum.valueOf(c93.class, str);
    }

    public static c93[] values() {
        return (c93[]) p.clone();
    }
}
