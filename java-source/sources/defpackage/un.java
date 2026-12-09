package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class un {
    public static final un o;
    public static final un p;
    public static final un q;
    public static final un r;
    public static final /* synthetic */ un[] s;
    public static final /* synthetic */ x41 t;

    static {
        un unVar = new un("READY", 0);
        o = unVar;
        un unVar2 = new un("SUSPENDED", 1);
        p = unVar2;
        un unVar3 = new un("ARCHIVED", 2);
        q = unVar3;
        un unVar4 = new un("INSTALLING", 3);
        r = unVar4;
        un[] unVarArr = {unVar, unVar2, unVar3, unVar4};
        s = unVarArr;
        t = new x41(unVarArr);
    }

    public static un valueOf(String str) {
        return (un) Enum.valueOf(un.class, str);
    }

    public static un[] values() {
        return (un[]) s.clone();
    }
}
