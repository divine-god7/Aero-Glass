package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k94 implements View.OnLayoutChangeListener {
    public final /* synthetic */ SearchView a;

    public k94(SearchView searchView) {
        this.a = searchView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        SearchView searchView = this.a;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.D;
        View view2 = searchView.L;
        if (view2.getWidth() > 1) {
            Resources resources = searchView.getContext().getResources();
            int paddingLeft = searchView.F.getPaddingLeft();
            Rect rect = new Rect();
            int i9 = k85.a;
            int i10 = v75.a;
            boolean z = searchView.getLayoutDirection() == 1;
            int dimensionPixelSize = searchView.d0 ? resources.getDimensionPixelSize(2131099690) + resources.getDimensionPixelSize(2131099689) : 0;
            searchAutoComplete.getDropDownBackground().getPadding(rect);
            int i11 = rect.left;
            searchAutoComplete.setDropDownHorizontalOffset(z ? -i11 : paddingLeft - (i11 + dimensionPixelSize));
            searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }
}
