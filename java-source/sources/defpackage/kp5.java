package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kp5 extends lp5 {
    public final Map b;

    public kp5(fp6 fp6Var, fp6 fp6Var2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d(linkedHashMap, fp6Var);
        d(linkedHashMap, fp6Var2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((fo5) entry.getKey()).c) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.b = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void d(LinkedHashMap linkedHashMap, fp6 fp6Var) {
        for (int i = 0; i < fp6Var.b(); i++) {
            fo5 c = fp6Var.c(i);
            Object obj = linkedHashMap.get(c);
            boolean z = c.c;
            Class cls = c.b;
            if (z) {
                List list = (List) obj;
                if (list == null) {
                    list = new ArrayList();
                    linkedHashMap.put(c, list);
                }
                list.add(cls.cast(fp6Var.d(i)));
            } else {
                linkedHashMap.put(c, cls.cast(fp6Var.d(i)));
            }
        }
    }

    @Override // defpackage.lp5
    public final void a(bp5 bp5Var, wo5 wo5Var) {
        for (Map.Entry entry : this.b.entrySet()) {
            fo5 fo5Var = (fo5) entry.getKey();
            Object value = entry.getValue();
            if (fo5Var.c) {
                bp5Var.b(fo5Var, ((List) value).iterator(), wo5Var);
            } else {
                bp5Var.a(fo5Var, value, wo5Var);
            }
        }
    }

    @Override // defpackage.lp5
    public final int b() {
        return this.b.size();
    }

    @Override // defpackage.lp5
    public final Set c() {
        return this.b.keySet();
    }
}
