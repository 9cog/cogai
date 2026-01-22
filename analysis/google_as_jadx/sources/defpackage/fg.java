package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* compiled from: PG */
/* renamed from: fg  reason: default package */
/* loaded from: classes.dex */
public class fg implements uq {
    private static final int[] k = {1, 4, 5, 3, 2, 0};
    public final Context a;
    public fe b;
    public final ArrayList c;
    public final ArrayList d;
    CharSequence e;
    Drawable f;
    View g;
    public fi i;
    public boolean j;
    private final Resources l;
    private boolean m;
    private final boolean n;
    private final ArrayList o;
    private boolean p;
    private final ArrayList q;
    private boolean r;
    private int s = 0;
    public boolean h = false;
    private boolean t = false;
    private boolean u = false;
    private boolean v = false;
    private final ArrayList w = new ArrayList();
    private final CopyOnWriteArrayList x = new CopyOnWriteArrayList();
    private boolean y = false;

    public fg(Context context) {
        boolean z = false;
        this.a = context;
        Resources resources = context.getResources();
        this.l = resources;
        this.c = new ArrayList();
        this.o = new ArrayList();
        this.p = true;
        this.d = new ArrayList();
        this.q = new ArrayList();
        this.r = true;
        if (resources.getConfiguration().keyboard != 1 && ViewConfiguration.get(context).shouldShowMenuShortcutsWhenKeyboardPresent()) {
            z = true;
        }
        this.n = z;
    }

    private final void E(int i, boolean z) {
        if (i >= 0 && i < this.c.size()) {
            this.c.remove(i);
            if (z) {
                l(true);
            }
        }
    }

