package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class we5 extends ve5 {
    public we5(ff5 ff5Var, WindowInsets windowInsets) {
        super(ff5Var, windowInsets);
    }

    @Override // defpackage.cf5
    public ff5 a() {
        return ff5.c(this.c.consumeDisplayCutout(), null);
    }

    @Override // defpackage.ue5, defpackage.cf5
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof we5)) {
            return false;
        }
        we5 we5Var = (we5) obj;
        return Objects.equals(this.c, we5Var.c) && Objects.equals(this.g, we5Var.g) && ue5.L(this.h, we5Var.h);
    }

    @Override // defpackage.cf5
    public xw0 h() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new xw0(displayCutout);
    }

    @Override // defpackage.cf5
    public int hashCode() {
        return this.c.hashCode();
    }

    public we5(ff5 ff5Var, we5 we5Var) {
        super(ff5Var, we5Var);
    }
}
