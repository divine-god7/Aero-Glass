package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d72 implements dx0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d72(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.dx0
    public final void a() {
        Boolean bool;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                ((c72) obj2).a.j((b72) obj);
                break;
            case 1:
                ((lz2) obj2).b.remove((String) obj);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((gc5) obj2).i((Context) obj);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                m04 m04Var = (m04) obj2;
                if (m04Var != null && (bool = (Boolean) obj) != null) {
                    ((tn4) m04Var.p).h(bool.booleanValue());
                    break;
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((uv4) obj2).c.remove((bg1) obj);
                break;
            case 5:
                ((a25) obj2).k.remove((a25) obj);
                break;
            case 6:
                a25 a25Var = (a25) obj2;
                a25Var.getClass();
                u15 b2 = ((v15) obj).b();
                if (b2 != null) {
                    a25Var.j.remove(b2.o);
                    break;
                }
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((a25) obj2).j.remove((y15) obj);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                View view = (View) obj2;
                if (view != null) {
                    ((gc5) obj).c(view, false);
                    break;
                }
                break;
            default:
                ((HashMap) obj2).remove(Long.valueOf(((p12) obj).getId()));
                break;
        }
    }
}
