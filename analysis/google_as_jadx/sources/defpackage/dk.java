package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.support.v7.widget.ActionBarContextView;
import android.support.v7.widget.ViewStubCompat;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import android.widget.PopupWindow;
import com.google.android.as.R;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dk  reason: default package */
/* loaded from: classes.dex */
public final class dk extends er {
    public boolean a;
    public boolean b;
    final /* synthetic */ ds c;
    private boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(ds dsVar, Window.Callback callback) {
        super(callback);
        this.c = dsVar;
    }

    public final void a(Window.Callback callback) {
        try {
            this.e = true;
            callback.onContentChanged();
        } finally {
            this.e = false;
        }
    }

    @Override // defpackage.er, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.a) {
            return this.d.dispatchKeyEvent(keyEvent);
        }
        if (!this.c.E(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        if (r2.performShortcut(r0, r6, 0) != false) goto L29;
     */
    @Override // defpackage.er, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        eb ebVar;
        int i;
        boolean z;
        if (!super.dispatchKeyShortcutEvent(keyEvent)) {
            ds dsVar = this.c;
            int keyCode = keyEvent.getKeyCode();
            ck b = dsVar.b();
            if (b != null && (ebVar = ((ec) b).f) != null) {
                if (keyEvent != null) {
                    i = keyEvent.getDeviceId();
                } else {
                    i = -1;
                }
                if (KeyCharacterMap.load(i).getKeyboardType() != 1) {
                    z = true;
                } else {
                    z = false;
                }
                fg fgVar = ebVar.a;
                fgVar.setQwertyMode(z);
            }
            dq dqVar = dsVar.z;
            if (dqVar != null && dsVar.M(dqVar, keyEvent.getKeyCode(), keyEvent)) {
                dq dqVar2 = dsVar.z;
                if (dqVar2 != null) {
                    dqVar2.l = true;
                }
            } else {
                if (dsVar.z == null) {
                    dq L = dsVar.L(0);
                    dsVar.H(L, keyEvent);
                    boolean M = dsVar.M(L, keyEvent.getKeyCode(), keyEvent);
                    L.k = false;
                    if (!M) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.er, android.view.Window.Callback
    public final void onContentChanged() {
        if (this.e) {
            this.d.onContentChanged();
        }
    }

    @Override // defpackage.er, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            if (!(menu instanceof fg)) {
                return false;
            }
            i = 0;
        }
        return super.onCreatePanelMenu(i, menu);
    }

    @Override // defpackage.er, android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        ck b;
        super.onMenuOpened(i, menu);
        if (i == 108 && (b = this.c.b()) != null) {
            b.b(true);
        }
        return true;
    }

    @Override // defpackage.er, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.b) {
            this.d.onPanelClosed(i, menu);
            return;
        }
        super.onPanelClosed(i, menu);
        ds dsVar = this.c;
        if (i == 108) {
            ck b = dsVar.b();
            if (b != null) {
                b.b(false);
            }
        } else if (i == 0) {
            dq L = dsVar.L(0);
            if (L.m) {
                dsVar.x(L, false);
            }
        }
    }

    @Override // defpackage.er, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        fg fgVar;
        if (menu instanceof fg) {
            fgVar = (fg) menu;
        } else {
            fgVar = null;
        }
        if (i == 0) {
            if (fgVar == null) {
                return false;
            }
            i = 0;
        }
        if (fgVar != null) {
            fgVar.j = true;
        }
        boolean onPreparePanel = super.onPreparePanel(i, view, menu);
        if (fgVar != null) {
            fgVar.j = false;
        }
        return onPreparePanel;
    }

    @Override // defpackage.er, android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        fg fgVar = this.c.L(0).h;
        if (fgVar != null) {
            super.onProvideKeyboardShortcuts(list, fgVar, i);
        } else {
            super.onProvideKeyboardShortcuts(list, menu, i);
        }
    }

    @Override // defpackage.er, android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // defpackage.er, android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        Context context;
        ds dsVar = this.c;
        if (dsVar.q && i == 0) {
            ek ekVar = new ek(dsVar.h, callback);
            ds dsVar2 = this.c;
            ei eiVar = dsVar2.m;
            if (eiVar != null) {
                eiVar.f();
            }
            di diVar = new di(dsVar2, ekVar);
            ck b = dsVar2.b();
            if (b != null) {
                ec ecVar = (ec) b;
                eb ebVar = ecVar.f;
                if (ebVar != null) {
                    ebVar.f();
                }
                ecVar.b.k(false);
                ecVar.d.i();
                eb ebVar2 = new eb(ecVar, ecVar.d.getContext(), diVar);
                ebVar2.a.s();
                try {
                    if (ebVar2.b.c(ebVar2, ebVar2.a)) {
                        ecVar.f = ebVar2;
                        ebVar2.g();
                        ecVar.d.h(ebVar2);
                        ecVar.g(true);
                    } else {
                        ebVar2 = null;
                    }
                    dsVar2.m = ebVar2;
                } finally {
                    ebVar2.a.r();
                }
            }
            if (dsVar2.m == null) {
                dsVar2.z();
                ei eiVar2 = dsVar2.m;
                if (eiVar2 != null) {
                    eiVar2.f();
                }
                if (dsVar2.n == null) {
                    if (dsVar2.x) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = dsVar2.h.getTheme();
                        theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme newTheme = dsVar2.h.getResources().newTheme();
                            newTheme.setTo(theme);
                            newTheme.applyStyle(typedValue.resourceId, true);
                            context = new os(dsVar2.h, 0);
                            context.getTheme().setTo(newTheme);
                        } else {
                            context = dsVar2.h;
                        }
                        dsVar2.n = new ActionBarContextView(context);
                        dsVar2.o = new PopupWindow(context, (AttributeSet) null, (int) R.attr.actionModePopupWindowStyle);
                        dsVar2.o.setWindowLayoutType(2);
                        dsVar2.o.setContentView(dsVar2.n);
                        dsVar2.o.setWidth(-1);
                        context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                        dsVar2.n.e = TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
                        dsVar2.o.setHeight(-2);
                        dsVar2.p = new df(dsVar2, 0);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) dsVar2.s.findViewById(R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            viewStubCompat.a = LayoutInflater.from(dsVar2.s());
                            dsVar2.n = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (dsVar2.n != null) {
                    dsVar2.z();
                    dsVar2.n.i();
                    ej ejVar = new ej(dsVar2.n.getContext(), dsVar2.n, diVar);
                    if (diVar.c(ejVar, ejVar.a)) {
                        ejVar.g();
                        dsVar2.n.h(ejVar);
                        dsVar2.m = ejVar;
                        if (dsVar2.I()) {
                            dsVar2.n.setAlpha(0.0f);
                            bdx j = wt.j(dsVar2.n);
                            j.w(1.0f);
                            dsVar2.I = j;
                            dsVar2.I.y(new dg(dsVar2));
                        } else {
                            dsVar2.n.setAlpha(1.0f);
                            dsVar2.n.setVisibility(0);
                            if (dsVar2.n.getParent() instanceof View) {
                                int i2 = wt.a;
                                wl.i((View) dsVar2.n.getParent());
                            }
                        }
                        if (dsVar2.o != null) {
                            dsVar2.i.getDecorView().post(dsVar2.p);
                        }
                    } else {
                        dsVar2.m = null;
                    }
                }
                dsVar2.D();
            }
            dsVar2.D();
            ei eiVar3 = dsVar2.m;
            if (eiVar3 != null) {
                return ekVar.e(eiVar3);
            }
            return null;
        }
        return super.onWindowStartingActionMode(callback, i);
    }
}
