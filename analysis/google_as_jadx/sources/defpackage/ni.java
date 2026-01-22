package defpackage;

import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: ni  reason: default package */
/* loaded from: classes.dex */
public class ni extends ch implements abc, ack, aat, ajg, ny, om, ty, tz, bx, by, vz {
    private final obx a;
    private final AtomicInteger b;
    private final CopyOnWriteArrayList c;
    private boolean d;
    private boolean e;
    public final ol h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;
    public final CopyOnWriteArrayList k;
    public final CopyOnWriteArrayList l;
    public final CopyOnWriteArrayList m;
    public final ne n;
    private final obx p;
    private final obx q;
    private bdx r;
    private final csx s;
    public final ob g = new ob();
    public final nzn o = new nzn(new nd(this, 1));

    public ni() {
        csx y = wp.y(this);
        this.s = y;
        this.n = new ne(this);
        this.a = new ocf(new ng(this, 0));
        this.b = new AtomicInteger();
        this.h = new ol(this);
        this.i = new CopyOnWriteArrayList();
        this.j = new CopyOnWriteArrayList();
        this.k = new CopyOnWriteArrayList();
        this.l = new CopyOnWriteArrayList();
        this.m = new CopyOnWriteArrayList();
        this.c = new CopyOnWriteArrayList();
        aaz aazVar = this.f;
        if (aazVar != null) {
            aazVar.a(new mz(this, 1));
            this.f.a(new mz(this, 0));
            this.f.a(new mz(this, 2, null));
            y.b();
            abw.c(this);
            au().c("android:support:activity-result", new aje() { // from class: na
                @Override // defpackage.aje
                public final Bundle a() {
                    Bundle bundle = new Bundle();
                    ol olVar = ni.this.h;
                    bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(olVar.b.values()));
                    bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(olVar.b.keySet()));
                    bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(olVar.d));
                    bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(olVar.g));
                    return bundle;
                }
            });
            n(new oc() { // from class: nb
                @Override // defpackage.oc
                public final void a() {
                    ni niVar = ni.this;
                    Bundle b = niVar.au().b("android:support:activity-result");
                    if (b != null) {
                        ol olVar = niVar.h;
                        ArrayList<Integer> integerArrayList = b.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                        ArrayList<String> stringArrayList = b.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                        if (stringArrayList != null && integerArrayList != null) {
                            ArrayList<String> stringArrayList2 = b.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                            if (stringArrayList2 != null) {
                                olVar.d.addAll(stringArrayList2);
                            }
                            Bundle bundle = b.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                            if (bundle != null) {
                                olVar.g.putAll(bundle);
                            }
                            int size = stringArrayList.size();
                            for (int i = 0; i < size; i++) {
                                String str = stringArrayList.get(i);
                                if (olVar.b.containsKey(str)) {
                                    Integer num = (Integer) olVar.b.remove(str);
                                    if (!olVar.g.containsKey(str)) {
                                        olVar.a.remove(num);
                                    }
                                }
                                Integer num2 = integerArrayList.get(i);
                                ogo.d(num2, "rcs[i]");
                                int intValue = num2.intValue();
                                String str2 = stringArrayList.get(i);
                                ogo.d(str2, "keys[i]");
                                olVar.b(intValue, str2);
                            }
                        }
                    }
                }
            });
            this.p = new ocf(new ng(this, 1));
            this.q = new ocf(new ng(this, 2));
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    public acg K() {
        return (acg) this.p.a();
    }

    @Override // defpackage.aat
    public final aco L() {
        Bundle bundle = null;
        acp acpVar = new acp((byte[]) null);
        if (getApplication() != null) {
            acn acnVar = acf.b;
            Application application = getApplication();
            ogo.d(application, "application");
            acpVar.b(acnVar, application);
        }
        acpVar.b(abw.a, this);
        acpVar.b(abw.b, this);
        Intent intent = getIntent();
        if (intent != null) {
            bundle = intent.getExtras();
        }
        if (bundle != null) {
            acpVar.b(abw.c, bundle);
        }
        return acpVar;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        bm();
        View decorView = getWindow().getDecorView();
        ogo.d(decorView, "window.decorView");
        this.n.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.ajg
    public final chy au() {
        return (chy) this.s.a;
    }

    @Override // defpackage.ack
    public final bdx av() {
        if (getApplication() != null) {
            bl();
            bdx bdxVar = this.r;
            ogo.b(bdxVar);
            return bdxVar;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public final void bl() {
        if (this.r == null) {
            ndp ndpVar = (ndp) getLastNonConfigurationInstance();
            if (ndpVar != null) {
                this.r = (bdx) ndpVar.a;
            }
            if (this.r == null) {
                this.r = new bdx((char[]) null);
            }
        }
    }

    public final void bm() {
        View decorView = getWindow().getDecorView();
        ogo.d(decorView, "window.decorView");
        wo.d(decorView, this);
        View decorView2 = getWindow().getDecorView();
        ogo.d(decorView2, "window.decorView");
        wp.d(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        ogo.d(decorView3, "window.decorView");
        wp.f(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        ogo.d(decorView4, "window.decorView");
        a.af(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        ogo.d(decorView5, "window.decorView");
        ogo.e(decorView5, "<this>");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final nx i() {
        return (nx) this.q.a();
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List, java.lang.Object] */
    public final og j(final op opVar, final of ofVar) {
        final ol olVar = this.h;
        ogo.e(olVar, "registry");
        final String str = "activity_rq#" + this.b.getAndIncrement();
        aaz J = J();
        if (!J.a.a(aay.STARTED)) {
            olVar.c(str);
            csx csxVar = (csx) olVar.c.get(str);
            if (csxVar == null) {
                csxVar = new csx(J);
            }
            aba abaVar = new aba() { // from class: oh
                @Override // defpackage.aba
                public final void a(abc abcVar, aax aaxVar) {
                    ol olVar2 = ol.this;
                    String str2 = str;
                    if (aax.ON_START == aaxVar) {
                        op opVar2 = opVar;
                        of ofVar2 = ofVar;
                        olVar2.e.put(str2, new abs(ofVar2, opVar2));
                        if (olVar2.f.containsKey(str2)) {
                            Object obj = olVar2.f.get(str2);
                            olVar2.f.remove(str2);
                            ofVar2.a(obj);
                        }
                        oe oeVar = (oe) olVar2.g.getParcelable(str2, oe.class);
                        if (oeVar != null) {
                            olVar2.g.remove(str2);
                            ofVar2.a(new oe(oeVar.a, oeVar.b));
                        }
                    } else if (aax.ON_STOP == aaxVar) {
                        olVar2.e.remove(str2);
                    } else if (aax.ON_DESTROY == aaxVar) {
                        olVar2.d(str2);
                    }
                }
            };
            ((aaz) csxVar.a).a(abaVar);
            csxVar.b.add(abaVar);
            olVar.c.put(str, csxVar);
            return new oj(olVar, str, opVar);
        }
        throw new IllegalStateException("LifecycleOwner " + this + " is attempting to register while current state is " + J.a + ". LifecycleOwners must call register before they are STARTED.");
    }

    public final void l(final nx nxVar) {
        this.f.a(new aba() { // from class: nc
            @Override // defpackage.aba
            public final void a(abc abcVar, aax aaxVar) {
                if (aaxVar == aax.ON_CREATE) {
                    ni niVar = this;
                    nx nxVar2 = nx.this;
                    OnBackInvokedDispatcher onBackInvokedDispatcher = niVar.getOnBackInvokedDispatcher();
                    ogo.d(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
                    nxVar2.d(onBackInvokedDispatcher);
                }
            }
        });
    }

    public final void m(vp vpVar) {
        ogo.e(vpVar, "listener");
        this.i.add(vpVar);
    }

    public final void n(oc ocVar) {
        ob obVar = this.g;
        if (obVar.b != null) {
            ocVar.a();
        }
        obVar.a.add(ocVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (!this.h.e(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        i().c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        ogo.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((vp) it.next()).a(configuration);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ch, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.s.c(bundle);
        ob obVar = this.g;
        obVar.b = this;
        for (oc ocVar : obVar.a) {
            ocVar.a();
        }
        super.onCreate(bundle);
        int i = abq.a;
        wn.t(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        ogo.e(menu, "menu");
        if (i == 0) {
            super.onCreatePanelMenu(0, menu);
            this.o.V(menu, getMenuInflater());
            return true;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        ogo.e(menuItem, "item");
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.o.X(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.d) {
            return;
        }
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((vp) it.next()).a(new doe(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        ogo.e(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((vp) it.next()).a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        ogo.e(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.o.b).iterator();
        while (it.hasNext()) {
            ((bd) ((pac) it.next()).a).w(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.e) {
            return;
        }
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((vp) it.next()).a(new doe(z));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        ogo.e(menu, "menu");
        if (i == 0) {
            super.onPreparePanel(0, view, menu);
            this.o.W(menu);
            return true;
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        ogo.e(strArr, "permissions");
        ogo.e(iArr, "grantResults");
        if (!this.h.e(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        ndp ndpVar;
        Object obj = this.r;
        if (obj == null && (ndpVar = (ndp) getLastNonConfigurationInstance()) != null) {
            obj = ndpVar.a;
        }
        if (obj == null) {
            return null;
        }
        ndp ndpVar2 = new ndp();
        ndpVar2.a = obj;
        return ndpVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ch, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        ogo.e(bundle, "outState");
        aaz aazVar = this.f;
        if (aazVar instanceof aaz) {
            ogo.c(aazVar, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            aazVar.e(aay.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.s.d(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ((vp) it.next()).a(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    protected final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final knb q() {
        return (knb) this.a.a();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List, java.lang.Object] */
    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (Trace.isEnabled()) {
                wr.l("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            knb q = q();
            synchronized (q.b) {
                q.a = true;
                for (ofi ofiVar : q.c) {
                    ofiVar.a();
                }
                q.c.clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        bm();
        View decorView = getWindow().getDecorView();
        ogo.d(decorView, "window.decorView");
        this.n.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        ogo.e(intent, "intent");
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        ogo.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        ogo.e(intent, "intent");
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        ogo.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        ogo.e(configuration, "newConfig");
        this.d = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.d = false;
            Iterator it = this.l.iterator();
            while (it.hasNext()) {
                ogo.e(configuration, "newConfig");
                ((vp) it.next()).a(new doe(z));
            }
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        ogo.e(configuration, "newConfig");
        this.e = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.e = false;
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                ogo.e(configuration, "newConfig");
                ((vp) it.next()).a(new doe(z));
            }
        } catch (Throwable th) {
            this.e = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        bm();
        View decorView = getWindow().getDecorView();
        ogo.d(decorView, "window.decorView");
        this.n.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        bm();
        View decorView = getWindow().getDecorView();
        ogo.d(decorView, "window.decorView");
        this.n.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
