package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class kv3 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(jv3.o, 0);
        hashMap.put(jv3.p, 1);
        hashMap.put(jv3.q, 2);
        for (jv3 jv3Var : hashMap.keySet()) {
            a.append(((Integer) b.get(jv3Var)).intValue(), jv3Var);
        }
    }

    public static int a(jv3 jv3Var) {
        Integer num = (Integer) b.get(jv3Var);
        if (num != null) {
            return num.intValue();
        }
        kp.e(jv3Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static jv3 b(int i) {
        jv3 jv3Var = (jv3) a.get(i);
        if (jv3Var != null) {
            return jv3Var;
        }
        kp.q(ru3.j(i, "Unknown Priority for value "));
        return null;
    }
}
