package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ip3 extends k1 {
    public final /* synthetic */ byte o;
    public final uo3 p;

    public /* synthetic */ ip3(uo3 uo3Var, byte b) {
        this.o = b;
        this.p = uo3Var;
    }

    @Override // defpackage.x
    public final int b() {
        byte b = this.o;
        uo3 uo3Var = this.p;
        switch (b) {
        }
        return uo3Var.p;
    }

    @Override // defpackage.x, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.o;
        uo3 uo3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (obj instanceof Map.Entry) {
                    return w47.a(uo3Var, (Map.Entry) obj);
                }
                return false;
            default:
                return uo3Var.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.o;
        uo3 uo3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                q25 q25Var = uo3Var.o;
                q25Var.getClass();
                s25[] s25VarArr = new s25[8];
                for (int i = 0; i < 8; i++) {
                    s25VarArr[i] = new u25((byte) 0);
                }
                return new kp3(q25Var, s25VarArr);
            default:
                q25 q25Var2 = uo3Var.o;
                q25Var2.getClass();
                s25[] s25VarArr2 = new s25[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    s25VarArr2[i2] = new u25((byte) 1);
                }
                return new kp3(q25Var2, s25VarArr2);
        }
    }
}
