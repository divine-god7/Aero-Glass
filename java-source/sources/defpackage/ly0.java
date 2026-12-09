package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ly0 implements bg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ az3 p;

    public /* synthetic */ ly0(az3 az3Var) {
        this.p = az3Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        k25 k25Var = k25.o;
        az3 az3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ny0 ny0Var = (ny0) obj;
                if (!ny0Var.B) {
                    return k25.p;
                }
                if (ny0Var.D != null) {
                    h72.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                ny0Var.D = null;
                az3Var.o = az3Var.o;
                return k25Var;
            default:
                if (!((r22) obj).E) {
                    return k25Var;
                }
                az3Var.o = false;
                return k25.q;
        }
    }

    public /* synthetic */ ly0(k44 k44Var, ny0 ny0Var, az3 az3Var) {
        this.p = az3Var;
    }
}
