package defpackage;

import android.content.Context;
import android.support.v7.view.menu.ExpandedMenuView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
/* compiled from: PG */
/* renamed from: fc  reason: default package */
/* loaded from: classes.dex */
public final class fc implements AdapterView.OnItemClickListener, fs {
    Context a;
    public LayoutInflater b;
    fg c;
    public ExpandedMenuView d;
    public fr e;
    public fb f;

    public fc(Context context) {
        this.a = context;
        this.b = LayoutInflater.from(context);
    }

    public final ListAdapter a() {
        if (this.f == null) {
            this.f = new fb(this);
        }
        return this.f;
    }

    @Override // defpackage.fs
    public final void b(Context context, fg fgVar) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = fgVar;
        fb fbVar = this.f;
        if (fbVar != null) {
            fbVar.notifyDataSetChanged();
        }
    }

    @Override // defpackage.fs
    public final void c(fg fgVar, boolean z) {
        fr frVar = this.e;
        if (frVar != null) {
            frVar.a(fgVar, z);
        }
    }

    @Override // defpackage.fs
    public final void d(fr frVar) {
        throw null;
    }

    @Override // defpackage.fs
    public final boolean e() {
        return false;
    }

    @Override // defpackage.fs
    public final boolean f(ga gaVar) {
        if (!gaVar.hasVisibleItems()) {
            return false;
        }
        fh fhVar = new fh(gaVar);
        fg fgVar = fhVar.a;
        ct ctVar = new ct(fgVar.a);
        fhVar.c = new fc(ctVar.a());
        fc fcVar = fhVar.c;
        fcVar.e = fhVar;
        fhVar.a.g(fcVar);
        ListAdapter a = fhVar.c.a();
        cp cpVar = ctVar.a;
        cpVar.o = a;
        cpVar.p = fhVar;
        View view = fgVar.g;
        if (view != null) {
            cpVar.e = view;
        } else {
            ctVar.c(fgVar.f);
            ctVar.i(fgVar.e);
        }
        ctVar.a.m = fhVar;
        fhVar.b = ctVar.b();
        fhVar.b.setOnDismissListener(fhVar);
        WindowManager.LayoutParams attributes = fhVar.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        fhVar.b.show();
        fr frVar = this.e;
        if (frVar != null) {
            frVar.b(gaVar);
            return true;
        }
        return true;
    }

    @Override // defpackage.fs
    public final boolean g(fi fiVar) {
        return false;
    }

    @Override // defpackage.fs
    public final boolean h(fi fiVar) {
        return false;
    }

    @Override // defpackage.fs
    public final void i() {
        fb fbVar = this.f;
        if (fbVar != null) {
            fbVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.A(this.f.getItem(i), this, 0);
    }
}
