package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ru6 extends bn2 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ru6(byte b) {
        super((byte) 0);
        this.b = b;
    }

    @Override // defpackage.bn2
    public final Object c(Object obj) {
        switch (this.b) {
            case u42.s /* 0 */:
                w43 c = w43.c();
                return new bu6(c.b(), (eg4) c.a(eg4.class), new ut6(w43.c().b(), (lt6) obj));
            case 1:
                w43 c2 = w43.c();
                Context b = w43.c().b();
                ArrayList arrayList = new ArrayList();
                hb6 hb6Var = new hb6((byte) 6);
                j20 j20Var = j20.e;
                i25.b(b);
                i25.a().c(j20Var);
                j20.d.contains(new b41("json"));
                arrayList.add(hb6Var);
                return new y47(c2.b(), (eg4) c2.a(eg4.class));
            default:
                w43 c3 = w43.c();
                return new w57(c3.b(), (eg4) c3.a(eg4.class), new r57(w43.c().b(), (i57) obj, (byte) 0));
        }
    }
}
