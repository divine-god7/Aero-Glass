package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ty3 implements g64 {
    public final LinkedHashSet a = new LinkedHashSet();

    public ty3(f44 f44Var) {
        f44Var.B("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.g64
    public final Bundle a() {
        Bundle m = x92.m((dm3[]) Arrays.copyOf(new dm3[0], 0));
        List N0 = v70.N0(this.a);
        m.putStringArrayList("classes_to_restore", N0 instanceof ArrayList ? (ArrayList) N0 : new ArrayList<>(N0));
        return m;
    }

    public final void b(String str) {
        this.a.add(str);
    }
}
