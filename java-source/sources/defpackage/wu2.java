package defpackage;

import java.util.function.IntUnaryOperator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wu2 implements IntUnaryOperator {
    public final /* synthetic */ byte a;

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i) {
        switch (this.a) {
            case u42.s /* 0 */:
                int i2 = i - 1;
                if (i2 < 0) {
                    return 0;
                }
                return i2;
            default:
                int i3 = i - 1;
                if (i3 < 0) {
                    return 0;
                }
                return i3;
        }
    }
}
