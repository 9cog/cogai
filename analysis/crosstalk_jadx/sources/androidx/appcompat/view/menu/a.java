package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.google.android.libraries.barhopper.RecognitionOptions;
/* loaded from: classes.dex */
public class a implements t0.b {

    /* renamed from: a  reason: collision with root package name */
    private final int f676a;

    /* renamed from: b  reason: collision with root package name */
    private final int f677b;

    /* renamed from: c  reason: collision with root package name */
    private final int f678c;

    /* renamed from: d  reason: collision with root package name */
    private CharSequence f679d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f680e;

    /* renamed from: f  reason: collision with root package name */
    private Intent f681f;

    /* renamed from: g  reason: collision with root package name */
    private char f682g;

    /* renamed from: i  reason: collision with root package name */
    private char f684i;

    /* renamed from: k  reason: collision with root package name */
    private Drawable f686k;

    /* renamed from: l  reason: collision with root package name */
    private Context f687l;

    /* renamed from: m  reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f688m;

    /* renamed from: n  reason: collision with root package name */
    private CharSequence f689n;

    /* renamed from: o  reason: collision with root package name */
    private CharSequence f690o;

    /* renamed from: h  reason: collision with root package name */
    private int f683h = RecognitionOptions.AZTEC;

    /* renamed from: j  reason: collision with root package name */
    private int f685j = RecognitionOptions.AZTEC;

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f691p = null;

    /* renamed from: q  reason: collision with root package name */
    private PorterDuff.Mode f692q = null;

    /* renamed from: r  reason: collision with root package name */
    private boolean f693r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f694s = false;

    /* renamed from: t  reason: collision with root package name */
    private int f695t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f687l = context;
        this.f676a = i11;
        this.f677b = i10;
        this.f678c = i13;
        this.f679d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f686k;
        if (drawable != null) {
            if (this.f693r || this.f694s) {
                Drawable r9 = androidx.core.graphics.drawable.a.r(drawable);
                this.f686k = r9;
                Drawable mutate = r9.mutate();
                this.f686k = mutate;
                if (this.f693r) {
                    androidx.core.graphics.drawable.a.o(mutate, this.f691p);
                }
                if (this.f694s) {
                    androidx.core.graphics.drawable.a.p(this.f686k, this.f692q);
                }
            }
        }
    }

    @Override // t0.b
    public t0.b a(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // t0.b
    public androidx.core.view.b b() {
        return null;
    }

    @Override // t0.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // t0.b, android.view.MenuItem
    /* renamed from: d */
    public t0.b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // t0.b, android.view.MenuItem
    /* renamed from: e */
    public t0.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // t0.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // t0.b, android.view.MenuItem
    /* renamed from: f */
    public t0.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // t0.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // t0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f685j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f684i;
    }

    @Override // t0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f689n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f677b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f686k;
    }

    @Override // t0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f691p;
    }

    @Override // t0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f692q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f681f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f676a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // t0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f683h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f682g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f678c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f679d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f680e;
        return charSequence != null ? charSequence : this.f679d;
    }

    @Override // t0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f690o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // t0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f695t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f695t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f695t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f695t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f684i = Character.toLowerCase(c10);
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f684i = Character.toLowerCase(c10);
        this.f685j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z9) {
        this.f695t = (z9 ? 1 : 0) | (this.f695t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z9) {
        this.f695t = (z9 ? 2 : 0) | (this.f695t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public t0.b setContentDescription(CharSequence charSequence) {
        this.f689n = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z9) {
        this.f695t = (z9 ? 16 : 0) | (this.f695t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f686k = androidx.core.content.a.d(this.f687l, i10);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f686k = drawable;
        c();
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f691p = colorStateList;
        this.f693r = true;
        c();
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f692q = mode;
        this.f694s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f681f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f682g = c10;
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f682g = c10;
        this.f683h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f688m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f682g = c10;
        this.f684i = Character.toLowerCase(c11);
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f682g = c10;
        this.f683h = KeyEvent.normalizeMetaState(i10);
        this.f684i = Character.toLowerCase(c11);
        this.f685j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // t0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f679d = this.f687l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f679d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f680e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public t0.b setTooltipText(CharSequence charSequence) {
        this.f690o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z9) {
        this.f695t = (this.f695t & 8) | (z9 ? 0 : 8);
        return this;
    }
}
