package defpackage;

import android.view.KeyEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kd2 extends f53 implements jd2 {
    public bg1 C;
    public bg1 D;

    @Override // defpackage.jd2
    public final boolean j0(KeyEvent keyEvent) {
        bg1 bg1Var = this.C;
        if (bg1Var != null) {
            return ((Boolean) bg1Var.k(new gd2(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.jd2
    public final boolean l(KeyEvent keyEvent) {
        bg1 bg1Var = this.D;
        if (bg1Var != null) {
            return ((Boolean) bg1Var.k(new gd2(keyEvent))).booleanValue();
        }
        return false;
    }
}
