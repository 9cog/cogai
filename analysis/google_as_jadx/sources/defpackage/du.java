package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: du  reason: default package */
/* loaded from: classes.dex */
public class du extends nk {
    private dc a;
    private final vy b;

    public du(Context context, int i) {
        super(context, a(context, i));
        this.b = new vy() { // from class: dt
            @Override // defpackage.vy
            public final boolean bi(KeyEvent keyEvent) {
                return du.this.c(keyEvent);
            }
        };
        dc b = b();
        ((ds) b).D = a(context, i);
        b.o();
    }

    private static int a(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            return typedValue.resourceId;
        }
        return i;
    }

    private final void f() {
        wo.d(getWindow().getDecorView(), this);
        wp.f(getWindow().getDecorView(), this);
        a.af(getWindow().getDecorView(), this);
    }

    @Override // defpackage.nk, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        b().d(view, layoutParams);
    }

    public final dc b() {
        if (this.a == null) {
            int i = dc.b;
            this.a = new ds(getContext(), getWindow(), this);
        }
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean c(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        b().g();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        return wl.k(this.b, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        return b().c(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        b().f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.nk, android.app.Dialog
    public void onCreate(Bundle bundle) {
        b().e();
        super.onCreate(bundle);
        b().o();
    }

    @Override // defpackage.nk, android.app.Dialog
    protected final void onStop() {
        super.onStop();
        b().h();
    }

    @Override // defpackage.nk, android.app.Dialog
    public final void setContentView(int i) {
        f();
        b().j(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        b().m(getContext().getString(i));
    }

    @Override // defpackage.nk, android.app.Dialog
    public final void setContentView(View view) {
        f();
        b().k(view);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        b().m(charSequence);
    }

    @Override // defpackage.nk, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        b().l(view, layoutParams);
    }
}
