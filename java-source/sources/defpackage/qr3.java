package defpackage;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qr3 extends rq4 implements pg1 {
    public m93 s;
    public rr3 t;
    public long u;
    public byte v;
    public /* synthetic */ Object w;
    public final /* synthetic */ CharSequence x;
    public final /* synthetic */ long y;
    public final /* synthetic */ rr3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr3(long j, ne0 ne0Var, rr3 rr3Var, CharSequence charSequence) {
        super(2, ne0Var);
        this.x = charSequence;
        this.y = j;
        this.z = rr3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((qr3) r((ne0) obj2, (TextClassifier) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        qr3 qr3Var = new qr3(this.y, ne0Var, this.z, this.x);
        qr3Var.w = obj;
        return qr3Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        long j;
        TextClassification textClassification;
        TextClassification textClassification2;
        m93 m93Var;
        dt4 dt4Var;
        rr3 rr3Var;
        byte b = this.v;
        if (b == 0) {
            u42.R(obj);
            TextClassifier textClassifier = (TextClassifier) this.w;
            long j2 = this.y;
            int f = aw4.f(j2);
            int e = aw4.e(j2);
            CharSequence charSequence = this.x;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence, f, e);
            rr3 rr3Var2 = this.z;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(rr3Var2.c());
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection suggestSelection = textClassifier.suggestSelection(defaultLocales.build());
            long a = im4.a(suggestSelection.getSelectionStartIndex(), suggestSelection.getSelectionEndIndex());
            bi0 bi0Var = bi0.o;
            if (i >= 31) {
                textClassification = suggestSelection.getTextClassification();
                if (textClassification != null) {
                    textClassification2 = suggestSelection.getTextClassification();
                    textClassification2.getClass();
                    dt4 b2 = rr3Var2.b(charSequence, a, textClassification2);
                    m93Var = rr3Var2.e;
                    this.w = b2;
                    this.s = m93Var;
                    this.t = rr3Var2;
                    this.u = a;
                    this.v = (byte) 1;
                    if (m93Var.b(this) != bi0Var) {
                        dt4Var = b2;
                        rr3Var = rr3Var2;
                        j = a;
                        rr3Var.g.setValue(dt4Var);
                    }
                    return bi0Var;
                }
            }
            this.u = a;
            this.v = (byte) 2;
            if (this.z.a(this.x, a, textClassifier, this) != bi0Var) {
                j = a;
            }
            return bi0Var;
        }
        if (b == 1) {
            j = this.u;
            rr3Var = this.t;
            m93Var = this.s;
            dt4Var = (dt4) this.w;
            u42.R(obj);
            try {
                rr3Var.g.setValue(dt4Var);
            } finally {
                m93Var.e(null);
            }
        } else {
            if (b != 2) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.u;
            u42.R(obj);
        }
        return new aw4(j);
    }
}
