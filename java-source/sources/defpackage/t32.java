package defpackage;

import android.graphics.drawable.Drawable;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t32 {
    public final Map a;
    public final List b;
    public final pg1 c;

    public t32(String str, Map map, List list, pg1 pg1Var) {
        str.getClass();
        map.getClass();
        list.getClass();
        this.a = map;
        this.b = list;
        this.c = pg1Var;
    }

    public final Drawable a(int i, String str) {
        str.getClass();
        return (Drawable) this.c.f(str, Integer.valueOf(i));
    }

    public final String b(uk ukVar) {
        ukVar.getClass();
        String str = ukVar.a;
        String str2 = ukVar.b;
        str.getClass();
        str2.getClass();
        if (str2.startsWith(".")) {
            str2 = str.concat(str2);
        }
        Map map = this.a;
        String str3 = (String) map.get(str + "/" + str2);
        return str3 == null ? (String) map.get(str) : str3;
    }
}
