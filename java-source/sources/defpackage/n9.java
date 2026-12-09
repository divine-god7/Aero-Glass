package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class n9 extends ah1 implements bg1 {
    public final /* synthetic */ pp2 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(pp2 pp2Var) {
        super(1, w70.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.v = pp2Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float[] fArr = ((c33) obj).a;
        ok2 ok2Var = (ok2) this.v.F.getValue();
        if (ok2Var != null) {
            if (!ok2Var.e0()) {
                ok2Var = null;
            }
            if (ok2Var != null) {
                ok2Var.I(fArr);
            }
        }
        return t45.a;
    }
}
