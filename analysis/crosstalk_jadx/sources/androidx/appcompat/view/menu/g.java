package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.s2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class g implements t0.a {
    private static final int[] A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a  reason: collision with root package name */
    private final Context f757a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f758b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f759c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f760d;

    /* renamed from: e  reason: collision with root package name */
    private a f761e;

    /* renamed from: m  reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f769m;

    /* renamed from: n  reason: collision with root package name */
    CharSequence f770n;

    /* renamed from: o  reason: collision with root package name */
    Drawable f771o;

    /* renamed from: p  reason: collision with root package name */
    View f772p;

    /* renamed from: x  reason: collision with root package name */
    private i f780x;

    /* renamed from: z  reason: collision with root package name */
    private boolean f782z;

    /* renamed from: l  reason: collision with root package name */
    private int f768l = 0;

    /* renamed from: q  reason: collision with root package name */
    private boolean f773q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f774r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f775s = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f776t = false;

    /* renamed from: u  reason: collision with root package name */
    private boolean f777u = false;

    /* renamed from: v  reason: collision with root package name */
    private ArrayList<i> f778v = new ArrayList<>();

    /* renamed from: w  reason: collision with root package name */
    private CopyOnWriteArrayList<WeakReference<m>> f779w = new CopyOnWriteArrayList<>();

    /* renamed from: y  reason: collision with root package name */
    private boolean f781y = false;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<i> f762f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<i> f763g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private boolean f764h = true;

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<i> f765i = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<i> f766j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private boolean f767k = true;

    /* loaded from: classes.dex */
    public interface a {
        boolean a(g gVar, MenuItem menuItem);

        void b(g gVar);
    }

    /* loaded from: classes.dex */
    public interface b {
        boolean a(i iVar);
    }

    public g(Context context) {
        this.f757a = context;
        this.f758b = context.getResources();
        c0(true);
    }

    private static int B(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = A;
            if (i11 < iArr.length) {
                return (i10 & 65535) | (iArr[i11] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void N(int i10, boolean z9) {
        if (i10 < 0 || i10 >= this.f762f.size()) {
            return;
        }
        this.f762f.remove(i10);
        if (z9) {
            K(true);
        }
    }

    private void W(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources C = C();
        if (view != null) {
            this.f772p = view;
            this.f770n = null;
            this.f771o = null;
        } else {
            if (i10 > 0) {
                this.f770n = C.getText(i10);
            } else if (charSequence != null) {
                this.f770n = charSequence;
            }
            if (i11 > 0) {
                this.f771o = androidx.core.content.a.d(u(), i11);
            } else if (drawable != null) {
                this.f771o = drawable;
            }
            this.f772p = null;
        }
        K(false);
    }

    private void c0(boolean z9) {
        boolean z10 = true;
        this.f760d = (z9 && this.f758b.getConfiguration().keyboard != 1 && s2.l(ViewConfiguration.get(this.f757a), this.f757a)) ? false : false;
    }

    private i g(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new i(this, i10, i11, i12, i13, charSequence, i14);
    }

    private void i(boolean z9) {
        if (this.f779w.isEmpty()) {
            return;
        }
        e0();
        Iterator<WeakReference<m>> it = this.f779w.iterator();
        while (it.hasNext()) {
            WeakReference<m> next = it.next();
            m mVar = next.get();
            if (mVar == null) {
                this.f779w.remove(next);
            } else {
                mVar.d(z9);
            }
        }
        d0();
    }

    private boolean j(r rVar, m mVar) {
        if (this.f779w.isEmpty()) {
            return false;
        }
        boolean k10 = mVar != null ? mVar.k(rVar) : false;
        Iterator<WeakReference<m>> it = this.f779w.iterator();
        while (it.hasNext()) {
            WeakReference<m> next = it.next();
            m mVar2 = next.get();
            if (mVar2 == null) {
                this.f779w.remove(next);
            } else if (!k10) {
                k10 = mVar2.k(rVar);
            }
        }
        return k10;
    }

    private static int n(ArrayList<i> arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f776t;
    }

    Resources C() {
        return this.f758b;
    }

    public g D() {
        return this;
    }

    public ArrayList<i> E() {
        if (this.f764h) {
            this.f763g.clear();
            int size = this.f762f.size();
            for (int i10 = 0; i10 < size; i10++) {
                i iVar = this.f762f.get(i10);
                if (iVar.isVisible()) {
                    this.f763g.add(iVar);
                }
            }
            this.f764h = false;
            this.f767k = true;
            return this.f763g;
        }
        return this.f763g;
    }

    public boolean F() {
        return this.f781y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean G() {
        return this.f759c;
    }

    public boolean H() {
        return this.f760d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I(i iVar) {
        this.f767k = true;
        K(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(i iVar) {
        this.f764h = true;
        K(true);
    }

    public void K(boolean z9) {
        if (this.f773q) {
            this.f774r = true;
            if (z9) {
                this.f775s = true;
                return;
            }
            return;
        }
        if (z9) {
            this.f764h = true;
            this.f767k = true;
        }
        i(z9);
    }

    public boolean L(MenuItem menuItem, int i10) {
        return M(menuItem, null, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
        if (r1 != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
        e(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
        if ((r9 & 1) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
        if (r1 == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean M(MenuItem menuItem, m mVar, int i10) {
        i iVar = (i) menuItem;
        if (iVar == null || !iVar.isEnabled()) {
            return false;
        }
        boolean k10 = iVar.k();
        androidx.core.view.b b10 = iVar.b();
        boolean z9 = b10 != null && b10.a();
        if (iVar.j()) {
            k10 |= iVar.expandActionView();
        } else if (iVar.hasSubMenu() || z9) {
            if ((i10 & 4) == 0) {
                e(false);
            }
            if (!iVar.hasSubMenu()) {
                iVar.x(new r(u(), this, iVar));
            }
            r rVar = (r) iVar.getSubMenu();
            if (z9) {
                b10.f(rVar);
            }
            k10 |= j(rVar, mVar);
        }
    }

    public void O(m mVar) {
        Iterator<WeakReference<m>> it = this.f779w.iterator();
        while (it.hasNext()) {
            WeakReference<m> next = it.next();
            m mVar2 = next.get();
            if (mVar2 == null || mVar2 == mVar) {
                this.f779w.remove(next);
            }
        }
    }

    public void P(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(t());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).P(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (findItem = findItem(i11)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    public void Q(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).Q(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(t(), sparseArray);
        }
    }

    public void R(a aVar) {
        this.f761e = aVar;
    }

    public g S(int i10) {
        this.f768l = i10;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f762f.size();
        e0();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = this.f762f.get(i10);
            if (iVar.getGroupId() == groupId && iVar.m() && iVar.isCheckable()) {
                iVar.s(iVar == menuItem);
            }
        }
        d0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g U(int i10) {
        W(0, null, i10, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g V(Drawable drawable) {
        W(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g X(int i10) {
        W(i10, null, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g Y(CharSequence charSequence) {
        W(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g Z(View view) {
        W(0, null, 0, null, view);
        return this;
    }

    protected MenuItem a(int i10, int i11, int i12, CharSequence charSequence) {
        int B = B(i12);
        i g10 = g(i10, i11, i12, B, charSequence, this.f768l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f769m;
        if (contextMenuInfo != null) {
            g10.v(contextMenuInfo);
        }
        ArrayList<i> arrayList = this.f762f;
        arrayList.add(n(arrayList, B), g10);
        K(true);
        return g10;
    }

    public void a0(boolean z9) {
        this.f776t = z9;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return a(0, 0, 0, this.f758b.getString(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f758b.getString(i13));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f757a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f758b.getString(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f758b.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        i iVar = (i) a(i10, i11, i12, charSequence);
        r rVar = new r(this.f757a, this, iVar);
        iVar.x(rVar);
        return rVar;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(m mVar) {
        c(mVar, this.f757a);
    }

    public void b0(boolean z9) {
        this.f782z = z9;
    }

    public void c(m mVar, Context context) {
        this.f779w.add(new WeakReference<>(mVar));
        mVar.i(context, this);
        this.f767k = true;
    }

    @Override // android.view.Menu
    public void clear() {
        i iVar = this.f780x;
        if (iVar != null) {
            f(iVar);
        }
        this.f762f.clear();
        K(true);
    }

    public void clearHeader() {
        this.f771o = null;
        this.f770n = null;
        this.f772p = null;
        K(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f761e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        this.f773q = false;
        if (this.f774r) {
            this.f774r = false;
            K(this.f775s);
        }
    }

    public final void e(boolean z9) {
        if (this.f777u) {
            return;
        }
        this.f777u = true;
        Iterator<WeakReference<m>> it = this.f779w.iterator();
        while (it.hasNext()) {
            WeakReference<m> next = it.next();
            m mVar = next.get();
            if (mVar == null) {
                this.f779w.remove(next);
            } else {
                mVar.b(this, z9);
            }
        }
        this.f777u = false;
    }

    public void e0() {
        if (this.f773q) {
            return;
        }
        this.f773q = true;
        this.f774r = false;
        this.f775s = false;
    }

    public boolean f(i iVar) {
        boolean z9 = false;
        if (!this.f779w.isEmpty() && this.f780x == iVar) {
            e0();
            Iterator<WeakReference<m>> it = this.f779w.iterator();
            while (it.hasNext()) {
                WeakReference<m> next = it.next();
                m mVar = next.get();
                if (mVar == null) {
                    this.f779w.remove(next);
                } else {
                    z9 = mVar.f(this, iVar);
                    if (z9) {
                        break;
                    }
                }
            }
            d0();
            if (z9) {
                this.f780x = null;
            }
        }
        return z9;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        MenuItem findItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f762f.get(i11);
            if (iVar.getItemId() == i10) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (findItem = iVar.getSubMenu().findItem(i10)) != null) {
                return findItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return this.f762f.get(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(g gVar, MenuItem menuItem) {
        a aVar = this.f761e;
        return aVar != null && aVar.a(gVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f782z) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f762f.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return p(i10, keyEvent) != null;
    }

    public boolean k(i iVar) {
        boolean z9 = false;
        if (this.f779w.isEmpty()) {
            return false;
        }
        e0();
        Iterator<WeakReference<m>> it = this.f779w.iterator();
        while (it.hasNext()) {
            WeakReference<m> next = it.next();
            m mVar = next.get();
            if (mVar == null) {
                this.f779w.remove(next);
            } else {
                z9 = mVar.g(this, iVar);
                if (z9) {
                    break;
                }
            }
        }
        d0();
        if (z9) {
            this.f780x = iVar;
        }
        return z9;
    }

    public int l(int i10) {
        return m(i10, 0);
    }

    public int m(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (this.f762f.get(i11).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public int o(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f762f.get(i11).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    i p(int i10, KeyEvent keyEvent) {
        ArrayList<i> arrayList = this.f778v;
        arrayList.clear();
        q(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean G = G();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = arrayList.get(i11);
            char alphabeticShortcut = G ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (G && alphabeticShortcut == '\b' && i10 == 67))) {
                return iVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return L(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        i p10 = p(i10, keyEvent);
        boolean L = p10 != null ? L(p10, i11) : false;
        if ((i11 & 2) != 0) {
            e(true);
        }
        return L;
    }

    void q(List<i> list, int i10, KeyEvent keyEvent) {
        boolean G = G();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            int size = this.f762f.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar = this.f762f.get(i11);
                if (iVar.hasSubMenu()) {
                    ((g) iVar.getSubMenu()).q(list, i10, keyEvent);
                }
                char alphabeticShortcut = G ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
                if (((modifiers & 69647) == ((G ? iVar.getAlphabeticModifiers() : iVar.getNumericModifiers()) & 69647)) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (G && alphabeticShortcut == '\b' && i10 == 67)) && iVar.isEnabled()) {
                        list.add(iVar);
                    }
                }
            }
        }
    }

    public void r() {
        ArrayList<i> E = E();
        if (this.f767k) {
            Iterator<WeakReference<m>> it = this.f779w.iterator();
            boolean z9 = false;
            while (it.hasNext()) {
                WeakReference<m> next = it.next();
                m mVar = next.get();
                if (mVar == null) {
                    this.f779w.remove(next);
                } else {
                    z9 |= mVar.e();
                }
            }
            if (z9) {
                this.f765i.clear();
                this.f766j.clear();
                int size = E.size();
                for (int i10 = 0; i10 < size; i10++) {
                    i iVar = E.get(i10);
                    (iVar.l() ? this.f765i : this.f766j).add(iVar);
                }
            } else {
                this.f765i.clear();
                this.f766j.clear();
                this.f766j.addAll(E());
            }
            this.f767k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        int l10 = l(i10);
        if (l10 >= 0) {
            int size = this.f762f.size() - l10;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || this.f762f.get(l10).getGroupId() != i10) {
                    break;
                }
                N(l10, false);
                i11 = i12;
            }
            K(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        N(o(i10), true);
    }

    public ArrayList<i> s() {
        r();
        return this.f765i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z9, boolean z10) {
        int size = this.f762f.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f762f.get(i11);
            if (iVar.getGroupId() == i10) {
                iVar.t(z10);
                iVar.setCheckable(z9);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z9) {
        this.f781y = z9;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z9) {
        int size = this.f762f.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f762f.get(i11);
            if (iVar.getGroupId() == i10) {
                iVar.setEnabled(z9);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z9) {
        int size = this.f762f.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f762f.get(i11);
            if (iVar.getGroupId() == i10 && iVar.y(z9)) {
                z10 = true;
            }
        }
        if (z10) {
            K(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z9) {
        this.f759c = z9;
        K(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f762f.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String t() {
        return "android:menu:actionviewstates";
    }

    public Context u() {
        return this.f757a;
    }

    public i v() {
        return this.f780x;
    }

    public Drawable w() {
        return this.f771o;
    }

    public CharSequence x() {
        return this.f770n;
    }

    public View y() {
        return this.f772p;
    }

    public ArrayList<i> z() {
        r();
        return this.f766j;
    }
}
