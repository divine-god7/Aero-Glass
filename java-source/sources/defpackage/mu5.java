package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mu5 extends x67 {
    public final Object o;
    public int p;
    public final /* synthetic */ zv5 q;

    public mu5(zv5 zv5Var, int i) {
        this.q = zv5Var;
        Object[] objArr = zv5Var.q;
        objArr.getClass();
        this.o = objArr[i];
        this.p = i;
    }

    public final void a() {
        int i = this.p;
        Object obj = this.o;
        zv5 zv5Var = this.q;
        if (i != -1 && i < zv5Var.size()) {
            int i2 = this.p;
            Object[] objArr = zv5Var.q;
            objArr.getClass();
            if (er6.b(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = zv5.x;
        this.p = zv5Var.e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.o;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zv5 zv5Var = this.q;
        Map a = zv5Var.a();
        if (a != null) {
            return a.get(this.o);
        }
        a();
        int i = this.p;
        if (i == -1) {
            return null;
        }
        Object[] objArr = zv5Var.r;
        objArr.getClass();
        return objArr[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        zv5 zv5Var = this.q;
        Map a = zv5Var.a();
        Object obj2 = this.o;
        if (a != null) {
            return a.put(obj2, obj);
        }
        a();
        int i = this.p;
        if (i == -1) {
            zv5Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = zv5Var.r;
        objArr.getClass();
        Object obj3 = objArr[i];
        objArr[i] = obj;
        return obj3;
    }
}
