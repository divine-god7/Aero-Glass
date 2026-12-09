package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r72 {
    public final wp2 a;
    public final la b;
    public final Object c = new Object();
    public final z83 d = new z83(new mb5[16]);
    public boolean e;

    public r72(wp2 wp2Var, la laVar) {
        this.a = wp2Var;
        this.b = laVar;
    }

    public final ac3 a(EditorInfo editorInfo) {
        synchronized (this.c) {
            if (this.e) {
                return null;
            }
            qy3 a = this.a.a(editorInfo);
            iz1 iz1Var = new iz1(this, (byte) 4);
            ac3 bc3Var = Build.VERSION.SDK_INT >= 34 ? new bc3(a, iz1Var) : new ac3(a, iz1Var);
            this.d.b(new mb5(bc3Var));
            return bc3Var;
        }
    }

    public final boolean b() {
        return !this.e;
    }
}
