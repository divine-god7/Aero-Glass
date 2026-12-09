package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wp3 extends k1 {
    public final /* synthetic */ byte o;
    public final sp3 p;

    public /* synthetic */ wp3(sp3 sp3Var, byte b) {
        this.o = b;
        this.p = sp3Var;
    }

    @Override // defpackage.x
    public final int b() {
        byte b = this.o;
        sp3 sp3Var = this.p;
        switch (b) {
        }
        return sp3Var.q.c();
    }

    @Override // defpackage.x, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.o;
        sp3 sp3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (obj instanceof Map.Entry) {
                    return w47.a(sp3Var, (Map.Entry) obj);
                }
                return false;
            default:
                return sp3Var.q.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.o;
        sp3 sp3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new xp3(sp3Var, (byte) 0);
            default:
                return new xp3(sp3Var, (byte) 1);
        }
    }
}
