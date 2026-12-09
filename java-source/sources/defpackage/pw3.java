package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pw3 {
    public static final pw3 o;
    public static final /* synthetic */ pw3[] p;

    static {
        pw3 pw3Var = new pw3("DEFAULT", 0);
        o = pw3Var;
        p = new pw3[]{pw3Var, new pw3("SIGNED", 1), new pw3("FIXED", 2)};
    }

    public static pw3 valueOf(String str) {
        return (pw3) Enum.valueOf(pw3.class, str);
    }

    public static pw3[] values() {
        return (pw3[]) p.clone();
    }
}
