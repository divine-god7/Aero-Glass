package defpackage;

import android.graphics.Typeface;
import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class sl6 {
    public static Typeface a(Typeface typeface, int i, boolean z) {
        return Typeface.create(typeface, i, z);
    }

    public static final void b(m5 m5Var, SparseArray sparseArray) {
        uv uvVar = m5Var.b;
        if (uvVar.a.isEmpty()) {
            return;
        }
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            AutofillValue autofillValue = (AutofillValue) sparseArray.get(keyAt);
            if (autofillValue.isText()) {
                autofillValue.getTextValue().toString();
                if (uvVar.a.get(Integer.valueOf(keyAt)) != null) {
                    kp.x();
                    return;
                }
            } else {
                if (autofillValue.isDate()) {
                    throw new qb3("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (autofillValue.isList()) {
                    throw new qb3("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (autofillValue.isToggle()) {
                    throw new qb3("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static final void c(m5 m5Var, ViewStructure viewStructure) {
        uv uvVar = m5Var.b;
        if (uvVar.a.isEmpty()) {
            return;
        }
        int addChildCount = viewStructure.addChildCount(uvVar.a.size());
        Iterator it = uvVar.a.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int intValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                kp.x();
                return;
            }
            ViewStructure newChild = viewStructure.newChild(addChildCount);
            newChild.setAutofillId(m5Var.c, intValue);
            newChild.setId(intValue, m5Var.a.getContext().getPackageName(), null, null);
            newChild.setAutofillType(1);
            throw null;
        }
    }
}
