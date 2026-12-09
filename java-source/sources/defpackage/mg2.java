package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mg2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ String u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mg2(String str, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = str;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        m83 m83Var = (m83) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((mg2) r(ne0Var, m83Var)).t(t45Var);
                break;
            case 1:
                ((mg2) r(ne0Var, m83Var)).t(t45Var);
                break;
            default:
                ((mg2) r(ne0Var, m83Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                mg2 mg2Var = new mg2(this.u, ne0Var, (byte) 0);
                mg2Var.t = obj;
                return mg2Var;
            case 1:
                mg2 mg2Var2 = new mg2(this.u, ne0Var, (byte) 1);
                mg2Var2.t = obj;
                return mg2Var2;
            default:
                mg2 mg2Var3 = new mg2(this.u, ne0Var, (byte) 2);
                mg2Var3.t = obj;
                return mg2Var3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        s31 s31Var = s31.o;
        ?? r2 = 0;
        ?? r22 = 0;
        t45 t45Var = t45.a;
        String str = this.u;
        m83 m83Var = (m83) this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                String str2 = (String) m83Var.c(gk2.E0);
                if (str2 != null) {
                    List L = ko4.L(str2, new String[]{"\n"}, 6);
                    r2 = new ArrayList();
                    for (Object obj2 : L) {
                        if (((String) obj2).length() > 0) {
                            r2.add(obj2);
                        }
                    }
                }
                if (r2 != 0) {
                    s31Var = r2;
                }
                if (!s31Var.contains(str) && s31Var.size() < 8) {
                    m83Var.e(gk2.E0, v70.A0(v70.G0(s31Var, str), "\n", null, null, null, 62));
                    break;
                }
                break;
            case 1:
                u42.R(obj);
                iu3 iu3Var = gk2.g;
                iu3 iu3Var2 = gk2.E;
                if (str == null) {
                    str = "";
                }
                m83Var.e(iu3Var2, str);
                break;
            default:
                u42.R(obj);
                String str3 = (String) m83Var.c(gk2.E0);
                if (str3 != null) {
                    List L2 = ko4.L(str3, new String[]{"\n"}, 6);
                    r22 = new ArrayList();
                    for (Object obj3 : L2) {
                        if (((String) obj3).length() > 0) {
                            r22.add(obj3);
                        }
                    }
                }
                if (r22 != 0) {
                    s31Var = r22;
                }
                m83Var.e(gk2.E0, v70.A0(v70.E0(s31Var, str), "\n", null, null, null, 62));
                break;
        }
        return t45Var;
    }
}
