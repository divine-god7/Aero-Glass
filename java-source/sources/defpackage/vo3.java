package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class vo3 extends o0 implements Map, uc2 {
    public static final vo3 q = new vo3(r25.e, 0);
    public final r25 o;
    public final int p;

    public vo3(r25 r25Var, int i) {
        this.o = r25Var;
        this.p = i;
    }

    @Override // defpackage.o0
    public final Set a() {
        return new jp3(this);
    }

    @Override // defpackage.o0
    public final Set b() {
        return new mp3(this);
    }

    @Override // defpackage.o0
    public final int c() {
        return this.p;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.o.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.o0
    public final Collection d() {
        return new op3(this, (byte) 1);
    }

    public zo3 e() {
        return new zo3(this);
    }

    public /* bridge */ zo3 f() {
        return e();
    }

    public final vo3 g(Object obj, ms2 ms2Var) {
        se1 u = this.o.u(obj != null ? obj.hashCode() : 0, 0, obj, ms2Var);
        return u == null ? this : new vo3((r25) u.p, this.p + (u.o ? 1 : 0));
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.o.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
