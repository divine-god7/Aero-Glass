package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class eg6 {
    public static final kp4 a = new kp4();

    public static bq4 a(bq4 bq4Var) {
        return !(bq4Var instanceof dq4) ? bq4Var instanceof cq4 ? bq4Var : bq4Var instanceof Serializable ? new cq4(bq4Var) : new dq4(bq4Var) : bq4Var;
    }
}
