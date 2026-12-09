package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fp3 extends s0 {
    public final /* synthetic */ byte o;
    public final r0 p;

    public /* synthetic */ fp3(r0 r0Var, byte b) {
        this.o = b;
        this.p = r0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.s0
    public final int b() {
        byte b = this.o;
        r0 r0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((yo3) r0Var).u;
            default:
                return ((tp3) r0Var).r.c();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.o;
        r0 r0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((yo3) r0Var).clear();
                break;
            default:
                ((tp3) r0Var).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.o;
        r0 r0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((yo3) r0Var).containsKey(obj);
            default:
                return ((tp3) r0Var).r.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.o;
        r0 r0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                yo3 yo3Var = (yo3) r0Var;
                s25[] s25VarArr = new s25[8];
                for (int i = 0; i < 8; i++) {
                    s25VarArr[i] = new u25((byte) 1);
                }
                return new gp3(yo3Var, s25VarArr);
            default:
                return new up3((tp3) r0Var, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.o;
        r0 r0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                yo3 yo3Var = (yo3) r0Var;
                if (yo3Var.containsKey(obj)) {
                    yo3Var.remove(obj);
                    break;
                }
                break;
            default:
                tp3 tp3Var = (tp3) r0Var;
                if (tp3Var.r.containsKey(obj)) {
                    tp3Var.remove(obj);
                    break;
                }
                break;
        }
        return true;
    }
}
