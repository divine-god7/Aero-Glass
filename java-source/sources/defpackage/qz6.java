package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qz6 extends kx6 {
    @Override // defpackage.kx6
    public final void r(Bundle bundle) {
        super.r(bundle);
        int i = bundle.getInt("error.code", -2);
        ms4 ms4Var = this.e;
        if (i != 0) {
            ms4Var.a(new g82(bundle.getInt("error.code", -2)));
        } else {
            ms4Var.b(null);
        }
    }
}
