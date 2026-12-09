package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class to3 extends vo3 implements nc0 {
    public static final to3 r = new to3(r25.e, 0);

    @Override // defpackage.vo3, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof ww3) {
            return super.containsKey((ww3) obj);
        }
        return false;
    }

    @Override // defpackage.o0, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof f65) {
            return super.containsValue((f65) obj);
        }
        return false;
    }

    @Override // defpackage.vo3
    public final zo3 e() {
        so3 so3Var = new so3(this);
        so3Var.u = this;
        return so3Var;
    }

    @Override // defpackage.vo3
    public final zo3 f() {
        so3 so3Var = new so3(this);
        so3Var.u = this;
        return so3Var;
    }

    @Override // defpackage.vo3, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof ww3) {
            return (f65) super.get((ww3) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof ww3) ? obj2 : (f65) super.getOrDefault((ww3) obj, (f65) obj2);
    }

    public final to3 h(ww3 ww3Var, f65 f65Var) {
        se1 u = this.o.u(ww3Var.hashCode(), 0, ww3Var, f65Var);
        return u == null ? this : new to3((r25) u.p, this.p + (u.o ? 1 : 0));
    }
}
