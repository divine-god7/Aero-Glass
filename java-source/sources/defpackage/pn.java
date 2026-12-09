package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pn {
    public static final pn o;
    public static final pn p;
    public static final pn q;
    public static final pn r;
    public static final pn s;
    public static final pn t;
    public static final /* synthetic */ pn[] u;

    static {
        pn pnVar = new pn("TYPO", 0);
        o = pnVar;
        pn pnVar2 = new pn("SUBSTRING", 1);
        p = pnVar2;
        pn pnVar3 = new pn("INITIALS", 2);
        q = pnVar3;
        pn pnVar4 = new pn("WORD_PREFIX", 3);
        r = pnVar4;
        pn pnVar5 = new pn("PREFIX", 4);
        s = pnVar5;
        pn pnVar6 = new pn("EXACT", 5);
        t = pnVar6;
        u = new pn[]{pnVar, pnVar2, pnVar3, pnVar4, pnVar5, pnVar6};
    }

    public static pn valueOf(String str) {
        return (pn) Enum.valueOf(pn.class, str);
    }

    public static pn[] values() {
        return (pn[]) u.clone();
    }
}
