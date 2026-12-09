package defpackage;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pg0 extends rq4 implements tg1 {
    public /* synthetic */ tg0 s;
    public /* synthetic */ zb3 t;
    public /* synthetic */ Set u;
    public /* synthetic */ boolean v;
    public /* synthetic */ boolean w;

    public pg0(ne0 ne0Var) {
        super(6, ne0Var);
    }

    @Override // defpackage.tg1
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        boolean booleanValue2 = ((Boolean) obj5).booleanValue();
        pg0 pg0Var = new pg0((ne0) serializable);
        pg0Var.s = (tg0) obj;
        pg0Var.t = (zb3) obj2;
        pg0Var.u = (Set) obj3;
        pg0Var.v = booleanValue;
        pg0Var.w = booleanValue2;
        return pg0Var.t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        tg0 tg0Var = this.s;
        zb3 zb3Var = this.t;
        Set set = this.u;
        boolean z = this.v;
        boolean z2 = this.w;
        u42.R(obj);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        x41 x41Var = re0.I;
        x41Var.getClass();
        i0 i0Var = new i0(x41Var);
        while (i0Var.hasNext()) {
            Object next = i0Var.next();
            if (set.contains(((re0) next).name())) {
                linkedHashSet.add(next);
            }
        }
        return new kg0(tg0Var, zb3Var, z, linkedHashSet, z2);
    }
}
