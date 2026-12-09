package defpackage;

import android.view.ActionMode;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rc implements rt4 {
    public final View a;
    public final bg1 b;
    public final zf1 c;
    public final i93 d = new i93();
    public final xj4 e = new xj4(new jc(this, 0));
    public final jc f = new jc(this, 1);
    public final jc g = new jc(this, 2);
    public ActionMode h;
    public oc i;
    public Runnable j;

    public rc(View view, bg1 bg1Var, zf1 zf1Var) {
        this.a = view;
        this.b = bg1Var;
        this.c = zf1Var;
    }

    @Override // defpackage.rt4
    public final Object a(ht4 ht4Var, rq4 rq4Var) {
        ne0 ne0Var = null;
        byte b = 0;
        qc qcVar = new qc(this, ht4Var, ne0Var, b);
        i93 i93Var = this.d;
        i93Var.getClass();
        Object o = n63.o(new g93(i93Var, qcVar, ne0Var, b), rq4Var);
        return o == bi0.o ? o : t45.a;
    }
}
