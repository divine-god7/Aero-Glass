package defpackage;

import java.util.Calendar;
import java.util.Date;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lq5 extends mq5 {
    public final kq5 c;

    public lq5(vo5 vo5Var, int i, kq5 kq5Var) {
        super(vo5Var, i);
        this.c = kq5Var;
        StringBuilder sb = new StringBuilder("%");
        vo5Var.d(sb);
        sb.append(true != vo5Var.c() ? 't' : 'T');
        sb.append(kq5Var.o);
    }

    @Override // defpackage.mq5
    public final void a(qo5 qo5Var, Object obj) {
        char c = this.c.o;
        StringBuilder sb = (StringBuilder) qo5Var.g;
        if (!(obj instanceof Date) && !(obj instanceof Calendar) && !(obj instanceof Long)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(c).length() + 2);
            sb2.append("%t");
            sb2.append(c);
            qo5.f(sb, obj, sb2.toString());
            return;
        }
        StringBuilder sb3 = new StringBuilder("%");
        vo5 vo5Var = this.b;
        vo5Var.d(sb3);
        sb3.append(true != vo5Var.c() ? 't' : 'T');
        sb3.append(c);
        sb.append(String.format(xo5.a, sb3.toString(), obj));
    }
}
