package defpackage;

import com.siddastic.launcher.core.database.LauncherDatabase_Impl;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class if2 extends g44 {
    public final /* synthetic */ LauncherDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if2(LauncherDatabase_Impl launcherDatabase_Impl) {
        super(11, "6ba213f0b12e9bbe5c511a2e26d7e6ef", "a4442b66fba203ec7ab440d965c395d4");
        this.d = launcherDatabase_Impl;
    }

    @Override // defpackage.g44
    public final void d(b54 b54Var) {
        b54Var.getClass();
        ka2 d = this.d.d();
        h35 h35Var = d.b;
        h35Var.getClass();
        i54 E = b54Var.E("PRAGMA query_only");
        try {
            E.A();
            boolean p = E.p();
            b33.u(E, null);
            if (!p) {
                or4.s(b54Var, "PRAGMA temp_store = MEMORY");
                or4.s(b54Var, "PRAGMA recursive_triggers = 1");
                or4.s(b54Var, "DROP TABLE IF EXISTS room_table_modification_log");
                if (h35Var.d) {
                    or4.s(b54Var, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    or4.s(b54Var, so4.p("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                lc3 lc3Var = h35Var.h;
                ReentrantLock reentrantLock = lc3Var.a;
                reentrantLock.lock();
                try {
                    lc3Var.d = true;
                } finally {
                    reentrantLock.unlock();
                }
            }
            synchronized (d.h) {
            }
        } finally {
        }
    }
}
