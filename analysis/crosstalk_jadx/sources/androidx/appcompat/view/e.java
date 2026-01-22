package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class e extends b implements g.a {

    /* renamed from: g  reason: collision with root package name */
    private Context f586g;

    /* renamed from: h  reason: collision with root package name */
    private ActionBarContextView f587h;

    /* renamed from: i  reason: collision with root package name */
    private b.a f588i;

    /* renamed from: j  reason: collision with root package name */
    private WeakReference<View> f589j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f590k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f591l;

    /* renamed from: m  reason: collision with root package name */
    private androidx.appcompat.view.menu.g f592m;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z9) {
        this.f586g = context;
        this.f587h = actionBarContextView;
        this.f588i = aVar;
        androidx.appcompat.view.menu.g S = new androidx.appcompat.view.menu.g(actionBarContextView.getContext()).S(1);
        this.f592m = S;
        S.R(this);
        this.f591l = z9;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        return this.f588i.d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        k();
        this.f587h.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f590k) {
            return;
        }
        this.f590k = true;
        this.f588i.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference<View> weakReference = this.f589j;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f592m;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f587h.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f587h.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f587h.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f588i.c(this, this.f592m);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f587h.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f587h.setCustomView(view);
        this.f589j = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i10) {
        o(this.f586g.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f587h.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i10) {
        r(this.f586g.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f587h.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z9) {
        super.s(z9);
        this.f587h.setTitleOptional(z9);
    }
}
