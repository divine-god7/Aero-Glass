package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class th {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static th c;
    public y14 a;

    public static synchronized void b() {
        synchronized (th.class) {
            if (c == null) {
                th thVar = new th();
                c = thVar;
                thVar.a = y14.c();
                y14 y14Var = c.a;
                sh shVar = new sh();
                shVar.a = new int[]{2131165260, 2131165258, 2131165184};
                shVar.b = new int[]{2131165208, 2131165243, 2131165215, 2131165210, 2131165211, 2131165214, 2131165213};
                shVar.c = new int[]{2131165257, 2131165259, 2131165201, 2131165253, 2131165254, 2131165255, 2131165256};
                shVar.d = new int[]{2131165233, 2131165199, 2131165232};
                shVar.e = new int[]{2131165251, 2131165261};
                shVar.f = new int[]{2131165187, 2131165193, 2131165188, 2131165194};
                synchronized (y14Var) {
                    y14Var.e = shVar;
                }
            }
        }
    }

    public final synchronized Drawable a(Context context, int i) {
        return this.a.d(context, i);
    }
}
