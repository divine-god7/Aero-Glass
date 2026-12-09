package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class qp0 {
    public static final dr0 a;

    static {
        String str;
        dr0 dr0Var;
        int i = lr4.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            lq0 lq0Var = vw0.a;
            pu1 pu1Var = i13.a;
            pu1 pu1Var2 = pu1Var.t;
            dr0Var = pu1Var;
            if (pu1Var == null) {
                dr0Var = pp0.y;
            }
        } else {
            dr0Var = pp0.y;
        }
        a = dr0Var;
    }
}
