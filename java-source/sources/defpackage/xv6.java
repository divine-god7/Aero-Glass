package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xv6 {
    public final /* synthetic */ byte o = 1;

    public /* synthetic */ xv6(boolean z) {
    }

    public abstract boolean a(Object obj, Object obj2);

    public abstract int b(Object obj);

    public boolean c(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return a(obj, obj2);
    }

    public boolean equals(Object obj) {
        switch (this.o) {
            case 1:
                return this == obj;
            default:
                return super.equals(obj);
        }
    }

    public xv6() {
    }
}
