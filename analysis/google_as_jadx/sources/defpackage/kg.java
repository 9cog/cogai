package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.support.v7.view.menu.ListMenuItemView;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
/* compiled from: PG */
/* renamed from: kg  reason: default package */
/* loaded from: classes.dex */
public final class kg extends je {
    final int c;
    final int d;
    public kf e;
    private MenuItem f;

    public kg(Context context, boolean z) {
        super(context, z);
        int i;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        if (layoutDirection == 1) {
            i = 21;
        } else {
            i = 22;
        }
        this.c = i;
        this.d = layoutDirection == 1 ? 22 : 21;
    }

    @Override // defpackage.je, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        fd fdVar;
        int i;
        fi fiVar;
        kf kfVar;
        kf kfVar2;
        int pointToPosition;
        int i2;
        if (this.e != null) {
            ListAdapter adapter = getAdapter();
            int i3 = 0;
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                fdVar = (fd) headerViewListAdapter.getWrappedAdapter();
            } else {
                fdVar = (fd) adapter;
                i = 0;
            }
            hla hlaVar = null;
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < fdVar.getCount()) {
                fiVar = fdVar.getItem(i2);
            } else {
                fiVar = null;
            }
            MenuItem menuItem = this.f;
            if (menuItem != fiVar) {
                fg fgVar = fdVar.a;
                if (menuItem != null && (kfVar2 = ((kh) this.e).a) != null) {
                    ((ez) kfVar2).a.a.removeCallbacksAndMessages(fgVar);
                }
                this.f = fiVar;
                if (fiVar != null && (kfVar = ((kh) this.e).a) != null) {
                    ez ezVar = (ez) kfVar;
                    ezVar.a.a.removeCallbacksAndMessages(null);
                    int size = ezVar.a.b.size();
                    while (true) {
                        if (i3 < size) {
                            if (fgVar == ((hla) ezVar.a.b.get(i3)).b) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 != -1) {
                        int i4 = i3 + 1;
                        if (i4 < ezVar.a.b.size()) {
                            hlaVar = (hla) ezVar.a.b.get(i4);
                        }
                        ezVar.a.a.postAtTime(new ey(ezVar, hlaVar, fiVar, fgVar), fgVar, SystemClock.uptimeMillis() + 200);
                    }
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        fd fdVar;
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.c) {
            if (listMenuItemView.isEnabled() && listMenuItemView.a.hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        } else if (listMenuItemView != null && i == this.d) {
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                fdVar = (fd) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            } else {
                fdVar = (fd) adapter;
            }
            fdVar.a.i(false);
            return true;
        } else {
            return super.onKeyDown(i, keyEvent);
        }
    }
}
