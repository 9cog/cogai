package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fa  reason: default package */
/* loaded from: classes.dex */
public final class fa extends fo implements View.OnKeyListener, PopupWindow.OnDismissListener, fs {
    public final Handler a;
    View d;
    ViewTreeObserver e;
    boolean f;
    private final Context h;
    private final int i;
    private final int j;
    private final boolean k;
    private View q;
    private boolean s;
    private boolean t;
    private int u;
    private int v;
    private boolean x;
    private fr y;
    private PopupWindow.OnDismissListener z;
    private final List l = new ArrayList();
    public final List b = new ArrayList();
    final ViewTreeObserver.OnGlobalLayoutListener c = new ew(this);
    private final View.OnAttachStateChangeListener m = new ex(this);
    private final kf n = new ez(this);
    private int o = 0;
    private int p = 0;
    private boolean w = false;
    private int r = y();

    public fa(Context context, View view, int i, boolean z) {
        this.h = context;
        this.q = view;
        this.j = i;
        this.k = z;
        Resources resources = context.getResources();
        this.i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.a = new Handler();
    }

    private final int y() {
        if (this.q.getLayoutDirection() != 1) {
            return 1;
        }
        return 0;
    }

    private final void z(fg fgVar) {
        hla hlaVar;
        View view;
        List list;
        int i;
        List list2;
        MenuItem menuItem;
        fd fdVar;
        int i2;
        int firstVisiblePosition;
        LayoutInflater from = LayoutInflater.from(this.h);
        fd fdVar2 = new fd(fgVar, from, this.k, R.layout.abc_cascading_menu_item_layout);
        if (!u() && this.w) {
            fdVar2.b = true;
        } else if (u()) {
            fdVar2.b = fo.w(fgVar);
        }
        int x = x(fdVar2, this.h, this.i);
        kh khVar = new kh(this.h, this.j);
        khVar.a = this.n;
        khVar.m = this;
        khVar.v(this);
        khVar.l = this.q;
        khVar.j = this.p;
        khVar.y();
        khVar.x();
        khVar.e(fdVar2);
        khVar.r(x);
        khVar.j = this.p;
        if (this.b.size() > 0) {
            hlaVar = (hla) this.b.get(list2.size() - 1);
            fg fgVar2 = (fg) hlaVar.b;
            int size = fgVar2.size();
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    menuItem = fgVar2.getItem(i3);
                    if (menuItem.hasSubMenu() && fgVar == menuItem.getSubMenu()) {
                        break;
                    }
                    i3++;
                } else {
                    menuItem = null;
                    break;
                }
            }
            if (menuItem != null) {
                ListView a = hlaVar.a();
                ListAdapter adapter = a.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i2 = headerViewListAdapter.getHeadersCount();
                    fdVar = (fd) headerViewListAdapter.getWrappedAdapter();
                } else {
                    fdVar = (fd) adapter;
                    i2 = 0;
                }
                int count = fdVar.getCount();
                int i4 = 0;
                while (true) {
                    if (i4 < count) {
                        if (menuItem == fdVar.getItem(i4)) {
                            break;
                        }
                        i4++;
                    } else {
                        i4 = -1;
                        break;
                    }
                }
                if (i4 != -1 && (firstVisiblePosition = (i4 + i2) - a.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a.getChildCount()) {
                    view = a.getChildAt(firstVisiblePosition);
                }
            }
            view = null;
        } else {
            hlaVar = null;
            view = null;
        }
        if (view != null) {
            khVar.r.setTouchModal(false);
            khVar.r.setEnterTransition(null);
            ListView a2 = ((hla) this.b.get(list.size() - 1)).a();
            int[] iArr = new int[2];
            a2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.d.getWindowVisibleDisplayFrame(rect);
            if (this.r != 1 ? iArr[0] - x < 0 : iArr[0] + a2.getWidth() + x <= rect.right) {
                i = 1;
            } else {
                i = 0;
            }
            this.r = i;
            khVar.l = view;
            if ((this.p & 5) == 5) {
                if (i == 0) {
                    x = view.getWidth();
                    x = -x;
                }
                khVar.g = x;
                khVar.i = true;
                khVar.h = true;
                khVar.j(0);
            } else {
                if (i != 0) {
                    x = view.getWidth();
                    khVar.g = x;
                    khVar.i = true;
                    khVar.h = true;
                    khVar.j(0);
                }
                x = -x;
                khVar.g = x;
                khVar.i = true;
                khVar.h = true;
                khVar.j(0);
            }
        } else {
            if (this.s) {
                khVar.g = this.u;
            }
            if (this.t) {
                khVar.j(this.v);
            }
            khVar.t(this.g);
        }
        this.b.add(new hla(khVar, fgVar, this.r));
        khVar.s();
        je jeVar = khVar.e;
        jeVar.setOnKeyListener(this);
        if (hlaVar == null && this.x && fgVar.e != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) jeVar, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(fgVar.e);
            jeVar.addHeaderView(frameLayout, null, false);
            khVar.s();
        }
    }

    @Override // defpackage.fw
    public final ListView aL() {
        if (this.b.isEmpty()) {
            return null;
        }
        List list = this.b;
        return ((hla) list.get(list.size() - 1)).a();
    }

    @Override // defpackage.fs
    public final void c(fg fgVar, boolean z) {
        int size = this.b.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (fgVar == ((hla) this.b.get(i)).b) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < this.b.size()) {
                ((fg) ((hla) this.b.get(i2)).b).i(false);
            }
            hla hlaVar = (hla) this.b.remove(i);
            ((fg) hlaVar.b).m(this);
            if (this.f) {
                ((kh) hlaVar.c).r.setExitTransition(null);
                ((ke) hlaVar.c).r.setAnimationStyle(0);
            }
            ((ke) hlaVar.c).k();
            int size2 = this.b.size();
            if (size2 > 0) {
                this.r = ((hla) this.b.get(size2 - 1)).a;
            } else {
                this.r = y();
            }
            if (size2 == 0) {
                k();
                fr frVar = this.y;
                if (frVar != null) {
                    frVar.a(fgVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.e;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.e.removeGlobalOnLayoutListener(this.c);
                    }
                    this.e = null;
                }
                this.d.removeOnAttachStateChangeListener(this.m);
                this.z.onDismiss();
            } else if (z) {
                ((fg) ((hla) this.b.get(0)).b).i(false);
            }
        }
    }

    @Override // defpackage.fs
    public final void d(fr frVar) {
        this.y = frVar;
    }

    @Override // defpackage.fs
    public final boolean e() {
        return false;
    }

    @Override // defpackage.fs
    public final boolean f(ga gaVar) {
        for (hla hlaVar : this.b) {
            if (gaVar == hlaVar.b) {
                hlaVar.a().requestFocus();
                return true;
            }
        }
        if (gaVar.hasVisibleItems()) {
            j(gaVar);
            fr frVar = this.y;
            if (frVar != null) {
                frVar.b(gaVar);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.fs
    public final void i() {
        for (hla hlaVar : this.b) {
            v(hlaVar.a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // defpackage.fo
    public final void j(fg fgVar) {
        fgVar.h(this, this.h);
        if (u()) {
            z(fgVar);
        } else {
            this.l.add(fgVar);
        }
    }

    @Override // defpackage.fw
    public final void k() {
        int size = this.b.size();
        if (size > 0) {
            hla[] hlaVarArr = (hla[]) this.b.toArray(new hla[size]);
            while (true) {
                size--;
                if (size >= 0) {
                    hla hlaVar = hlaVarArr[size];
                    if (((ke) hlaVar.c).u()) {
                        ((ke) hlaVar.c).k();
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // defpackage.fo
    public final void l(View view) {
        if (this.q != view) {
            this.q = view;
            this.p = Gravity.getAbsoluteGravity(this.o, view.getLayoutDirection());
        }
    }

    @Override // defpackage.fo
    public final void m(boolean z) {
        this.w = z;
    }

    @Override // defpackage.fo
    public final void n(int i) {
        if (this.o != i) {
            this.o = i;
            this.p = Gravity.getAbsoluteGravity(i, this.q.getLayoutDirection());
        }
    }

    @Override // defpackage.fo
    public final void o(int i) {
        this.s = true;
        this.u = i;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        hla hlaVar;
        int size = this.b.size();
        int i = 0;
        while (true) {
            if (i < size) {
                hlaVar = (hla) this.b.get(i);
                if (!((ke) hlaVar.c).u()) {
                    break;
                }
                i++;
            } else {
                hlaVar = null;
                break;
            }
        }
        if (hlaVar != null) {
            ((fg) hlaVar.b).i(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            k();
            return true;
        }
        return false;
    }

    @Override // defpackage.fo
    public final void p(PopupWindow.OnDismissListener onDismissListener) {
        this.z = onDismissListener;
    }

    @Override // defpackage.fo
    public final void q(boolean z) {
        this.x = z;
    }

    @Override // defpackage.fo
    public final void r(int i) {
        this.t = true;
        this.v = i;
    }

    @Override // defpackage.fw
    public final void s() {
        if (!u()) {
            for (fg fgVar : this.l) {
                z(fgVar);
            }
            this.l.clear();
            View view = this.q;
            this.d = view;
            if (view != null) {
                ViewTreeObserver viewTreeObserver = this.e;
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                this.e = viewTreeObserver2;
                if (viewTreeObserver == null) {
                    viewTreeObserver2.addOnGlobalLayoutListener(this.c);
                }
                this.d.addOnAttachStateChangeListener(this.m);
            }
        }
    }

    @Override // defpackage.fo
    protected final boolean t() {
        return false;
    }

    @Override // defpackage.fw
    public final boolean u() {
        if (this.b.size() <= 0 || !((ke) ((hla) this.b.get(0)).c).u()) {
            return false;
        }
        return true;
    }
}
