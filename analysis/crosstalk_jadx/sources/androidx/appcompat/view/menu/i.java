package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.n;
import androidx.core.view.b;
import com.google.android.libraries.barhopper.RecognitionOptions;
/* loaded from: classes.dex */
public final class i implements t0.b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* renamed from: a  reason: collision with root package name */
    private final int f787a;

    /* renamed from: b  reason: collision with root package name */
    private final int f788b;

    /* renamed from: c  reason: collision with root package name */
    private final int f789c;

    /* renamed from: d  reason: collision with root package name */
    private final int f790d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f791e;

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f792f;

    /* renamed from: g  reason: collision with root package name */
    private Intent f793g;

    /* renamed from: h  reason: collision with root package name */
    private char f794h;

    /* renamed from: j  reason: collision with root package name */
    private char f796j;

    /* renamed from: l  reason: collision with root package name */
    private Drawable f798l;

    /* renamed from: n  reason: collision with root package name */
    g f800n;

    /* renamed from: o  reason: collision with root package name */
    private r f801o;

    /* renamed from: p  reason: collision with root package name */
    private Runnable f802p;

    /* renamed from: q  reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f803q;

    /* renamed from: r  reason: collision with root package name */
    private CharSequence f804r;

    /* renamed from: s  reason: collision with root package name */
    private CharSequence f805s;

    /* renamed from: z  reason: collision with root package name */
    private int f812z;

    /* renamed from: i  reason: collision with root package name */
    private int f795i = RecognitionOptions.AZTEC;

    /* renamed from: k  reason: collision with root package name */
    private int f797k = RecognitionOptions.AZTEC;

    /* renamed from: m  reason: collision with root package name */
    private int f799m = 0;

    /* renamed from: t  reason: collision with root package name */
    private ColorStateList f806t = null;

    /* renamed from: u  reason: collision with root package name */
    private PorterDuff.Mode f807u = null;

    /* renamed from: v  reason: collision with root package name */
    private boolean f808v = false;

    /* renamed from: w  reason: collision with root package name */
    private boolean f809w = false;

    /* renamed from: x  reason: collision with root package name */
    private boolean f810x = false;

    /* renamed from: y  reason: collision with root package name */
    private int f811y = 16;
    private boolean D = false;

    /* loaded from: classes.dex */
    class a implements b.InterfaceC0039b {
        a() {
        }

        @Override // androidx.core.view.b.InterfaceC0039b
        public void onActionProviderVisibilityChanged(boolean z9) {
            i iVar = i.this;
            iVar.f800n.J(iVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(g gVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f800n = gVar;
        this.f787a = i11;
        this.f788b = i10;
        this.f789c = i12;
        this.f790d = i13;
        this.f791e = charSequence;
        this.f812z = i14;
    }

    private static void d(StringBuilder sb, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f810x && (this.f808v || this.f809w)) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            if (this.f808v) {
                androidx.core.graphics.drawable.a.o(drawable, this.f806t);
            }
            if (this.f809w) {
                androidx.core.graphics.drawable.a.p(drawable, this.f807u);
            }
            this.f810x = false;
        }
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f800n.H() && g() != 0;
    }

    public boolean B() {
        return (this.f812z & 4) == 4;
    }

    @Override // t0.b
    public t0.b a(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.h();
        }
        this.A = null;
        this.B = bVar;
        this.f800n.K(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.j(new a());
        }
        return this;
    }

    @Override // t0.b
    public androidx.core.view.b b() {
        return this.B;
    }

    public void c() {
        this.f800n.I(this);
    }

    @Override // t0.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f812z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f800n.f(this);
        }
        return false;
    }

    @Override // t0.b, android.view.MenuItem
    public boolean expandActionView() {
        if (j()) {
            MenuItem.OnActionExpandListener onActionExpandListener = this.C;
            if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
                return this.f800n.k(this);
            }
            return false;
        }
        return false;
    }

    public int f() {
        return this.f790d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public char g() {
        return this.f800n.G() ? this.f796j : this.f794h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // t0.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.B;
        if (bVar != null) {
            View d10 = bVar.d(this);
            this.A = d10;
            return d10;
        }
        return null;
    }

    @Override // t0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f797k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f796j;
    }

    @Override // t0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f804r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f788b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f798l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f799m != 0) {
            Drawable b10 = i.a.b(this.f800n.u(), this.f799m);
            this.f799m = 0;
            this.f798l = b10;
            return e(b10);
        }
        return null;
    }

    @Override // t0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f806t;
    }

    @Override // t0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f807u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f793g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f787a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // t0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f795i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f794h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f789c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f801o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f791e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f792f;
        return charSequence != null ? charSequence : this.f791e;
    }

    @Override // t0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f805s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String h() {
        int i10;
        char g10 = g();
        if (g10 == 0) {
            return "";
        }
        Resources resources = this.f800n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f800n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(h.h.f9247k));
        }
        int i11 = this.f800n.G() ? this.f797k : this.f795i;
        d(sb, i11, 65536, resources.getString(h.h.f9243g));
        d(sb, i11, RecognitionOptions.AZTEC, resources.getString(h.h.f9239c));
        d(sb, i11, 2, resources.getString(h.h.f9238b));
        d(sb, i11, 1, resources.getString(h.h.f9244h));
        d(sb, i11, 4, resources.getString(h.h.f9246j));
        d(sb, i11, 8, resources.getString(h.h.f9242f));
        if (g10 == '\b') {
            i10 = h.h.f9240d;
        } else if (g10 == '\n') {
            i10 = h.h.f9241e;
        } else if (g10 != ' ') {
            sb.append(g10);
            return sb.toString();
        } else {
            i10 = h.h.f9245i;
        }
        sb.append(resources.getString(i10));
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f801o != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence i(n.a aVar) {
        return (aVar == null || !aVar.c()) ? getTitle() : getTitleCondensed();
    }

    @Override // t0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f811y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f811y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f811y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        return (bVar == null || !bVar.g()) ? (this.f811y & 8) == 0 : (this.f811y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f812z & 8) != 0) {
            if (this.A == null && (bVar = this.B) != null) {
                this.A = bVar.d(this);
            }
            return this.A != null;
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f803q;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(this)) {
            g gVar = this.f800n;
            if (gVar.h(gVar, this)) {
                return true;
            }
            Runnable runnable = this.f802p;
            if (runnable != null) {
                runnable.run();
                return true;
            }
            if (this.f793g != null) {
                try {
                    this.f800n.u().startActivity(this.f793g);
                    return true;
                } catch (ActivityNotFoundException e10) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
                }
            }
            androidx.core.view.b bVar = this.B;
            return bVar != null && bVar.e();
        }
        return true;
    }

    public boolean l() {
        return (this.f811y & 32) == 32;
    }

    public boolean m() {
        return (this.f811y & 4) != 0;
    }

    public boolean n() {
        return (this.f812z & 1) == 1;
    }

    public boolean o() {
        return (this.f812z & 2) == 2;
    }

    @Override // t0.b, android.view.MenuItem
    /* renamed from: p */
    public t0.b setActionView(int i10) {
        Context u9 = this.f800n.u();
        setActionView(LayoutInflater.from(u9).inflate(i10, (ViewGroup) new LinearLayout(u9), false));
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    /* renamed from: q */
    public t0.b setActionView(View view) {
        int i10;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f787a) > 0) {
            view.setId(i10);
        }
        this.f800n.I(this);
        return this;
    }

    public void r(boolean z9) {
        this.D = z9;
        this.f800n.K(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(boolean z9) {
        int i10 = this.f811y;
        int i11 = (z9 ? 2 : 0) | (i10 & (-3));
        this.f811y = i11;
        if (i10 != i11) {
            this.f800n.K(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f796j == c10) {
            return this;
        }
        this.f796j = Character.toLowerCase(c10);
        this.f800n.K(false);
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f796j == c10 && this.f797k == i10) {
            return this;
        }
        this.f796j = Character.toLowerCase(c10);
        this.f797k = KeyEvent.normalizeMetaState(i10);
        this.f800n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z9) {
        int i10 = this.f811y;
        int i11 = (z9 ? 1 : 0) | (i10 & (-2));
        this.f811y = i11;
        if (i10 != i11) {
            this.f800n.K(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z9) {
        if ((this.f811y & 4) != 0) {
            this.f800n.T(this);
        } else {
            s(z9);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public t0.b setContentDescription(CharSequence charSequence) {
        this.f804r = charSequence;
        this.f800n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z9) {
        this.f811y = z9 ? this.f811y | 16 : this.f811y & (-17);
        this.f800n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f798l = null;
        this.f799m = i10;
        this.f810x = true;
        this.f800n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f799m = 0;
        this.f798l = drawable;
        this.f810x = true;
        this.f800n.K(false);
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f806t = colorStateList;
        this.f808v = true;
        this.f810x = true;
        this.f800n.K(false);
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f807u = mode;
        this.f809w = true;
        this.f810x = true;
        this.f800n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f793g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f794h == c10) {
            return this;
        }
        this.f794h = c10;
        this.f800n.K(false);
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f794h == c10 && this.f795i == i10) {
            return this;
        }
        this.f794h = c10;
        this.f795i = KeyEvent.normalizeMetaState(i10);
        this.f800n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f803q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f794h = c10;
        this.f796j = Character.toLowerCase(c11);
        this.f800n.K(false);
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f794h = c10;
        this.f795i = KeyEvent.normalizeMetaState(i10);
        this.f796j = Character.toLowerCase(c11);
        this.f797k = KeyEvent.normalizeMetaState(i11);
        this.f800n.K(false);
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f812z = i10;
        this.f800n.I(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f800n.u().getString(i10));
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f791e = charSequence;
        this.f800n.K(false);
        r rVar = this.f801o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f792f = charSequence;
        this.f800n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public t0.b setTooltipText(CharSequence charSequence) {
        this.f805s = charSequence;
        this.f800n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z9) {
        if (y(z9)) {
            this.f800n.J(this);
        }
        return this;
    }

    public void t(boolean z9) {
        this.f811y = (z9 ? 4 : 0) | (this.f811y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f791e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z9) {
        this.f811y = z9 ? this.f811y | 32 : this.f811y & (-33);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // t0.b, android.view.MenuItem
    /* renamed from: w */
    public t0.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public void x(r rVar) {
        this.f801o = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y(boolean z9) {
        int i10 = this.f811y;
        int i11 = (z9 ? 0 : 8) | (i10 & (-9));
        this.f811y = i11;
        return i10 != i11;
    }

    public boolean z() {
        return this.f800n.A();
    }
}
