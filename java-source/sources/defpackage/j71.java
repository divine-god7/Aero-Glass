package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class j71 implements h70 {
    public final File a;
    public final cc4 b;
    public final AtomicBoolean c;

    public j71(File file, cc4 cc4Var) {
        cc4Var.getClass();
        this.a = file;
        this.b = cc4Var;
        this.c = new AtomicBoolean(false);
    }

    @Override // defpackage.h70
    public final void close() {
        this.c.set(true);
    }
}
