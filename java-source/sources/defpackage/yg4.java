package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yg4 {
    public static final /* synthetic */ yg4[] o;
    public static final /* synthetic */ x41 p;

    static {
        yg4[] yg4VarArr = {new yg4("FLASHLIGHT", 0), new yg4("DO_NOT_DISTURB", 1), new yg4("WIFI", 2), new yg4("BLUETOOTH", 3)};
        o = yg4VarArr;
        p = new x41(yg4VarArr);
    }

    public static yg4 valueOf(String str) {
        return (yg4) Enum.valueOf(yg4.class, str);
    }

    public static yg4[] values() {
        return (yg4[]) o.clone();
    }
}
