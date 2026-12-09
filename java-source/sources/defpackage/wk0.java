package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wk0 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public uk0 e;
    public vk0 f;
    public al0 g;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                uk0 uk0Var = this.e;
                if (uk0Var != null) {
                    cursor2.unregisterContentObserver(uk0Var);
                }
                vk0 vk0Var = this.f;
                if (vk0Var != null) {
                    cursor2.unregisterDataSetObserver(vk0Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                uk0 uk0Var2 = this.e;
                if (uk0Var2 != null) {
                    cursor.registerContentObserver(uk0Var2);
                }
                vk0 vk0Var2 = this.f;
                if (vk0Var2 != null) {
                    cursor.registerDataSetObserver(vk0Var2);
                }
                this.d = cursor.getColumnIndexOrThrow("_id");
                this.a = true;
                notifyDataSetChanged();
            } else {
                this.d = -1;
                this.a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.a) {
            return null;
        }
        this.c.moveToPosition(i);
        if (view == null) {
            xp4 xp4Var = (xp4) this;
            view = xp4Var.j.inflate(xp4Var.i, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        al0 al0Var = this.g;
        if (al0Var != null) {
            return al0Var;
        }
        al0 al0Var2 = new al0();
        al0Var2.a = this;
        this.g = al0Var2;
        return al0Var2;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null && cursor.moveToPosition(i)) {
            return this.c.getLong(this.d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.a) {
            kp.w("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            kp.w(ru3.j(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            xp4 xp4Var = (xp4) this;
            view = xp4Var.j.inflate(xp4Var.h, viewGroup, false);
            view.setTag(new wp4(view));
            ((ImageView) view.findViewById(2131296353)).setImageResource(xp4Var.o);
        }
        a(view, this.c);
        return view;
    }
}
