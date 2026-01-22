package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.a;
import androidx.appcompat.app.h;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.l1;
import androidx.appcompat.widget.p2;
import androidx.core.view.v0;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class u extends androidx.appcompat.app.a {

    /* renamed from: a  reason: collision with root package name */
    final l1 f518a;

    /* renamed from: b  reason: collision with root package name */
    final Window.Callback f519b;

    /* renamed from: c  reason: collision with root package name */
    final h.g f520c;

    /* renamed from: d  reason: collision with root package name */
    boolean f521d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f522e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f523f;

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<a.b> f524g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private final Runnable f525h = new a();

    /* renamed from: i  reason: collision with root package name */
    private final Toolbar.h f526i;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.B();
        }
    }

    /* loaded from: classes.dex */
    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return u.this.f519b.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class c implements m.a {

        /* renamed from: e  reason: collision with root package name */
        private boolean f529e;

        c() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z9) {
            if (this.f529e) {
                return;
            }
            this.f529e = true;
            u.this.f518a.i();
            u.this.f519b.onPanelClosed(108, gVar);
            this.f529e = false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            u.this.f519b.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class d implements g.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (u.this.f518a.c()) {
                u.this.f519b.onPanelClosed(108, gVar);
            } else if (u.this.f519b.onPreparePanel(0, null, gVar)) {
                u.this.f519b.onMenuOpened(108, gVar);
            }
        }
    }

    /* loaded from: classes.dex */
    private class e implements h.g {
        e() {
        }

        @Override // androidx.appcompat.app.h.g
        public boolean a(int i10) {
            if (i10 == 0) {
                u uVar = u.this;
                if (uVar.f521d) {
                    return false;
                }
                uVar.f518a.d();
                u.this.f521d = true;
                return false;
            }
            return false;
        }

        @Override // androidx.appcompat.app.h.g
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(u.this.f518a.getContext());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f526i = bVar;
        w0.h.k(toolbar);
        p2 p2Var = new p2(toolbar, false);
        this.f518a = p2Var;
        this.f519b = (Window.Callback) w0.h.k(callback);
        p2Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        p2Var.setWindowTitle(charSequence);
        this.f520c = new e();
    }

    private Menu A() {
        if (!this.f522e) {
            this.f518a.q(new c(), new d());
            this.f522e = true;
        }
        return this.f518a.m();
    }

    void B() {
        Menu A = A();
        androidx.appcompat.view.menu.g gVar = A instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) A : null;
        if (gVar != null) {
            gVar.e0();
        }
        try {
            A.clear();
            if (!this.f519b.onCreatePanelMenu(0, A) || !this.f519b.onPreparePanel(0, null, A)) {
                A.clear();
            }
        } finally {
            if (gVar != null) {
                gVar.d0();
            }
        }
    }

    public void C(int i10, int i11) {
        this.f518a.l((i10 & i11) | ((~i11) & this.f518a.u()));
    }

    @Override // androidx.appcompat.app.a
    public boolean f() {
        return this.f518a.g();
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        if (this.f518a.k()) {
            this.f518a.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z9) {
        if (z9 == this.f523f) {
            return;
        }
        this.f523f = z9;
        int size = this.f524g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f524g.get(i10).onMenuVisibilityChanged(z9);
        }
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f518a.u();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        return this.f518a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public void k() {
        this.f518a.r(8);
    }

    @Override // androidx.appcompat.app.a
    public boolean l() {
        this.f518a.s().removeCallbacks(this.f525h);
        v0.j0(this.f518a.s(), this.f525h);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean m() {
        return this.f518a.getVisibility() == 0;
    }

    @Override // androidx.appcompat.app.a
    public void n(Configuration configuration) {
        super.n(configuration);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.app.a
    public void o() {
        this.f518a.s().removeCallbacks(this.f525h);
    }

    @Override // androidx.appcompat.app.a
    public boolean p(int i10, KeyEvent keyEvent) {
        Menu A = A();
        if (A != null) {
            A.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            return A.performShortcut(i10, keyEvent, 0);
        }
        return false;
    }

    @Override // androidx.appcompat.app.a
    public boolean q(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            r();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean r() {
        return this.f518a.h();
    }

    @Override // androidx.appcompat.app.a
    public void s(Drawable drawable) {
        this.f518a.b(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z9) {
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z9) {
        C(z9 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void v(boolean z9) {
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f518a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void x(CharSequence charSequence) {
        this.f518a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void y() {
        this.f518a.r(0);
    }
}
