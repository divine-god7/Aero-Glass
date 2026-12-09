package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xn6 implements Runnable {
    public final /* synthetic */ String o;
    public final /* synthetic */ String p;
    public final /* synthetic */ long q;
    public final /* synthetic */ long r;
    public final /* synthetic */ Bundle s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ mr6 w;

    public xn6(mr6 mr6Var, String str, String str2, long j, long j2, Bundle bundle, boolean z, boolean z2, boolean z3) {
        this.o = str;
        this.p = str2;
        this.q = j;
        this.r = j2;
        this.s = bundle;
        this.t = z;
        this.u = z2;
        this.v = z3;
        this.w = mr6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.w.e0(this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v);
    }
}
