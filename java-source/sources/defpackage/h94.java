package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h94 implements TextWatcher {
    public final /* synthetic */ SearchView o;

    public h94(SearchView searchView) {
        this.o = searchView;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        SearchView searchView = this.o;
        Editable text = searchView.D.getText();
        searchView.m0 = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        searchView.o(!isEmpty);
        int i4 = 8;
        if (searchView.l0 && !searchView.e0 && isEmpty) {
            searchView.I.setVisibility(8);
            i4 = 0;
        }
        searchView.K.setVisibility(i4);
        searchView.k();
        searchView.n();
        charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }
}
