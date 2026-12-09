package defpackage;

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y90 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public pa0 f;
    public final HashSet g;

    public y90(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(jx3.a(cls));
        for (Class cls2 : clsArr) {
            ux5.g(cls2, "Null interface");
            this.b.add(jx3.a(cls2));
        }
    }

    public final void a(yu0 yu0Var) {
        if (this.b.contains(yu0Var.a)) {
            kp.q("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(yu0Var);
        }
    }

    public final z90 b() {
        if (!(this.f != null)) {
            kp.w("Missing required property: factory.");
            return null;
        }
        return new z90(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    public final void c() {
        if (this.d == 0) {
            this.d = (byte) 2;
        } else {
            kp.w("Instantiation type has already been set.");
        }
    }

    public y90(jx3 jx3Var, jx3... jx3VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(jx3Var);
        for (jx3 jx3Var2 : jx3VarArr) {
            ux5.g(jx3Var2, "Null interface");
        }
        Collections.addAll(this.b, jx3VarArr);
    }
}