    public final boolean A(MenuItem menuItem, fs fsVar, int i) {
        boolean z;
        boolean z2;
        fi fiVar = (fi) menuItem;
        if (fiVar != null && fiVar.isEnabled()) {
            boolean n = fiVar.n();
            wl wlVar = fiVar.p;
            if (wlVar != null && wlVar.c()) {
                z = true;
            } else {
                z = false;
            }
            if (fiVar.m()) {
                n |= fiVar.expandActionView();
                if (n) {
                    i(true);
                    return true;
                }
            } else if (!fiVar.hasSubMenu() && !z) {
                if ((i & 1) == 0) {
                    i(true);
                    return n;
                }
            } else {
                if ((i & 4) == 0) {
                    i(false);
                }
                if (!fiVar.hasSubMenu()) {
                    fiVar.l(new ga(this.a, this, fiVar));
                }
                ga gaVar = fiVar.k;
                if (z) {
                    wlVar.b(gaVar);
                }
                if (this.x.isEmpty()) {
                    z2 = false;
                } else {
                    if (fsVar != null) {
                        z2 = fsVar.f(gaVar);
                    } else {
                        z2 = false;
                    }
                    Iterator it = this.x.iterator();
                    while (it.hasNext()) {
                        WeakReference weakReference = (WeakReference) it.next();
                        fs fsVar2 = (fs) weakReference.get();
                        if (fsVar2 == null) {
                            this.x.remove(weakReference);
                        } else if (!z2) {
                            z2 = fsVar2.f(gaVar);
                        }
                    }
                }
                n |= z2;
                if (!n) {
                    i(true);
                }
            }
            return n;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void B() {
        this.r = true;
        l(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void C() {
        this.p = true;
        l(true);
    }

    public final void D() {
        this.s = 1;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return c(0, 0, 0, this.l.getString(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        Intent intent2;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        if (queryIntentActivityOptions != null) {
            i5 = queryIntentActivityOptions.size();
        } else {
            i5 = 0;
        }
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < i5; i6++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i6);
            if (resolveInfo.specificIndex < 0) {
                intent2 = intent;
            } else {
                intent2 = intentArr[resolveInfo.specificIndex];
            }
            Intent intent3 = new Intent(intent2);
            intent3.setComponent(new ComponentName(resolveInfo.activityInfo.applicationInfo.packageName, resolveInfo.activityInfo.name));
            MenuItem c = c(i, i2, i3, resolveInfo.loadLabel(packageManager));
            c.setIcon(resolveInfo.loadIcon(packageManager));
            ((fi) c).e = intent3;
            if (menuItemArr != null && resolveInfo.specificIndex >= 0) {
                menuItemArr[resolveInfo.specificIndex] = c;
            }
        }
        return i5;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.l.getString(i));
    }

    final fi b(int i, KeyEvent keyEvent) {
        char c;
        ArrayList arrayList = this.w;
        arrayList.clear();
        j(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (fi) arrayList.get(0);
        }
        boolean x = x();
        for (int i2 = 0; i2 < size; i2++) {
            fi fiVar = (fi) arrayList.get(i2);
            if (x) {
                c = fiVar.h;
            } else {
                c = fiVar.f;
            }
            if ((c == keyData.meta[0] && (metaState & 2) == 0) || ((c == keyData.meta[2] && (metaState & 2) != 0) || (x && c == '\b' && i == 67))) {
                return fiVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final MenuItem c(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = i3 >> 16;
        if (i5 >= 0 && i5 < 6) {
            int i6 = (k[i5] << 16) | ((char) i3);
            fi fiVar = new fi(this, i, i2, i3, i6, charSequence, this.s);
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    if (((fi) arrayList.get(size)).c <= i6) {
                        i4 = size + 1;
                        break;
                    }
                } else {
                    i4 = 0;
                    break;
                }
            }
            arrayList.add(i4, fiVar);
            l(true);
            return fiVar;
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    @Override // android.view.Menu
    public final void clear() {
        fi fiVar = this.i;
        if (fiVar != null) {
            t(fiVar);
        }
        this.c.clear();
        l(true);
    }

    public final void clearHeader() {
        this.f = null;
        this.e = null;
        this.g = null;
        l(false);
    }

    @Override // android.view.Menu
    public final void close() {
        i(true);
    }

    protected String d() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList e() {
        k();
        return this.q;
    }

    public final ArrayList f() {
        if (!this.p) {
            return this.o;
        }
        this.o.clear();
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            fi fiVar = (fi) this.c.get(i);
            if (fiVar.isVisible()) {
                this.o.add(fiVar);
            }
        }
        this.p = false;
        this.r = true;
        return this.o;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem findItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            fi fiVar = (fi) this.c.get(i2);
            if (fiVar.a == i) {
                return fiVar;
            }
            if (fiVar.hasSubMenu() && (findItem = fiVar.k.findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final void g(fs fsVar) {
        h(fsVar, this.a);
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.c.get(i);
    }

    public final void h(fs fsVar, Context context) {
        this.x.add(new WeakReference(fsVar));
        fsVar.b(context, this);
        this.r = true;
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.j) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (((fi) this.c.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i(boolean z) {
        if (this.v) {
            return;
        }
        this.v = true;
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            fs fsVar = (fs) weakReference.get();
            if (fsVar == null) {
                this.x.remove(weakReference);
            } else {
                fsVar.c(this, z);
            }
        }
        this.v = false;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        if (b(i, keyEvent) != null) {
            return true;
        }
        return false;
    }

    final void j(List list, int i, KeyEvent keyEvent) {
        char c;
        int i2;
        boolean x = x();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (!keyEvent.getKeyData(keyData)) {
            if (i == 67) {
                i = 67;
            } else {
                return;
            }
        }
        int size = this.c.size();
        for (int i3 = 0; i3 < size; i3++) {
            fi fiVar = (fi) this.c.get(i3);
            if (fiVar.hasSubMenu()) {
                fiVar.k.j(list, i, keyEvent);
            }
            if (x) {
                c = fiVar.h;
            } else {
                c = fiVar.f;
            }
            if (x) {
                i2 = fiVar.i;
            } else {
                i2 = fiVar.g;
            }
            if ((modifiers & 69647) == (i2 & 69647) && c != 0 && ((c == keyData.meta[0] || c == keyData.meta[2] || (x && c == '\b' && i == 67)) && fiVar.isEnabled())) {
                list.add(fiVar);
            }
        }
    }

    public final void k() {
        ArrayList f = f();
        if (!this.r) {
            return;
        }
        Iterator it = this.x.iterator();
        boolean z = false;
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            fs fsVar = (fs) weakReference.get();
            if (fsVar == null) {
                this.x.remove(weakReference);
            } else {
                z |= fsVar.e();
            }
        }
        if (z) {
            this.d.clear();
            this.q.clear();
            int size = f.size();
            for (int i = 0; i < size; i++) {
                fi fiVar = (fi) f.get(i);
                if (fiVar.o()) {
                    this.d.add(fiVar);
                } else {
                    this.q.add(fiVar);
                }
            }
        } else {
            this.d.clear();
            this.q.clear();
            this.q.addAll(f());
        }
        this.r = false;
    }

    public final void l(boolean z) {
        if (!this.h) {
            if (z) {
                this.p = true;
                this.r = true;
            }
            if (!this.x.isEmpty()) {
                s();
                Iterator it = this.x.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    fs fsVar = (fs) weakReference.get();
                    if (fsVar == null) {
                        this.x.remove(weakReference);
                    } else {
                        fsVar.i();
                    }
                }
                r();
                return;
            }
            return;
        }
        this.t = true;
        if (z) {
            this.u = true;
        }
    }

    public final void m(fs fsVar) {
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            fs fsVar2 = (fs) weakReference.get();
            if (fsVar2 == null || fsVar2 == fsVar) {
                this.x.remove(weakReference);
            }
        }
    }

    public final void n(Bundle bundle) {
        MenuItem findItem;
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(d());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((ga) item.getSubMenu()).n(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 > 0 && (findItem = findItem(i2)) != null) {
            findItem.expandActionView();
        }
    }

    public final void o(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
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
                ((ga) item.getSubMenu()).o(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(d(), sparseArray);
        }
    }

    public void p(fe feVar) {
        this.b = feVar;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return z(findItem(i), i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        boolean z;
        fi b = b(i, keyEvent);
        if (b != null) {
            z = z(b, i2);
        } else {
            z = false;
        }
        if ((i2 & 2) != 0) {
            i(true);
        }
        return z;
    }

    public final void q(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.g = view;
            this.e = null;
            this.f = null;
        } else {
            if (i > 0) {
                this.e = this.l.getText(i);
            } else if (charSequence != null) {
                this.e = charSequence;
            }
            if (i2 > 0) {
                this.f = this.a.getDrawable(i2);
            } else if (drawable != null) {
                this.f = drawable;
            }
            this.g = null;
        }
        l(false);
    }

    public final void r() {
        this.h = false;
        if (this.t) {
            this.t = false;
            l(this.u);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        int size = size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (((fi) this.c.get(i2)).b == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            int size2 = this.c.size() - i2;
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i3 >= size2 || ((fi) this.c.get(i2)).b != i) {
                    break;
                }
                E(i2, false);
                i3 = i4;
            }
            l(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        int size = size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (((fi) this.c.get(i2)).a == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        E(i2, true);
    }

    public final void s() {
        if (!this.h) {
            this.h = true;
            this.t = false;
            this.u = false;
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            fi fiVar = (fi) this.c.get(i2);
            if (fiVar.b == i) {
                fiVar.j(z2);
                fiVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.y = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            fi fiVar = (fi) this.c.get(i2);
            if (fiVar.b == i) {
                fiVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        int size = this.c.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            fi fiVar = (fi) this.c.get(i2);
            if (fiVar.b == i && fiVar.s(z)) {
                z2 = true;
            }
        }
        if (z2) {
            l(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.m = z;
        l(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.c.size();
    }

    public boolean t(fi fiVar) {
        boolean z = false;
        if (!this.x.isEmpty() && this.i == fiVar) {
            s();
            Iterator it = this.x.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                fs fsVar = (fs) weakReference.get();
                if (fsVar == null) {
                    this.x.remove(weakReference);
                } else {
                    z = fsVar.g(fiVar);
                    if (z) {
                        break;
                    }
                }
            }
            r();
            if (z) {
                this.i = null;
            }
        }
        return z;
    }

    public boolean u(fg fgVar, MenuItem menuItem) {
        fe feVar = this.b;
        if (feVar != null && feVar.G(fgVar, menuItem)) {
            return true;
        }
        return false;
    }

    public boolean v(fi fiVar) {
        boolean z = false;
        if (this.x.isEmpty()) {
            return false;
        }
        s();
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            fs fsVar = (fs) weakReference.get();
            if (fsVar == null) {
                this.x.remove(weakReference);
            } else {
                z = fsVar.h(fiVar);
                if (z) {
                    break;
                }
            }
        }
        r();
        if (z) {
            this.i = fiVar;
        }
        return z;
    }

    public boolean w() {
        return this.y;
    }

    public boolean x() {
        return this.m;
    }

    public boolean y() {
        return this.n;
    }

    public final boolean z(MenuItem menuItem, int i) {
        return A(menuItem, null, i);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return c(i, i2, i3, this.l.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.l.getString(i4));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return c(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        fi fiVar = (fi) c(i, i2, i3, charSequence);
        ga gaVar = new ga(this.a, this, fiVar);
        fiVar.l(gaVar);
        return gaVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return c(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public fg a() {
        return this;
    }
}
