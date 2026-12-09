package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p60 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public p60(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            qq2 qq2Var = (qq2) entry.getValue();
            List list = (List) this.a.get(qq2Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(qq2Var, list);
            }
            list.add((q60) entry.getKey());
        }
    }

    public static void a(List list, br2 br2Var, qq2 qq2Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                q60 q60Var = (q60) list.get(size);
                Method method = q60Var.b;
                try {
                    int i = q60Var.a;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, br2Var);
                    } else if (i == 2) {
                        method.invoke(obj, br2Var, qq2Var);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
