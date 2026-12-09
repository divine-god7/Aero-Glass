package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class e06 {
    public static final v52 a = v52.q("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");
    public static final kz3 b;
    public static final kz3 c;
    public static final kz3 d;

    static {
        n52 n52Var = t52.p;
        Object[] objArr = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        l82.b(7, objArr);
        b = t52.l(7, objArr);
        Object[] objArr2 = {"auto", "app", "am"};
        l82.b(3, objArr2);
        c = t52.l(3, objArr2);
        Object[] objArr3 = {"_r", "_dbg"};
        l82.b(2, objArr3);
        d = t52.l(2, objArr3);
        er6.a(4, "initialCapacity");
        Object[] objArr4 = new Object[4];
        String[] strArr = pi6.a;
        l82.b(15, strArr);
        int c2 = x52.c(objArr4.length, 0 + 15);
        if (c2 > objArr4.length) {
            objArr4 = Arrays.copyOf(objArr4, c2);
        }
        System.arraycopy(strArr, 0, objArr4, 0, 15);
        int i = 0 + 15;
        String[] strArr2 = pi6.b;
        l82.b(15, strArr2);
        int c3 = x52.c(objArr4.length, i + 15);
        if (c3 > objArr4.length) {
            objArr4 = Arrays.copyOf(objArr4, c3);
        }
        System.arraycopy(strArr2, 0, objArr4, i, 15);
        t52.l(i + 15, objArr4);
        Object[] objArr5 = {"^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$"};
        l82.b(2, objArr5);
        t52.l(2, objArr5);
    }
}
