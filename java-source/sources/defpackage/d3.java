package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d3 extends d7 {
    public final /* synthetic */ byte t;

    public /* synthetic */ d3(byte b) {
        this.t = b;
    }

    @Override // defpackage.d7
    public k44 A(Context context, Object obj) {
        switch (this.t) {
            case u42.s /* 0 */:
                ((String) obj).getClass();
                return null;
            case 1:
                ((String[]) obj).getClass();
                return null;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((mq3) obj).getClass();
                return null;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((mq3) obj).getClass();
                return null;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                String str = (String) obj;
                str.getClass();
                if (o35.y(context, str) == 0) {
                    return new k44(Boolean.TRUE);
                }
                return null;
            default:
                return super.A(context, obj);
        }
    }

    @Override // defpackage.d7
    public final Object G(Intent intent, int i) {
        switch (this.t) {
            case u42.s /* 0 */:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    break;
                }
                break;
            case 1:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                if (i != -1) {
                    intent = null;
                }
                if (intent == null) {
                    break;
                } else {
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null) {
                        break;
                    }
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                if (intent != null && i == -1) {
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    boolean z = false;
                    if (intArrayExtra != null) {
                        int length = intArrayExtra.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                if (intArrayExtra[i2] == 0) {
                                    z = true;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
        }
        return new b3(intent, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
    
        if (r9 >= 2) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ec, code lost:
    
        if (r9 >= 2) goto L33;
     */
    @Override // defpackage.d7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent l(android.content.Context r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3.l(android.content.Context, java.lang.Object):android.content.Intent");
    }
}
