package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class ac3 implements InputConnection {
    public final iz1 a;
    public qy3 b;

    public ac3(qy3 qy3Var, iz1 iz1Var) {
        this.a = iz1Var;
        this.b = qy3Var;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.beginBatchEdit();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.clearMetaKeyStates(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            if (qy3Var != null) {
                qy3Var.closeConnection();
                this.b = null;
            }
            this.a.k(this);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.commitCompletion(completionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.commitContent(inputContentInfo, i, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.commitCorrection(correctionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.commitText(charSequence, i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.deleteSurroundingText(i, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.deleteSurroundingTextInCodePoints(i, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.b();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.finishComposingText();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.getCursorCapsMode(i);
        }
        return 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.getExtractedText(extractedTextRequest, i);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.getSelectedText(i);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.getTextAfterCursor(i, i2);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.getTextBeforeCursor(i, i2);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.performContextMenuAction(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.performEditorAction(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.performPrivateCommand(str, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.requestCursorUpdates(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.sendKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.setComposingRegion(i, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.setComposingText(charSequence, i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        qy3 qy3Var = this.b;
        if (qy3Var != null) {
            return qy3Var.setSelection(i, i2);
        }
        return false;
    }
}
