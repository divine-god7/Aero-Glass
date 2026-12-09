package defpackage;

import android.accounts.Account;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ft1 extends ix implements bh {
    public final Set M;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ft1(android.content.Context r10, android.os.Looper r11, int r12, defpackage.sh r13, defpackage.kt1 r14, defpackage.lt1 r15) {
        /*
            r9 = this;
            g17 r3 = defpackage.g17.a(r10)
            it1 r4 = defpackage.it1.d
            defpackage.o35.t(r14)
            defpackage.o35.t(r15)
            qs1 r6 = new qs1
            r6.<init>(r14)
            tz5 r7 = new tz5
            r14 = 18
            r7.<init>(r15, r14)
            java.lang.Object r14 = r13.d
            r8 = r14
            java.lang.String r8 = (java.lang.String) r8
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r9 = r13.b
            java.util.Set r9 = (java.util.Set) r9
            java.util.Iterator r10 = r9.iterator()
        L2c:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L46
            java.lang.Object r11 = r10.next()
            com.google.android.gms.common.api.Scope r11 = (com.google.android.gms.common.api.Scope) r11
            boolean r11 = r9.contains(r11)
            if (r11 == 0) goto L3f
            goto L2c
        L3f:
            java.lang.String r9 = "Expanding scopes is not permitted, use implied scopes instead"
            defpackage.kp.w(r9)
            r9 = 0
            throw r9
        L46:
            r0.M = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft1.<init>(android.content.Context, android.os.Looper, int, sh, kt1, lt1):void");
    }

    @Override // defpackage.bh
    public final Set a() {
        return j() ? this.M : Collections.EMPTY_SET;
    }

    @Override // defpackage.ix
    public final Account o() {
        return null;
    }

    @Override // defpackage.ix
    public final Set r() {
        return this.M;
    }
}
