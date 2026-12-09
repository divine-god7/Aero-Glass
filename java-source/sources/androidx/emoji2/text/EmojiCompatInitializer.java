package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.ae1;
import defpackage.br2;
import defpackage.e72;
import defpackage.er2;
import defpackage.sk;
import defpackage.u7;
import defpackage.w21;
import defpackage.x21;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class EmojiCompatInitializer implements e72 {
    @Override // defpackage.e72
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.e72
    public final Object b(Context context) {
        Object obj;
        ae1 ae1Var = new ae1(new u7(context));
        ae1Var.a = true;
        if (w21.k == null) {
            synchronized (w21.j) {
                try {
                    if (w21.k == null) {
                        w21.k = new w21(ae1Var);
                    }
                } finally {
                }
            }
        }
        sk n = sk.n(context);
        n.getClass();
        synchronized (sk.s) {
            try {
                obj = ((HashMap) n.o).get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = n.g(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        er2 h = ((br2) obj).h();
        h.a(new x21(this, h));
        return Boolean.TRUE;
    }
}
