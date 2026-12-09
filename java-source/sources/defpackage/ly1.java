package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ly1 extends ah1 implements zf1 {
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly1(y4 y4Var, Context context, w83 w83Var, byte b) {
        super(0, w70.class, "askVendor", "HomeRoute$askVendor(Lcom/siddastic/launcher/core/data/analytics/Analytics;Landroid/content/Context;Landroidx/compose/runtime/MutableState;)V", 0);
        this.v = b;
        switch (b) {
            case 1:
                this.w = y4Var;
                this.x = context;
                this.y = w83Var;
                super(0, w70.class, "askKeepRunning", "HomeRoute$askKeepRunning(Lcom/siddastic/launcher/core/data/analytics/Analytics;Landroid/content/Context;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            default:
                this.w = y4Var;
                this.x = context;
                this.y = w83Var;
                break;
        }
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.v;
        t45 t45Var = t45.a;
        Object obj = this.y;
        Object obj2 = this.x;
        Object obj3 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                qy1.c((y4) obj3, (Context) obj2, (w83) obj);
                return t45Var;
            case 1:
                qy1.b((y4) obj3, (Context) obj2, (w83) obj);
                return t45Var;
            default:
                return p00.e1((p00) obj3, (cb3) obj2, (v5) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly1(p00 p00Var, cb3 cb3Var, v5 v5Var) {
        super(0, w70.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.v = (byte) 2;
        this.w = p00Var;
        this.x = cb3Var;
        this.y = v5Var;
    }
}
