package defpackage;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class n80 extends d80 {
    public float[] b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n80) {
            float[] fArr = this.b;
            if (fArr == null) {
                ColorFilter colorFilter = this.a;
                if (!(colorFilter instanceof ColorMatrixColorFilter)) {
                    kp.q("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
                    return false;
                }
                fArr = hr6.a((ColorMatrixColorFilter) colorFilter);
                this.b = fArr;
            }
            n80 n80Var = (n80) obj;
            float[] fArr2 = n80Var.b;
            if (fArr2 == null) {
                ColorFilter colorFilter2 = n80Var.a;
                if (!(colorFilter2 instanceof ColorMatrixColorFilter)) {
                    kp.q("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
                    return false;
                }
                fArr2 = hr6.a((ColorMatrixColorFilter) colorFilter2);
                n80Var.b = fArr2;
            }
            if (Arrays.equals(fArr, fArr2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        float[] fArr = this.b;
        if (fArr != null) {
            return Arrays.hashCode(fArr);
        }
        return 0;
    }

    public final String toString() {
        float[] fArr = this.b;
        return ru3.o("ColorMatrixColorFilter(colorMatrix=", fArr == null ? "null" : ru3.o("ColorMatrix(values=", Arrays.toString(fArr), ")"), ")");
    }
}
