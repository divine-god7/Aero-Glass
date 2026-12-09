package defpackage;

import android.view.autofill.AutofillId;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m5 implements qv {
    public final n6 a;
    public final uv b;
    public final AutofillId c;

    public m5(n6 n6Var, uv uvVar) {
        this.a = n6Var;
        this.b = uvVar;
        n6Var.setImportantForAutofill(1);
        AutofillId autofillId = n6Var.getAutofillId();
        if (autofillId == null) {
            throw ru3.d("Required value was null.");
        }
        this.c = autofillId;
    }
}
