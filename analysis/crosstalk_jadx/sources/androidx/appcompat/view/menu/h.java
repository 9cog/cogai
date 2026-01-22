package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.c;
import androidx.appcompat.view.menu.m;
/* loaded from: classes.dex */
class h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* renamed from: e  reason: collision with root package name */
    private g f783e;

    /* renamed from: f  reason: collision with root package name */
    private androidx.appcompat.app.c f784f;

    /* renamed from: g  reason: collision with root package name */
    e f785g;

    /* renamed from: h  reason: collision with root package name */
    private m.a f786h;

    public h(g gVar) {
        this.f783e = gVar;
    }

    public void a() {
        androidx.appcompat.app.c cVar = this.f784f;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void b(g gVar, boolean z9) {
        if (z9 || gVar == this.f783e) {
            a();
        }
        m.a aVar = this.f786h;
        if (aVar != null) {
            aVar.b(gVar, z9);
        }
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean c(g gVar) {
        m.a aVar = this.f786h;
        if (aVar != null) {
            return aVar.c(gVar);
        }
        return false;
    }

    public void d(IBinder iBinder) {
        g gVar = this.f783e;
        c.a aVar = new c.a(gVar.u());
        e eVar = new e(aVar.b(), h.g.f9226j);
        this.f785g = eVar;
        eVar.h(this);
        this.f783e.b(this.f785g);
        aVar.c(this.f785g.a(), this);
        View y9 = gVar.y();
        if (y9 != null) {
            aVar.d(y9);
        } else {
            aVar.e(gVar.w()).n(gVar.x());
        }
        aVar.j(this);
        androidx.appcompat.app.c a10 = aVar.a();
        this.f784f = a10;
        a10.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f784f.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f784f.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f783e.L((i) this.f785g.a().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f785g.b(this.f783e, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f784f.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f784f.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f783e.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f783e.performShortcut(i10, keyEvent, 0);
    }
}
