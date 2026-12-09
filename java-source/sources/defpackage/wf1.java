package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wf1 {
    public final cu1 a;
    public final boolean[][] b;

    public wf1(cu1 cu1Var) {
        cu1Var.getClass();
        this.a = cu1Var;
        int i = cu1Var.b;
        boolean[][] zArr = new boolean[i][];
        for (int i2 = 0; i2 < i; i2++) {
            zArr[i2] = new boolean[this.a.a];
        }
        this.b = zArr;
    }

    public final fr3 a(jk4 jk4Var) {
        jk4Var.getClass();
        Object obj = null;
        sb4 S = o35.S(new vf1(this, jk4Var, null));
        while (true) {
            if (!S.hasNext()) {
                break;
            }
            Object next = S.next();
            if (b((fr3) next)) {
                obj = next;
                break;
            }
        }
        return (fr3) obj;
    }

    public final boolean b(fr3 fr3Var) {
        int i;
        int i2;
        fr3Var.getClass();
        p40 p40Var = fr3Var.a;
        jk4 jk4Var = fr3Var.b;
        int i3 = p40Var.a;
        if (i3 < 0 || (i = p40Var.b) < 0) {
            return false;
        }
        int i4 = jk4Var.a + i3;
        cu1 cu1Var = this.a;
        if (i4 > cu1Var.a || (i2 = jk4Var.b + i) > cu1Var.b) {
            return false;
        }
        while (i < i2) {
            int i5 = jk4Var.a + i3;
            for (int i6 = i3; i6 < i5; i6++) {
                if (this.b[i][i6]) {
                    return false;
                }
            }
            i++;
        }
        return true;
    }

    public final void c(fr3 fr3Var) {
        fr3Var.getClass();
        p40 p40Var = fr3Var.a;
        int i = p40Var.b;
        jk4 jk4Var = fr3Var.b;
        int i2 = jk4Var.b + i;
        while (i < i2) {
            int i3 = p40Var.a;
            int i4 = jk4Var.a + i3;
            while (i3 < i4) {
                this.b[i][i3] = true;
                i3++;
            }
            i++;
        }
    }

    public final fr3 d(p40 p40Var, jk4 jk4Var) {
        jk4Var.getClass();
        p40Var.getClass();
        int i = p40Var.b;
        int i2 = p40Var.a;
        Object obj = null;
        f81 f81Var = new f81(new g81(new bq(new vf1(this, jk4Var, null), (byte) 2), true, new ql0(1, this, wf1.class, "fits", "fits(Lcom/siddastic/launcher/core/model/home/Placement;)Z", 0, (byte) 13)));
        if (f81Var.hasNext()) {
            obj = f81Var.next();
            if (f81Var.hasNext()) {
                p40 p40Var2 = ((fr3) obj).a;
                int i3 = p40Var2.a - i2;
                int i4 = p40Var2.b - i;
                int i5 = (i4 * i4) + (i3 * i3);
                do {
                    Object next = f81Var.next();
                    p40 p40Var3 = ((fr3) next).a;
                    int i6 = p40Var3.a - i2;
                    int i7 = p40Var3.b - i;
                    int i8 = (i7 * i7) + (i6 * i6);
                    if (i5 > i8) {
                        obj = next;
                        i5 = i8;
                    }
                } while (f81Var.hasNext());
            }
        }
        return (fr3) obj;
    }
}
