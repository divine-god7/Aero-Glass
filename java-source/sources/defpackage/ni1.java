package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ni1 implements nn4 {
    public final z55 a;
    public final ms4 b;

    public ni1(z55 z55Var, ms4 ms4Var) {
        this.a = z55Var;
        this.b = ms4Var;
    }

    @Override // defpackage.nn4
    public final boolean a(Exception exc) {
        this.b.a(exc);
        return true;
    }

    @Override // defpackage.nn4
    public final boolean b(fv fvVar) {
        if (fvVar.b == 4 && !this.a.a(fvVar)) {
            String str = fvVar.c;
            if (str != null) {
                this.b.a.l(new wu(fvVar.e, fvVar.f, str));
                return true;
            }
            kp.t("Null token");
        }
        return false;
    }
}
