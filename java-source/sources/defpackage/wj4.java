package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wj4 {
    public final bg1 a;
    public Object b;
    public d83 c;
    public boolean j;
    public int k;
    public int d = -1;
    public final q83 e = u42.m();
    public final q83 f = new q83();
    public final r83 g = new r83();
    public final z83 h = new z83(new ov0[16]);
    public final hh1 i = new hh1(this, (byte) 1);
    public final q83 l = u42.m();
    public final HashMap m = new HashMap();

    public wj4(bg1 bg1Var) {
        this.a = bg1Var;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final boolean a(java.util.Set r46) {
        /*
            Method dump skipped, instructions count: 1678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj4.a(java.util.Set):boolean");
    }

    public final void b(Object obj, int i, Object obj2, d83 d83Var) {
        int i2;
        if (this.k > 0) {
            return;
        }
        int c = d83Var.c(obj);
        if (c < 0) {
            c = ~c;
            i2 = -1;
        } else {
            i2 = d83Var.c[c];
        }
        d83Var.b[c] = obj;
        d83Var.c[c] = i;
        if ((obj instanceof ov0) && i2 != i) {
            nv0 i3 = ((ov0) obj).i();
            this.m.put(obj, i3.f);
            d83 d83Var2 = i3.e;
            q83 q83Var = this.l;
            u42.J(q83Var, obj);
            Object[] objArr = d83Var2.b;
            long[] jArr = d83Var2.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j = jArr[i4];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j & 255) < 128) {
                                qn4 qn4Var = (qn4) objArr[(i4 << 3) + i6];
                                if (qn4Var instanceof rn4) {
                                    ((rn4) qn4Var).g(2);
                                }
                                u42.f(q83Var, qn4Var, obj);
                            }
                            j >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        }
                    }
                    if (i4 == length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (i2 == -1) {
            if (obj instanceof rn4) {
                ((rn4) obj).g(2);
            }
            u42.f(this.e, obj, obj2);
        }
    }

    public final void c(Object obj, Object obj2) {
        q83 q83Var = this.e;
        u42.I(q83Var, obj2, obj);
        if (!(obj2 instanceof ov0) || q83Var.c(obj2)) {
            return;
        }
        u42.J(this.l, obj2);
        this.m.remove(obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(defpackage.tf2 r34) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj4.d(tf2):void");
    }
}
