package defpackage;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nu {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;

    public nu(pg1 pg1Var, pg1 pg1Var2, bg1 bg1Var, bg1 bg1Var2, bg1 bg1Var3, bg1 bg1Var4, bg1 bg1Var5, zf1 zf1Var, bg1 bg1Var6, pg1 pg1Var3, pg1 pg1Var4, pg1 pg1Var5) {
        pg1Var.getClass();
        pg1Var2.getClass();
        bg1Var.getClass();
        bg1Var2.getClass();
        bg1Var3.getClass();
        bg1Var4.getClass();
        bg1Var5.getClass();
        zf1Var.getClass();
        bg1Var6.getClass();
        pg1Var4.getClass();
        pg1Var5.getClass();
        this.a = pg1Var;
        this.b = pg1Var2;
        this.c = bg1Var;
        this.d = bg1Var2;
        this.e = bg1Var3;
        this.f = bg1Var4;
        this.g = bg1Var5;
        this.h = zf1Var;
        this.i = bg1Var6;
        this.j = pg1Var3;
        this.k = pg1Var4;
        this.l = pg1Var5;
    }

    public void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.i;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            kp.w("Property \"autoMetadata\" has not been set");
        }
    }

    public ou b() {
        String str = ((String) this.a) == null ? " transportName" : "";
        if (((y31) this.f) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.g) == null) {
            str = str.concat(" eventMillis");
        }
        if (((Long) this.h) == null) {
            str = str.concat(" uptimeMillis");
        }
        if (((HashMap) this.i) == null) {
            str = str.concat(" autoMetadata");
        }
        if (str.isEmpty()) {
            return new ou((String) this.a, (Integer) this.d, (y31) this.f, ((Long) this.g).longValue(), ((Long) this.h).longValue(), (HashMap) this.i, (Integer) this.e, (String) this.b, (byte[]) this.j, (byte[]) this.k, (List) this.l, (String) this.c);
        }
        kp.w("Missing required properties:".concat(str));
        return null;
    }
}
