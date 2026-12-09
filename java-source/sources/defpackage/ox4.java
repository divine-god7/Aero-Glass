package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.LruCache;
import java.io.File;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ox4 implements x32 {
    public final x8 a;
    public final mx4 b;
    public final Resources c;
    public dm3 d;

    public ox4(x8 x8Var, mx4 mx4Var, Context context) {
        x8Var.getClass();
        mx4Var.getClass();
        Resources resources = context.getResources();
        resources.getClass();
        this.a = x8Var;
        this.b = mx4Var;
        this.c = resources;
    }

    @Override // defpackage.x32
    public final List a() {
        return this.a.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [t32] */
    /* JADX WARN: Type inference failed for: r0v12, types: [t32] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Object, t32] */
    public final t32 b(String str) {
        str.getClass();
        iz3 iz3Var = pw4.a;
        if (str.startsWith("theme:")) {
            synchronized (this) {
                dm3 dm3Var = this.d;
                if (dm3Var != null) {
                    r1 = x92.j(dm3Var.o, str) ? dm3Var : null;
                    if (r1 != null) {
                        return (t32) r1.p;
                    }
                }
                t32 c = c(str);
                this.d = new dm3(str, c);
                return c;
            }
        }
        ki0 ki0Var = this.a.b;
        ki0Var.getClass();
        str.getClass();
        t32 t32Var = (t32) ((LruCache) ki0Var.q).get(str);
        if (t32Var != null) {
            return t32Var;
        }
        synchronized (ki0Var) {
            ?? r0 = (t32) ((LruCache) ki0Var.q).get(str);
            dm3 dm3Var2 = r0;
            if (r0 == 0) {
                if (!((HashSet) ki0Var.r).contains(str)) {
                    try {
                        ?? r02 = (t32) ((w8) ki0Var.p).k(str);
                        if (r02 != 0) {
                            ((LruCache) ki0Var.q).put(str, r02);
                            dm3Var2 = r02;
                        }
                    } catch (OutOfMemoryError unused) {
                        ((HashSet) ki0Var.r).add(str);
                    }
                }
            }
            r1 = dm3Var2;
        }
        return r1;
    }

    public final t32 c(String str) {
        vw4 g;
        List K = ko4.K(ko4.G(str, "theme:"), new char[]{'.'}, 2);
        if (K.size() != 2) {
            K = null;
        }
        if (K != null) {
            String str2 = (String) K.get(0);
            String str3 = (String) K.get(1);
            mx4 mx4Var = this.b;
            Integer f = mx4Var.f(str2);
            if (x92.j(f != null ? String.valueOf(f.intValue()) : null, str3) && (g = mx4Var.g(str2)) != null) {
                File c = mx4Var.c(str2);
                LinkedHashMap linkedHashMap = g.c;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(v23.Y(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str4 = (String) entry.getKey();
                    List K2 = ko4.K(str4, new char[]{'/'}, 2);
                    if (K2.size() == 2) {
                        String str5 = (String) K2.get(0);
                        String str6 = (String) K2.get(1);
                        str5.getClass();
                        str6.getClass();
                        if (str6.startsWith(".")) {
                            str6 = str5.concat(str6);
                        }
                        str4 = ru3.o(str5, "/", str6);
                    }
                    linkedHashMap2.put(str4, entry.getValue());
                }
                return new t32(str, linkedHashMap2, v70.q0(linkedHashMap2.values()), new dm2(c, this, (byte) 16));
            }
        }
        return null;
    }
}
