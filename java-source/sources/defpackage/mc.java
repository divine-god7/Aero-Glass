package defpackage;

import android.R;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mc {
    public final nc a;
    public final kc b;
    public final kc c;
    public final View d;

    public mc(nc ncVar, kc kcVar, kc kcVar2, View view) {
        this.a = ncVar;
        this.b = kcVar;
        this.c = kcVar2;
        this.d = view;
    }

    public final boolean a(Menu menu) {
        int i;
        gt4 gt4Var = (gt4) this.b.a();
        final byte b = 0;
        if (x92.j(gt4Var, null)) {
            return false;
        }
        menu.clear();
        List list = gt4Var.a;
        int size = list.size();
        final byte b2 = 1;
        int i2 = 0;
        int i3 = 1;
        int i4 = 1;
        while (i2 < size) {
            ft4 ft4Var = (ft4) list.get(i2);
            if (ft4Var instanceof ot4) {
                i = i3 + 1;
                Object obj = ft4Var.a;
                final ot4 ot4Var = (ot4) ft4Var;
                MenuItem add = menu.add(i4, x92.j(obj, rg6.a) ? R.id.cut : x92.j(obj, rg6.b) ? R.id.copy : x92.j(obj, rg6.c) ? R.id.paste : x92.j(obj, rg6.d) ? R.id.selectAll : x92.j(obj, rg6.e) ? R.id.autofill : i3, i3, ot4Var.b);
                add.setShowAsAction(2);
                add.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: lc
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        byte b3 = b;
                        Object obj2 = this;
                        Object obj3 = ot4Var;
                        switch (b3) {
                            case u42.s /* 0 */:
                                ((ot4) obj3).d.k(((mc) obj2).a);
                                break;
                            default:
                                Context context = (Context) obj3;
                                TextClassification textClassification = (TextClassification) obj2;
                                String text = textClassification.getText();
                                mh6.b(PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
                                break;
                        }
                        return true;
                    }
                });
            } else if (ft4Var instanceof vt4) {
                i = i3 + 1;
                final Context context = this.d.getContext();
                vt4 vt4Var = (vt4) ft4Var;
                final TextClassification textClassification = vt4Var.b;
                int i5 = vt4Var.c;
                Drawable drawable = vt4Var.d;
                if (i5 < 0) {
                    MenuItem add2 = menu.add(R.id.textAssist, R.id.textAssist, i3, textClassification.getLabel());
                    add2.setShowAsAction(2);
                    add2.setIcon(drawable);
                    add2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: lc
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            byte b3 = b2;
                            Object obj2 = textClassification;
                            Object obj3 = context;
                            switch (b3) {
                                case u42.s /* 0 */:
                                    ((ot4) obj3).d.k(((mc) obj2).a);
                                    break;
                                default:
                                    Context context2 = (Context) obj3;
                                    TextClassification textClassification2 = (TextClassification) obj2;
                                    String text = textClassification2.getText();
                                    mh6.b(PendingIntent.getActivity(context2, text != null ? text.hashCode() : 0, textClassification2.getIntent(), 201326592));
                                    break;
                            }
                            return true;
                        }
                    });
                } else {
                    byte b3 = i5 == 0 ? (byte) 1 : b;
                    final RemoteAction remoteAction = textClassification.getActions().get(i5);
                    MenuItem add3 = menu.add(R.id.textAssist, b3 != 0 ? (byte) 16908353 : b, i3, remoteAction.getTitle());
                    add3.setShowAsAction(b3 == 0 ? 0 : 2);
                    if (drawable != null) {
                        add3.setIcon(drawable);
                    }
                    add3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: kw4
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            mh6.b(remoteAction.getActionIntent());
                            return true;
                        }
                    });
                }
            } else {
                if (ft4Var instanceof tt4) {
                    i4++;
                }
                i2++;
                b = 0;
            }
            i3 = i;
            i2++;
            b = 0;
        }
        return true;
    }
}
