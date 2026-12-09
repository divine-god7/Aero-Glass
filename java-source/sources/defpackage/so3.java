package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class so3 extends zo3 {
    public to3 u;

    @Override // defpackage.zo3, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof ww3) {
            return super.containsKey((ww3) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof f65) {
            return super.containsValue((f65) obj);
        }
        return false;
    }

    @Override // defpackage.zo3, java.util.AbstractMap, java.util.Map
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

    @Override // defpackage.zo3
    /* renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final to3 f() {
        r25 r25Var = this.q;
        to3 to3Var = this.u;
        if (r25Var != to3Var.o) {
            this.p = new za6((byte) 17);
            to3Var = new to3(this.q, this.t);
        }
        this.u = to3Var;
        return to3Var;
    }

    @Override // defpackage.zo3, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof ww3) {
            return (f65) super.remove((ww3) obj);
        }
        return null;
    }
}
