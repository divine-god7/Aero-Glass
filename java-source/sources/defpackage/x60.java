package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x60 {
    public static final x60 o;
    public static final /* synthetic */ x60[] p;

    /* JADX INFO: Fake field, exist only in values array */
    x60 EF0;

    static {
        x60 x60Var = new x60("UNKNOWN", 0);
        x60 x60Var2 = new x60("ANDROID_FIREBASE", 1);
        o = x60Var2;
        p = new x60[]{x60Var, x60Var2};
    }

    public static x60 valueOf(String str) {
        return (x60) Enum.valueOf(x60.class, str);
    }

    public static x60[] values() {
        return (x60[]) p.clone();
    }
}
