package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wg {
    public static final wg o;
    public static final wg p;
    public static final wg q;
    public static final wg r;
    public static final wg s;
    public static final wg t;
    public static final wg u;
    public static final /* synthetic */ wg[] v;

    static {
        wg wgVar = new wg("Paragraph", 0);
        o = wgVar;
        wg wgVar2 = new wg("Span", 1);
        p = wgVar2;
        wg wgVar3 = new wg("VerbatimTts", 2);
        q = wgVar3;
        wg wgVar4 = new wg("Url", 3);
        r = wgVar4;
        wg wgVar5 = new wg("Link", 4);
        s = wgVar5;
        wg wgVar6 = new wg("Clickable", 5);
        t = wgVar6;
        wg wgVar7 = new wg("String", 6);
        u = wgVar7;
        v = new wg[]{wgVar, wgVar2, wgVar3, wgVar4, wgVar5, wgVar6, wgVar7};
    }

    public static wg valueOf(String str) {
        return (wg) Enum.valueOf(wg.class, str);
    }

    public static wg[] values() {
        return (wg[]) v.clone();
    }
}
