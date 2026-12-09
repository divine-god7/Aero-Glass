package defpackage;

import android.view.autofill.AutofillValue;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u05 extends v60 {
    public boolean Z;
    public ye0 a0;
    public final vf3 b0;

    public u05(boolean z, boolean z2, t34 t34Var, ye0 ye0Var) {
        super(null, true, z2, null, t34Var, new bd0(ye0Var, z, (byte) 5));
        this.Z = z;
        this.a0 = ye0Var;
        this.b0 = new vf3(this, (byte) 17);
    }

    @Override // defpackage.v
    public final void h1(hb4 hb4Var) {
        eb4.n(hb4Var, this.Z ? v05.o : v05.p);
        l7 l7Var = o63.r;
        gb4 gb4Var = db4.r;
        ad2[] ad2VarArr = eb4.a;
        ad2 ad2Var = ad2VarArr[9];
        gb4Var.getClass();
        hb4Var.b(gb4Var, l7Var);
        l8 l8Var = new l8(AutofillValue.forToggle(this.Z));
        gb4 gb4Var2 = db4.s;
        ad2 ad2Var2 = ad2VarArr[10];
        gb4Var2.getClass();
        hb4Var.b(gb4Var2, l8Var);
        hb4Var.b(sa4.h, new r1(null, new fa4(hb4Var, (byte) 12)));
    }
}
