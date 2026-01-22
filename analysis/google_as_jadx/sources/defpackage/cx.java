package defpackage;

import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: cx  reason: default package */
/* loaded from: classes.dex */
public class cx extends ah {
    private dc p;

    public cx() {
        au().c("androidx:appcompat", new cv(this));
        n(new cw(this));
    }

    private final void r() {
        wo.d(getWindow().getDecorView(), this);
        wp.d(getWindow().getDecorView(), this);
        wp.f(getWindow().getDecorView(), this);
        a.af(getWindow().getDecorView(), this);
    }

    @Override // defpackage.ni, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        f().d(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected final void attachBaseContext(final Context context) {
        ds dsVar = (ds) f();
        dsVar.A = true;
        int r = dsVar.r(context, dsVar.q());
        if (ds.n(context) && dc.n(context) && !dc.c) {
            dc.a.execute(new Runnable() { // from class: cy
                @Override // java.lang.Runnable
                public final void run() {
                    Object obj;
                    uu uuVar;
                    Context a;
                    int i = dc.b;
                    Context context2 = context;
                    ComponentName componentName = new ComponentName(context2, "android.support.v7.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        pu puVar = new pu(dc.d);
                        while (true) {
                            if (puVar.hasNext()) {
                                dc dcVar = (dc) ((WeakReference) puVar.next()).get();
                                if (dcVar != null && (a = dcVar.a()) != null) {
                                    obj = a.getSystemService("locale");
                                    break;
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        if (obj != null) {
                            uuVar = uu.c(((LocaleManager) obj).getApplicationLocales());
                        } else {
                            uuVar = uu.a;
                        }
                        if (uuVar.b.a.isEmpty()) {
                            String a2 = c.a(context2);
                            Object systemService = context2.getSystemService("locale");
                            if (systemService != null) {
                                ((LocaleManager) systemService).setApplicationLocales(LocaleList.forLanguageTags(a2));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                    dc.c = true;
                }
            });
        }
        Configuration configuration = null;
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(dsVar.O(context, r, null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof os) {
            try {
                ((os) context).a(dsVar.O(context, r, null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (ds.f) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (!configuration3.equals(configuration4)) {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration4 != null && configuration3.diff(configuration4) != 0) {
                    if (configuration3.fontScale != configuration4.fontScale) {
                        configuration.fontScale = configuration4.fontScale;
                    }
                    if (configuration3.mcc != configuration4.mcc) {
                        configuration.mcc = configuration4.mcc;
                    }
                    if (configuration3.mnc != configuration4.mnc) {
                        configuration.mnc = configuration4.mnc;
                    }
                    LocaleList locales = configuration3.getLocales();
                    LocaleList locales2 = configuration4.getLocales();
                    if (!locales.equals(locales2)) {
                        configuration.setLocales(locales2);
                        configuration.locale = configuration4.locale;
                    }
                    if (configuration3.touchscreen != configuration4.touchscreen) {
                        configuration.touchscreen = configuration4.touchscreen;
                    }
                    if (configuration3.keyboard != configuration4.keyboard) {
                        configuration.keyboard = configuration4.keyboard;
                    }
                    if (configuration3.keyboardHidden != configuration4.keyboardHidden) {
                        configuration.keyboardHidden = configuration4.keyboardHidden;
                    }
                    if (configuration3.navigation != configuration4.navigation) {
                        configuration.navigation = configuration4.navigation;
                    }
                    if (configuration3.navigationHidden != configuration4.navigationHidden) {
                        configuration.navigationHidden = configuration4.navigationHidden;
                    }
                    if (configuration3.orientation != configuration4.orientation) {
                        configuration.orientation = configuration4.orientation;
                    }
                    if ((configuration3.screenLayout & 15) != (configuration4.screenLayout & 15)) {
                        configuration.screenLayout |= configuration4.screenLayout & 15;
                    }
                    if ((configuration3.screenLayout & 192) != (configuration4.screenLayout & 192)) {
                        configuration.screenLayout |= configuration4.screenLayout & 192;
                    }
                    if ((configuration3.screenLayout & 48) != (configuration4.screenLayout & 48)) {
                        configuration.screenLayout |= configuration4.screenLayout & 48;
                    }
                    if ((configuration3.screenLayout & 768) != (configuration4.screenLayout & 768)) {
                        configuration.screenLayout |= configuration4.screenLayout & 768;
                    }
                    if ((configuration3.colorMode & 3) != (configuration4.colorMode & 3)) {
                        configuration.colorMode |= configuration4.colorMode & 3;
                    }
                    if ((configuration3.colorMode & 12) != (configuration4.colorMode & 12)) {
                        configuration.colorMode |= configuration4.colorMode & 12;
                    }
                    if ((configuration3.uiMode & 15) != (configuration4.uiMode & 15)) {
                        configuration.uiMode |= configuration4.uiMode & 15;
                    }
                    if ((configuration3.uiMode & 48) != (configuration4.uiMode & 48)) {
                        configuration.uiMode |= configuration4.uiMode & 48;
                    }
                    if (configuration3.screenWidthDp != configuration4.screenWidthDp) {
                        configuration.screenWidthDp = configuration4.screenWidthDp;
                    }
                    if (configuration3.screenHeightDp != configuration4.screenHeightDp) {
                        configuration.screenHeightDp = configuration4.screenHeightDp;
                    }
                    if (configuration3.smallestScreenWidthDp != configuration4.smallestScreenWidthDp) {
                        configuration.smallestScreenWidthDp = configuration4.smallestScreenWidthDp;
                    }
                    if (configuration3.densityDpi != configuration4.densityDpi) {
                        configuration.densityDpi = configuration4.densityDpi;
                    }
                }
            }
            Configuration O = dsVar.O(context, r, configuration, true);
            os osVar = new os(context, 2132018495);
            osVar.a(O);
            try {
                if (context.getTheme() != null) {
                    osVar.getTheme().rebase();
                }
            } catch (NullPointerException unused3) {
            }
            context = osVar;
        }
        super.attachBaseContext(context);
    }

    public final ck bk() {
        return f().b();
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        bk();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // defpackage.ch, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        bk();
        return super.dispatchKeyEvent(keyEvent);
    }

    public final dc f() {
        if (this.p == null) {
            int i = dc.b;
            this.p = new ds(this, null, this);
        }
        return this.p;
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        return f().c(i);
    }

    public boolean g() {
        Intent t = ta.t(this);
        if (t == null) {
            return false;
        }
        if (shouldUpRecreateTask(t)) {
            tw twVar = new tw(this);
            Intent t2 = ta.t(this);
            if (t2 == null) {
                t2 = ta.t(this);
            }
            if (t2 != null) {
                ComponentName component = t2.getComponent();
                if (component == null) {
                    component = t2.resolveActivity(twVar.b.getPackageManager());
                }
                int size = twVar.a.size();
                try {
                    for (Intent u = ta.u(twVar.b, component); u != null; u = ta.u(twVar.b, u.getComponent())) {
                        twVar.a.add(size, u);
                    }
                    twVar.a.add(t2);
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            if (!twVar.a.isEmpty()) {
                Intent[] intentArr = (Intent[]) twVar.a.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                twVar.b.startActivities(intentArr, null);
                try {
                    finishAffinity();
                    return true;
                } catch (IllegalStateException unused) {
                    finish();
                    return true;
                }
            }
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        navigateUpTo(t);
        return true;
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        Context context;
        ds dsVar = (ds) f();
        if (dsVar.k == null) {
            dsVar.B();
            ck ckVar = dsVar.j;
            if (ckVar != null) {
                context = ckVar.a();
            } else {
                context = dsVar.h;
            }
            dsVar.k = new eo(context);
        }
        return dsVar.k;
    }

    public final void h() {
        f().p(1);
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        f().f();
    }

    @Override // defpackage.ni, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ck b;
        super.onConfigurationChanged(configuration);
        ds dsVar = (ds) f();
        if (dsVar.u && dsVar.r && (b = dsVar.b()) != null) {
            ec ecVar = (ec) b;
            a.S(ecVar.a);
            ecVar.k();
        }
        hd.d().e(dsVar.h);
        dsVar.C = new Configuration(dsVar.h.getResources().getConfiguration());
        dsVar.N(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f().g();
    }

    @Override // defpackage.ah, defpackage.ni, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        ck bk = bk();
        if (menuItem.getItemId() == 16908332 && bk != null && (((ec) bk).p.b & 4) != 0) {
            return g();
        }
        return false;
    }

    @Override // android.app.Activity
    protected final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((ds) f()).A();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        ck b = ((ds) f()).b();
        if (b != null) {
            b.e(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public void onStart() {
        super.onStart();
        ((ds) f()).N(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public void onStop() {
        super.onStop();
        f().h();
    }

    @Override // android.app.Activity
    protected final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        f().m(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        bk();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    @Override // defpackage.ni, android.app.Activity
    public final void setContentView(int i) {
        r();
        f().j(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((ds) f()).D = i;
    }

    @Override // defpackage.ni, android.app.Activity
    public final void setContentView(View view) {
        r();
        f().k(view);
    }

    @Override // defpackage.ni, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        f().l(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }
}
