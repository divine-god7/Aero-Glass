package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dh4 extends ft1 {
    public final boolean N;
    public final sh O;
    public final Bundle P;
    public final Integer Q;

    public dh4(Context context, Looper looper, sh shVar, Bundle bundle, kt1 kt1Var, lt1 lt1Var) {
        super(context, looper, 44, shVar, kt1Var, lt1Var);
        this.N = true;
        this.O = shVar;
        this.P = bundle;
        this.Q = (Integer) shVar.f;
    }

    @Override // defpackage.ix, defpackage.bh
    public final boolean j() {
        return this.N;
    }

    @Override // defpackage.ix
    public final Bundle q() {
        sh shVar = this.O;
        boolean equals = this.q.getPackageName().equals((String) shVar.c);
        Bundle bundle = this.P;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) shVar.c);
        }
        return bundle;
    }
}
