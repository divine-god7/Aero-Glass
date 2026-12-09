package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class be implements zf1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ be(int i, tl3 tl3Var, pm3 pm3Var, pm3 pm3Var2, w83 w83Var, w83 w83Var2) {
        this.p = i;
        this.q = tl3Var;
        this.r = pm3Var;
        this.s = pm3Var2;
        this.t = w83Var;
        this.u = w83Var2;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        Object obj = this.u;
        Object obj2 = this.t;
        Object obj3 = this.s;
        Object obj4 = this.r;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                KeyEvent.Callback callback = (View) obj;
                callback.getClass();
                return new y75((Context) obj5, (bg1) obj4, (gh1) obj3, (w54) obj2, this.p, (wj3) callback).getLayoutNode();
            default:
                w83 w83Var = (w83) obj;
                float h = (this.p - r5.d.b.h()) - ((tl3) obj5).d.c.h();
                return new qc3((Float.floatToRawIntBits(-((((Number) w83Var.getValue()).floatValue() * h) + (((((pm3) obj3).h() * ((pm3) obj4).h()) + (r5.k().b * h)) * (((Boolean) ((w83) obj2).getValue()).booleanValue() ? -1.0f : 1.0f)))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
        }
    }

    public /* synthetic */ be(Context context, bg1 bg1Var, gh1 gh1Var, w54 w54Var, int i, View view) {
        this.q = context;
        this.r = bg1Var;
        this.s = gh1Var;
        this.t = w54Var;
        this.p = i;
        this.u = view;
    }
}
