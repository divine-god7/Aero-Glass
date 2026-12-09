package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h85 {
    public final /* synthetic */ byte a;
    public final LinkedHashMap b;

    public h85(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.b = new LinkedHashMap();
                break;
        }
    }

    public String toString() {
        switch (this.a) {
            case u42.s /* 0 */:
                String c = fz3.a(h85.class).c();
                if (c == null) {
                    c = "ViewModelStore";
                }
                int hashCode = hashCode();
                or4.i(16);
                String num = Integer.toString(hashCode, 16);
                num.getClass();
                return c + "@" + num + "(keys=" + v70.Q0(this.b.keySet()) + ")";
            default:
                return super.toString();
        }
    }
}
