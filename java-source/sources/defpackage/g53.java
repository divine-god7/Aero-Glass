package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public interface g53 {
    Object a(pg1 pg1Var, Object obj);

    boolean b(bg1 bg1Var);

    default g53 f(g53 g53Var) {
        return g53Var == d53.a ? this : new j90(this, g53Var);
    }
}
