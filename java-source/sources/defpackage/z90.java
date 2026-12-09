package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class z90 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final pa0 f;
    public final Set g;

    /* JADX WARN: Multi-variable type inference failed */
    public z90(String str, Set set, Set set2, int i, int i2, pa0 pa0Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = pa0Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static y90 a(jx3 jx3Var) {
        return new y90(jx3Var, new jx3[0]);
    }

    public static y90 b(Class cls) {
        return new y90(cls, new Class[0]);
    }

    public static z90 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(jx3.a(cls));
        for (Class cls2 : clsArr) {
            ux5.g(cls2, "Null interface");
            hashSet.add(jx3.a(cls2));
        }
        return new z90(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new q3(obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
