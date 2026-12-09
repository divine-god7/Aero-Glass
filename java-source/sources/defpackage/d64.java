package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d64 implements g64 {
    public final f44 a;
    public boolean b;
    public Bundle c;
    public final gr4 d;

    public d64(f44 f44Var, i85 i85Var) {
        f44Var.getClass();
        this.a = f44Var;
        this.d = new gr4(new e9(i85Var, (byte) 25));
    }

    @Override // defpackage.g64
    public final Bundle a() {
        Bundle m = x92.m((dm3[]) Arrays.copyOf(new dm3[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            m.putAll(bundle);
        }
        for (Map.Entry entry : ((e64) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a = ((ea0) ((a64) entry.getValue()).a.e).a();
            if (!a.isEmpty()) {
                str.getClass();
                m.putBundle(str, a);
            }
        }
        this.b = false;
        return m;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle m = this.a.m("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle m2 = x92.m((dm3[]) Arrays.copyOf(new dm3[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            m2.putAll(bundle);
        }
        if (m != null) {
            m2.putAll(m);
        }
        this.c = m2;
        this.b = true;
    }
}
