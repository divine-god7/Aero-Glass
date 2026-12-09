package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l31 implements TextWatcher {
    public final qh o;
    public k31 p;
    public boolean q = true;

    public l31(qh qhVar) {
        this.o = qhVar;
    }

    public static void a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            w21 a = w21.a();
            if (editableText == null) {
                length = 0;
            } else {
                a.getClass();
                length = editableText.length();
            }
            a.g(editableText, 0, length, 0);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        qh qhVar = this.o;
        if (!qhVar.isInEditMode() && this.q && w21.d() && i2 <= i3 && (charSequence instanceof Spannable)) {
            int c = w21.a().c();
            if (c != 0) {
                if (c == 1) {
                    w21.a().g((Spannable) charSequence, i, i3 + i, 0);
                    return;
                } else if (c != 3) {
                    return;
                }
            }
            w21 a = w21.a();
            k31 k31Var = this.p;
            if (k31Var == null) {
                k31Var = new k31(qhVar);
                this.p = k31Var;
            }
            a.h(k31Var);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }
}
