package defpackage;

import com.google.android.play.core.install.zza;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cs3 implements h82 {
    public final /* synthetic */ ks3 a;

    public /* synthetic */ cs3(ks3 ks3Var) {
        this.a = ks3Var;
    }

    public final void a(zza zzaVar) {
        ks3 ks3Var = this.a;
        kn4 kn4Var = ks3Var.d;
        int i = zzaVar.a;
        gs3 gs3Var = gs3.a;
        Float f = null;
        Object fs3Var = null;
        if (i == 1 || i == 2) {
            long j = zzaVar.c;
            Long valueOf = Long.valueOf(j);
            if (j <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                f = Float.valueOf(zzaVar.b / valueOf.longValue());
            }
            fs3Var = new fs3(f);
        } else if (i == 11) {
            fs3Var = gs3Var;
        }
        kn4Var.j(fs3Var);
        if (x92.j(kn4Var.getValue(), gs3Var) && ks3Var.h) {
            ks3Var.a.a();
        }
    }
}
