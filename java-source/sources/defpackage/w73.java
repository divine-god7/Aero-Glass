package defpackage;

import android.os.Looper;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class w73 {
    public static final Object d = new Object();
    public volatile Object a;
    public volatile Object b;
    public final Object c;

    public w73(ii3 ii3Var) {
        ow0 ow0Var = new ow0();
        av1 av1Var = new av1((byte) 25);
        this.b = ow0Var;
        this.c = new ArrayList();
        this.a = av1Var;
        ii3Var.d(new b5(this));
    }

    public w73(Looper looper, lx5 lx5Var, String str) {
        this.c = new ru1(looper);
        this.a = lx5Var;
        o35.q(str);
        this.b = new ct2(lx5Var, str);
    }

    public w73() {
        this.c = new Object();
        new o54();
        Object obj = d;
        this.b = obj;
        this.a = obj;
    }
}
