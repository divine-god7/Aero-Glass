package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qj5 extends ah1 implements zf1 {
    public final /* synthetic */ vu1 A;
    public final /* synthetic */ Context B;
    public final /* synthetic */ w83 C;
    public final /* synthetic */ b32 D;
    public final /* synthetic */ String E;
    public final /* synthetic */ jk5 v;
    public final /* synthetic */ ld1 w;
    public final /* synthetic */ y4 x;
    public final /* synthetic */ zf1 y;
    public final /* synthetic */ zf1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj5(jk5 jk5Var, ld1 ld1Var, y4 y4Var, zf1 zf1Var, zf1 zf1Var2, vu1 vu1Var, Context context, w83 w83Var, b32 b32Var, String str) {
        super(0, w70.class, "drop", "WorkspaceRoute_eaVNL3A$drop(Lcom/siddastic/launcher/feature/home/WorkspaceViewModel;Lcom/siddastic/launcher/feature/home/FolderNaming;Lcom/siddastic/launcher/core/data/analytics/Analytics;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/hapticfeedback/HapticFeedback;Landroid/content/Context;Landroidx/compose/runtime/State;Lcom/siddastic/launcher/core/designsystem/component/HudState;Ljava/lang/String;)V", 0);
        this.v = jk5Var;
        this.w = ld1Var;
        this.x = y4Var;
        this.y = zf1Var;
        this.z = zf1Var2;
        this.A = vu1Var;
        this.B = context;
        this.C = w83Var;
        this.D = b32Var;
        this.E = str;
    }

    @Override // defpackage.zf1
    public final Object a() {
        l11 b;
        jz1 jz1Var;
        jz1 jz1Var2;
        jk5 jk5Var = this.v;
        y02 y02Var = jk5Var.b;
        a01 a01Var = ((vj5) this.C.getValue()).g;
        boolean z = false;
        boolean z2 = (a01Var != null ? a01Var.c : null) != null;
        k5 k5Var = jk5Var.g;
        kn4 kn4Var = jk5Var.o;
        xy1 xy1Var = (xy1) kn4Var.getValue();
        if (xy1Var != null && (jz1Var = (jz1) y02Var.p.o.getValue()) != null) {
            cu1 cu1Var = (cu1) y02Var.q.o.getValue();
            cu1Var.getClass();
            if (!xy1Var.c() && !xy1Var.d && !(xy1Var.b instanceof k22)) {
                l11 b2 = xy1Var.b(cu1Var, new se0((byte) 23));
                k11 k11Var = b2 instanceof k11 ? (k11) b2 : null;
                if (k11Var != null && (jz1Var2 = (jz1) k11Var.a.k(jz1Var)) != null) {
                    z = !x92.j(xy1Var.d(jz1Var, cu1Var), xy1Var.d(jz1Var2, cu1Var));
                }
            }
        }
        ld1 ld1Var = this.w;
        ld1Var.getClass();
        xy1 xy1Var2 = (xy1) kn4Var.getValue();
        if (xy1Var2 == null) {
            b = null;
        } else {
            zm4 zm4Var = jk5Var.p;
            if (zm4Var != null) {
                zm4Var.e(null);
            }
            b = xy1Var2.b((cu1) y02Var.q.o.getValue(), new dm2(ld1Var, jk5Var, (byte) 26));
            if (b instanceof k11) {
                kp0.M(x92.D(jk5Var), null, new pj4(jk5Var, (k11) b, (ne0) null, (byte) 10), 3);
            } else {
                kn4Var.j(null);
            }
        }
        boolean z3 = b instanceof k11;
        if (z3 && z2) {
            this.x.a(new c5("folder_add"));
            this.y.a();
        }
        if (z) {
            this.z.a();
        }
        if (z3) {
            this.A.a(z2 ? 16 : 13);
        }
        i11 i11Var = b instanceof i11 ? (i11) b : null;
        if (i11Var != null) {
            uk ukVar = i11Var.b;
            int ordinal = i11Var.a.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    ukVar.getClass();
                    tj5.r(this.D, this.E, k5Var.j(ukVar, null));
                } else {
                    if (ordinal != 2) {
                        g24.c();
                        return null;
                    }
                    ukVar.getClass();
                    pl6.c(this.B, k5Var.m(ukVar));
                }
            }
        }
        return t45.a;
    }
}
