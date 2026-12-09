package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pf1 implements hq4 {
    public final Context o;
    public final String p;
    public final c92 q;
    public final gr4 r;
    public boolean s;

    public pf1(Context context, String str, c92 c92Var) {
        c92Var.getClass();
        this.o = context;
        this.p = str;
        this.q = c92Var;
        this.r = new gr4(new e9(this, (byte) 6));
    }

    @Override // defpackage.hq4
    public final kf1 C() {
        return ((of1) this.r.getValue()).b(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        gr4 gr4Var = this.r;
        if (gr4Var.a()) {
            ((of1) gr4Var.getValue()).close();
        }
    }

    @Override // defpackage.hq4
    public final String getDatabaseName() {
        return this.p;
    }

    @Override // defpackage.hq4
    public final void setWriteAheadLoggingEnabled(boolean z) {
        gr4 gr4Var = this.r;
        if (gr4Var.a()) {
            ((of1) gr4Var.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.s = z;
    }
}
