package defpackage;

import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class z54 implements w54, i64 {
    public final /* synthetic */ x54 o;
    public er2 p;
    public f44 q;

    public z54(x54 x54Var) {
        this.o = x54Var;
        Object f = x54Var.f("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = f instanceof Bundle ? (Bundle) f : null;
        if (bundle != null && this.q == null) {
            f44 f44Var = new f44(new h64(this, new e9(this, (byte) 26)));
            this.q = f44Var;
            f44Var.x(bundle);
        }
        x54Var.a("androidx.savedstate.SavedStateRegistry", new e9(this, (byte) 24));
    }

    @Override // defpackage.w54
    public final v54 a(String str, zf1 zf1Var) {
        return this.o.a(str, zf1Var);
    }

    @Override // defpackage.i64
    public final f44 c() {
        f44 f44Var = this.q;
        if (f44Var == null) {
            f44 f44Var2 = new f44(new h64(this, new e9(this, (byte) 26)));
            this.q = f44Var2;
            f44Var2.x(null);
            f44Var = f44Var2;
        }
        return (f44) f44Var.q;
    }

    @Override // defpackage.w54
    public final boolean d(Object obj) {
        return this.o.d(obj);
    }

    @Override // defpackage.w54
    public final Map e() {
        return this.o.e();
    }

    @Override // defpackage.w54
    public final Object f(String str) {
        return this.o.f(str);
    }

    @Override // defpackage.br2
    public final er2 h() {
        er2 er2Var = this.p;
        if (er2Var != null) {
            return er2Var;
        }
        er2 er2Var2 = new er2(this, false);
        this.p = er2Var2;
        return er2Var2;
    }
}
