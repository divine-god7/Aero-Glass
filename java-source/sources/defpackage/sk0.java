package defpackage;

import java.io.File;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sk0 extends rq4 implements pg1 {
    public m93 s;
    public tk0 t;
    public long u;
    public boolean v;
    public /* synthetic */ Object w;
    public final /* synthetic */ tk0 x;
    public final /* synthetic */ long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk0(tk0 tk0Var, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.x = tk0Var;
        this.y = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((sk0) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        sk0 sk0Var = new sk0(this.x, this.y, ne0Var);
        sk0Var.w = obj;
        return sk0Var;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.ax
    public final Object t(Object obj) {
        tk0 tk0Var;
        m93 m93Var;
        long j;
        ai0 ai0Var = (ai0) this.w;
        bi0 bi0Var = bi0.o;
        boolean z = this.v;
        if (!z) {
            u42.R(obj);
            tk0Var = this.x;
            m93 m93Var2 = tk0Var.g;
            long j2 = this.y;
            this.w = ai0Var;
            this.s = m93Var2;
            this.t = tk0Var;
            this.u = j2;
            this.v = true;
            if (m93Var2.b(this) == bi0Var) {
                return bi0Var;
            }
            m93Var = m93Var2;
            j = j2;
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.u;
            tk0Var = this.t;
            m93Var = this.s;
            u42.R(obj);
        }
        try {
            if (tk0Var.f.getValue() == null) {
                tk0Var.a();
            }
            if (tk0Var.h == 0 || j - tk0Var.h >= 43200000) {
                try {
                    String a = tk0Var.b.a("https://api.frankfurter.dev/v1/latest");
                    l51 a2 = mt6.a(a);
                    if (a2 != null) {
                        tk0Var.h = j;
                        kn4 kn4Var = tk0Var.f;
                        kn4Var.getClass();
                        kn4Var.k(null, a2);
                        File file = (File) tk0Var.e.getValue();
                        String jSONObject = new JSONObject().put("fetchedAt", j).put("table", new JSONObject(a)).toString();
                        jSONObject.getClass();
                        a81.U(file, jSONObject);
                    }
                } catch (Throwable unused) {
                }
            }
            m93Var.e(null);
            return t45.a;
        } catch (Throwable th) {
            m93Var.e(null);
            throw th;
        }
    }
}
