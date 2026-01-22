package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import android.widget.ListView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hp  reason: default package */
/* loaded from: classes.dex */
public final class hp implements DialogInterface.OnClickListener, hx {
    cu a;
    final /* synthetic */ hy b;
    private ListAdapter c;
    private CharSequence d;

    public hp(hy hyVar) {
        this.b = hyVar;
    }

    @Override // defpackage.hx
    public final int a() {
        return 0;
    }

    @Override // defpackage.hx
    public final int b() {
        return 0;
    }

    @Override // defpackage.hx
    public final Drawable c() {
        return null;
    }

    @Override // defpackage.hx
    public final CharSequence d() {
        return this.d;
    }

    @Override // defpackage.hx
    public final void e(ListAdapter listAdapter) {
        this.c = listAdapter;
    }

    @Override // defpackage.hx
    public final void f(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.hx
    public final void g(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.hx
    public final void h(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.hx
    public final void i(CharSequence charSequence) {
        this.d = charSequence;
    }

    @Override // defpackage.hx
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.hx
    public final void k() {
        cu cuVar = this.a;
        if (cuVar != null) {
            cuVar.dismiss();
            this.a = null;
        }
    }

    @Override // defpackage.hx
    public final void l(int i, int i2) {
        if (this.c == null) {
            return;
        }
        ct ctVar = new ct(this.b.a);
        CharSequence charSequence = this.d;
        if (charSequence != null) {
            ctVar.i(charSequence);
        }
        ListAdapter listAdapter = this.c;
        hy hyVar = this.b;
        cp cpVar = ctVar.a;
        int selectedItemPosition = hyVar.getSelectedItemPosition();
        cpVar.o = listAdapter;
        cpVar.p = this;
        cpVar.v = selectedItemPosition;
        cpVar.u = true;
        cu b = ctVar.b();
        this.a = b;
        ListView listView = b.a.f;
        listView.setTextDirection(i);
        listView.setTextAlignment(i2);
        this.a.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.b.setSelection(i);
        if (this.b.getOnItemClickListener() != null) {
            this.b.performItemClick(null, i, this.c.getItemId(i));
        }
        k();
    }

    @Override // defpackage.hx
    public final boolean u() {
        cu cuVar = this.a;
        if (cuVar != null) {
            return cuVar.isShowing();
        }
        return false;
    }
}
