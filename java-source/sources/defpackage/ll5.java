package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ll5 implements gr2, yg1 {
    public final /* synthetic */ fc0 o;

    public ll5(fc0 fc0Var) {
        this.o = fc0Var;
    }

    @Override // defpackage.yg1
    public final lg1 a() {
        return new ah1(1, this.o, fc0.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof gr2) && (obj instanceof yg1)) {
            return a().equals(((yg1) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
