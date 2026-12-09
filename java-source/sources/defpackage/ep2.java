package defpackage;

import java.util.logging.Logger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ep2 {
    public final Object a = new Object();
    public final String b;
    public volatile Logger c;

    public ep2(Class cls) {
        this.b = cls.getName();
    }

    public final Logger a() {
        Logger logger = this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.a) {
            try {
                Logger logger2 = this.c;
                if (logger2 != null) {
                    return logger2;
                }
                this.c = Logger.getLogger(this.b);
                return this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
