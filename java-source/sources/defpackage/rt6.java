package defpackage;

import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class rt6 {
    public static final void a(b54 b54Var) {
        b54Var.getClass();
        ws2 x = w70.x();
        i54 E = b54Var.E("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (E.A()) {
            try {
                x.add(E.g(0));
            } finally {
            }
        }
        b33.u(E, null);
        ListIterator listIterator = w70.q(x).listIterator(0);
        while (true) {
            vs2 vs2Var = (vs2) listIterator;
            if (!vs2Var.hasNext()) {
                return;
            }
            String str = (String) vs2Var.next();
            if (so4.q(str, "room_fts_content_sync_")) {
                or4.s(b54Var, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }
}
