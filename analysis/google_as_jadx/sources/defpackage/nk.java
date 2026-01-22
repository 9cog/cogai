package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
/* compiled from: PG */
/* renamed from: nk  reason: default package */
/* loaded from: classes.dex */
public class nk extends Dialog implements abc, ny, ajg {
    private final nx a;
    private aaz b;
    private final csx c;

    public nk(Context context, int i) {
        super(context, i);
        this.c = wp.y(this);
        this.a = new nx(new Runnable() { // from class: nj
            @Override // java.lang.Runnable
            public final void run() {
                nk.e(nk.this);
            }
        });
    }

    private final aaz a() {
        aaz aazVar = this.b;
        if (aazVar == null) {
            aaz aazVar2 = new aaz(this);
            this.b = aazVar2;
            return aazVar2;
        }
        return aazVar;
    }

    public static final void e(nk nkVar) {
        super.onBackPressed();
    }

    @Override // defpackage.abc
    public final aaz J() {
        return a();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ogo.e(view, "view");
        d();
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.ajg
    public final chy au() {
        return (chy) this.c.a;
    }

    public final void d() {
        Window window = getWindow();
        ogo.b(window);
        View decorView = window.getDecorView();
        ogo.d(decorView, "window!!.decorView");
        wo.d(decorView, this);
        Window window2 = getWindow();
        ogo.b(window2);
        View decorView2 = window2.getDecorView();
        ogo.d(decorView2, "window!!.decorView");
        a.af(decorView2, this);
        Window window3 = getWindow();
        ogo.b(window3);
        View decorView3 = window3.getDecorView();
        ogo.d(decorView3, "window!!.decorView");
        wp.f(decorView3, this);
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.a.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
        ogo.d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
        this.a.d(onBackInvokedDispatcher);
        this.c.c(bundle);
        a().b(aax.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        ogo.d(onSaveInstanceState, "super.onSaveInstanceState()");
        this.c.d(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected final void onStart() {
        super.onStart();
        a().b(aax.ON_RESUME);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onStop() {
        a().b(aax.ON_DESTROY);
        this.b = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        d();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        ogo.e(view, "view");
        d();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ogo.e(view, "view");
        d();
        super.setContentView(view, layoutParams);
    }
}
