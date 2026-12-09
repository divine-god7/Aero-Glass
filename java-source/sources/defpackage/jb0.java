package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jb0 extends j24 implements pg1 {
    public int q;
    public int r;
    public int s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ kb0 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb0(kb0 kb0Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = kb0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((jb0) r((ne0) obj2, (sb4) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        jb0 jb0Var = new jb0(this.v, ne0Var);
        jb0Var.u = obj;
        return jb0Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        sb4 sb4Var;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        String str2;
        kb0 kb0Var = this.v;
        h83 h83Var = kb0Var.o;
        r73 r73Var = kb0Var.q;
        boolean z = this.t;
        if (!z) {
            u42.R(obj);
            sb4Var = (sb4) this.u;
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.s;
            i2 = this.r;
            i3 = this.q;
            sb4Var = (sb4) this.u;
            u42.R(obj);
        }
        if (i3 >= Math.min(kb0Var.r + 10, r73Var.b)) {
            return t45.a;
        }
        int i6 = i3 + 1;
        int b = r73Var.b(i3);
        switch (b) {
            case u42.s /* 0 */:
                str = "up";
                break;
            case 1:
                Object g = h83Var.g(i2);
                i2++;
                str = "down " + g;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                str = ru3.i(r73Var.b(i6), r73Var.b(i3 + 2), "remove ", " ");
                i6 = i3 + 3;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                int b2 = r73Var.b(i6);
                int b3 = r73Var.b(i3 + 2);
                int b4 = r73Var.b(i3 + 3);
                StringBuilder s = ru3.s("move ", b2, " ", b3, " ");
                s.append(b4);
                str = s.toString();
                i6 = i3 + 4;
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                str = "clear";
                break;
            case 5:
                i4 = i3 + 2;
                int b5 = r73Var.b(i6);
                i5 = i2 + 1;
                str2 = "insertBottomUp " + b5 + " " + h83Var.g(i2);
                int i7 = i4;
                str = str2;
                i6 = i7;
                i2 = i5;
                break;
            case 6:
                i4 = i3 + 2;
                int b6 = r73Var.b(i6);
                i5 = i2 + 1;
                str2 = "insertTopDown " + b6 + " " + h83Var.g(i2);
                int i72 = i4;
                str = str2;
                i6 = i72;
                i2 = i5;
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                Object g2 = h83Var.g(i2);
                g2.getClass();
                o35.l(2, g2);
                i2 += 2;
                str = "apply " + ((pg1) g2);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                str = "reuse " + kb0Var.p.g(i);
                i++;
                break;
            case 9:
                str = "recompose pending";
                break;
            default:
                str = ru3.j(b, "unknown op: ");
                break;
        }
        this.u = sb4Var;
        this.q = i6;
        this.r = i2;
        this.s = i;
        this.t = true;
        sb4Var.c(this, i3 + ": " + str);
        return bi0.o;
    }
}
