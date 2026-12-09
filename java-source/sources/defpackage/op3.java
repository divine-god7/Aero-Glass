package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class op3 extends x {
    public final /* synthetic */ byte o;
    public final o0 p;

    public /* synthetic */ op3(o0 o0Var, byte b) {
        this.o = b;
        this.p = o0Var;
    }

    @Override // defpackage.x
    public final int b() {
        byte b = this.o;
        o0 o0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((uo3) o0Var).p;
            case 1:
                return ((vo3) o0Var).p;
            default:
                return ((sp3) o0Var).q.c();
        }
    }

    @Override // defpackage.x, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.o;
        o0 o0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((uo3) o0Var).containsValue(obj);
            case 1:
                return ((vo3) o0Var).containsValue(obj);
            default:
                return ((sp3) o0Var).containsValue(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.o;
        int i = 0;
        o0 o0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                q25 q25Var = ((uo3) o0Var).o;
                q25Var.getClass();
                s25[] s25VarArr = new s25[8];
                while (i < 8) {
                    s25VarArr[i] = new u25((byte) 2);
                    i++;
                }
                return new kp3(q25Var, s25VarArr);
            case 1:
                r25 r25Var = ((vo3) o0Var).o;
                t25[] t25VarArr = new t25[8];
                while (i < 8) {
                    t25VarArr[i] = new w25((byte) 1);
                    i++;
                }
                return new np3(r25Var, t25VarArr);
            default:
                return new xp3((sp3) o0Var, (byte) 2);
        }
    }
}
