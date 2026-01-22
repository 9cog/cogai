package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
/* loaded from: classes.dex */
public class c extends m {

    /* renamed from: j  reason: collision with root package name */
    final AlertController f397j;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final AlertController.f f398a;

        /* renamed from: b  reason: collision with root package name */
        private final int f399b;

        public a(Context context) {
            this(context, c.j(context, 0));
        }

        public a(Context context, int i10) {
            this.f398a = new AlertController.f(new ContextThemeWrapper(context, c.j(context, i10)));
            this.f399b = i10;
        }

        public c a() {
            c cVar = new c(this.f398a.f357a, this.f399b);
            this.f398a.a(cVar.f397j);
            cVar.setCancelable(this.f398a.f374r);
            if (this.f398a.f374r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.f398a.f375s);
            cVar.setOnDismissListener(this.f398a.f376t);
            DialogInterface.OnKeyListener onKeyListener = this.f398a.f377u;
            if (onKeyListener != null) {
                cVar.setOnKeyListener(onKeyListener);
            }
            return cVar;
        }

        public Context b() {
            return this.f398a.f357a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f398a;
            fVar.f379w = listAdapter;
            fVar.f380x = onClickListener;
            return this;
        }

        public a d(View view) {
            this.f398a.f363g = view;
            return this;
        }

        public a e(Drawable drawable) {
            this.f398a.f360d = drawable;
            return this;
        }

        public a f(CharSequence charSequence) {
            this.f398a.f364h = charSequence;
            return this;
        }

        public a g(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f398a;
            fVar.f368l = fVar.f357a.getText(i10);
            this.f398a.f370n = onClickListener;
            return this;
        }

        public a h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f398a;
            fVar.f368l = charSequence;
            fVar.f370n = onClickListener;
            return this;
        }

        public a i(DialogInterface.OnCancelListener onCancelListener) {
            this.f398a.f375s = onCancelListener;
            return this;
        }

        public a j(DialogInterface.OnKeyListener onKeyListener) {
            this.f398a.f377u = onKeyListener;
            return this;
        }

        public a k(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f398a;
            fVar.f365i = fVar.f357a.getText(i10);
            this.f398a.f367k = onClickListener;
            return this;
        }

        public a l(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f398a;
            fVar.f365i = charSequence;
            fVar.f367k = onClickListener;
            return this;
        }

        public a m(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f398a;
            fVar.f379w = listAdapter;
            fVar.f380x = onClickListener;
            fVar.I = i10;
            fVar.H = true;
            return this;
        }

        public a n(CharSequence charSequence) {
            this.f398a.f362f = charSequence;
            return this;
        }

        public a o(View view) {
            AlertController.f fVar = this.f398a;
            fVar.f382z = view;
            fVar.f381y = 0;
            fVar.E = false;
            return this;
        }
    }

    protected c(Context context, int i10) {
        super(context, j(context, i10));
        this.f397j = new AlertController(getContext(), this, getWindow());
    }

    static int j(Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(h.a.f9129o, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView i() {
        return this.f397j.d();
    }

    public void k(View view) {
        this.f397j.s(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.m, androidx.activity.p, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f397j.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f397j.g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f397j.h(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.m, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f397j.q(charSequence);
    }
}
