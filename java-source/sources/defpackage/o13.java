package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o13 extends q13 implements Iterator, uc2 {
    public final /* synthetic */ byte s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o13(s13 s13Var, boolean z) {
        super(s13Var);
        this.s = (byte) 0;
    }

    public void d(StringBuilder sb) {
        int i = this.o;
        s13 s13Var = (s13) this.r;
        if (i >= s13Var.t) {
            kp.u();
            return;
        }
        this.o = i + 1;
        this.p = i;
        Object obj = s13Var.o[i];
        if (obj == s13Var) {
            sb.append("(this Map)");
        } else {
            sb.append(obj);
        }
        sb.append('=');
        Object[] objArr = s13Var.p;
        objArr.getClass();
        Object obj2 = objArr[this.p];
        if (obj2 == s13Var) {
            sb.append("(this Map)");
        } else {
            sb.append(obj2);
        }
        c();
    }

    public int e() {
        int i = this.o;
        s13 s13Var = (s13) this.r;
        if (i >= s13Var.t) {
            kp.u();
            return 0;
        }
        this.o = i + 1;
        this.p = i;
        Object obj = s13Var.o[i];
        int hashCode = obj != null ? obj.hashCode() : 0;
        Object[] objArr = s13Var.p;
        objArr.getClass();
        Object obj2 = objArr[this.p];
        int hashCode2 = hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        c();
        return hashCode2;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.s) {
            case u42.s /* 0 */:
                b();
                int i = this.o;
                s13 s13Var = (s13) this.r;
                if (i >= s13Var.t) {
                    kp.u();
                    break;
                } else {
                    this.o = i + 1;
                    this.p = i;
                    p13 p13Var = new p13(s13Var, i);
                    c();
                    break;
                }
            default:
                b();
                int i2 = this.o;
                s13 s13Var2 = (s13) this.r;
                if (i2 >= s13Var2.t) {
                    kp.u();
                    break;
                } else {
                    this.o = i2 + 1;
                    this.p = i2;
                    Object[] objArr = s13Var2.p;
                    objArr.getClass();
                    Object obj = objArr[this.p];
                    c();
                    break;
                }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o13(s13 s13Var, byte b) {
        super(s13Var);
        this.s = b;
    }
}
