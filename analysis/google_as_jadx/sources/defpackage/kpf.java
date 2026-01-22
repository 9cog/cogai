package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.google.android.as.R;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.MetricKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
/* compiled from: PG */
/* renamed from: kpf  reason: default package */
/* loaded from: classes.dex */
public class kpf extends TemplateLayout {
    public static final /* synthetic */ int c = 0;
    private static final bdy i = new bdy("PartnerCustomizationLayout");
    public Activity a;
    final ViewTreeObserver.OnWindowFocusChangeListener b;
    private boolean f;
    private boolean g;
    private boolean h;

    public kpf(Context context) {
        this(context, 0, 0);
    }

    private void l(AttributeSet attributeSet, int i2) {
        if (isInEditMode()) {
            return;
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, kpg.d, i2, 0);
        boolean z = true;
        boolean z2 = obtainStyledAttributes.getBoolean(1, true);
        obtainStyledAttributes.recycle();
        if (z2) {
            setSystemUiVisibility(1024);
        }
        k(kqj.class, new kqj(this, this.a.getWindow(), attributeSet, i2));
        k(kqk.class, new kqk(this, this.a.getWindow()));
        k(kqd.class, new kqd(this, attributeSet, i2));
        kqk kqkVar = (kqk) i(kqk.class);
        TypedArray obtainStyledAttributes2 = kqkVar.a.getContext().obtainStyledAttributes(attributeSet, kpg.f, i2, 0);
        int color = obtainStyledAttributes2.getColor(1, 0);
        kqkVar.e = color;
        if (kqkVar.b != null) {
            if (kqkVar.c && !kqkVar.d) {
                Context context = kqkVar.a.getContext();
                color = kpz.h(context).c(context, kpx.CONFIG_NAVIGATION_BAR_BG_COLOR);
            }
            kqkVar.b.setNavigationBarColor(color);
        }
        Window window = kqkVar.b;
        if (window != null && (window.getDecorView().getSystemUiVisibility() & 16) != 16) {
            z = false;
        }
        boolean z3 = obtainStyledAttributes2.getBoolean(0, z);
        if (kqkVar.b != null) {
            if (kqkVar.c) {
                Context context2 = kqkVar.a.getContext();
                z3 = kpz.h(context2).l(context2, kpx.CONFIG_LIGHT_NAVIGATION_BAR, false);
            }
            if (z3) {
                kqkVar.b.getDecorView().setSystemUiVisibility(kqkVar.b.getDecorView().getSystemUiVisibility() | 16);
            } else {
                kqkVar.b.getDecorView().setSystemUiVisibility(kqkVar.b.getDecorView().getSystemUiVisibility() & (-17));
            }
        }
        TypedArray obtainStyledAttributes3 = kqkVar.a.getContext().obtainStyledAttributes(new int[]{16844141});
        int color2 = obtainStyledAttributes2.getColor(2, obtainStyledAttributes3.getColor(0, 0));
        if (kqkVar.b != null) {
            if (kqkVar.c) {
                Context context3 = kqkVar.a.getContext();
                if (kpz.h(context3).s(kpx.CONFIG_NAVIGATION_BAR_DIVIDER_COLOR)) {
                    color2 = kpz.h(context3).c(context3, kpx.CONFIG_NAVIGATION_BAR_DIVIDER_COLOR);
                }
            }
            kqkVar.b.setNavigationBarDividerColor(color2);
        }
        obtainStyledAttributes3.recycle();
        obtainStyledAttributes2.recycle();
        this.a.getWindow().addFlags(Integer.MIN_VALUE);
        this.a.getWindow().clearFlags(67108864);
        this.a.getWindow().clearFlags(134217728);
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    protected View a(LayoutInflater layoutInflater, int i2) {
        if (i2 == 0) {
            i2 = R.layout.partner_customization_layout;
        }
        return h(layoutInflater, 0, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public ViewGroup b(int i2) {
        if (i2 == 0) {
            i2 = R.id.suc_layout_content;
        }
        return super.b(i2);
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    protected final void c(AttributeSet attributeSet, int i2) {
        boolean z = true;
        this.f = true;
        Activity e = kpz.e(getContext());
        this.a = e;
        boolean u = kgj.u(e.getIntent());
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, kpg.d, i2, 0);
        if (!obtainStyledAttributes.hasValue(2)) {
            i.r("Attribute sucUsePartnerResource not found in ".concat(String.valueOf(String.valueOf(this.a.getComponentName()))));
        }
        if (!u && !obtainStyledAttributes.getBoolean(2, true)) {
            z = false;
        }
        this.f = z;
        this.h = obtainStyledAttributes.hasValue(0);
        this.g = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        this.a.getClass().getSimpleName();
    }

    public final boolean d() {
        if (!kpz.h(getContext()).m()) {
            return false;
        }
        if (this.h) {
            return true;
        }
        Context context = getContext();
        if (kpz.e == null) {
            try {
                kpz.e = context.getContentResolver().call(kpz.g(), "isDynamicColorEnabled", (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(kpz.a, "SetupWizard dynamic color supporting status unknown; return as false.");
                kpz.e = null;
            }
        }
        Bundle bundle = kpz.e;
        if (bundle == null || !bundle.getBoolean("isDynamicColorEnabled", false)) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        if (!this.f || !kpz.h(getContext()).m()) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        if (!d()) {
            return false;
        }
        if (!this.g && !kpz.u(getContext())) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        FragmentManager fragmentManager;
        super.onAttachedToWindow();
        Activity activity = this.a;
        String str = kpl.a;
        if (kgj.u(activity.getIntent()) && (fragmentManager = activity.getFragmentManager()) != null && !fragmentManager.isDestroyed()) {
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag("lifecycle_monitor");
            if (findFragmentByTag == null) {
                kpl kplVar = new kpl();
                try {
                    fragmentManager.beginTransaction().add(kplVar, "lifecycle_monitor").commitNow();
                    findFragmentByTag = kplVar;
                } catch (IllegalStateException e) {
                    Log.e(kpl.a, "Error occurred when attach to Activity:".concat(String.valueOf(String.valueOf(activity.getComponentName()))), e);
                }
            } else if (!(findFragmentByTag instanceof kpl)) {
                Log.wtf(kpl.a, String.valueOf(activity.getClass().getSimpleName()).concat(" Incorrect instance on lifecycle fragment."));
            }
            kpl kplVar2 = (kpl) findFragmentByTag;
        }
        if (kgj.u(this.a.getIntent())) {
            getViewTreeObserver().addOnWindowFocusChangeListener(this.b);
        }
        kqd kqdVar = (kqd) i(kqd.class);
        kqdVar.n.f(kqdVar.f(), false);
        kqdVar.n.g(kqdVar.g(), false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        PersistableBundle persistableBundle;
        PersistableBundle persistableBundle2;
        super.onDetachedFromWindow();
        if (kgj.u(this.a.getIntent())) {
            kqd kqdVar = (kqd) i(kqd.class);
            nfq nfqVar = kqdVar.n;
            boolean f = kqdVar.f();
            boolean g = kqdVar.g();
            nfqVar.a = nfq.e((String) nfqVar.a, f);
            nfqVar.b = nfq.e((String) nfqVar.b, g);
            kqe kqeVar = kqdVar.g;
            kqe kqeVar2 = kqdVar.h;
            if (kqeVar != null) {
                persistableBundle = kqeVar.a("PrimaryFooterButton");
            } else {
                persistableBundle = PersistableBundle.EMPTY;
            }
            if (kqeVar2 != null) {
                persistableBundle2 = kqeVar2.a("SecondaryFooterButton");
            } else {
                persistableBundle2 = PersistableBundle.EMPTY;
            }
            nfq nfqVar2 = kqdVar.n;
            PersistableBundle persistableBundle3 = PersistableBundle.EMPTY;
            PersistableBundle persistableBundle4 = new PersistableBundle();
            persistableBundle4.putString("PrimaryButtonVisibility", (String) nfqVar2.a);
            persistableBundle4.putString("SecondaryButtonVisibility", (String) nfqVar2.b);
            PersistableBundle[] persistableBundleArr = {persistableBundle2, persistableBundle3};
            int i2 = kpm.a;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(Arrays.asList(persistableBundle4, persistableBundle));
            Collections.addAll(arrayList, persistableBundleArr);
            PersistableBundle persistableBundle5 = new PersistableBundle();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                PersistableBundle persistableBundle6 = (PersistableBundle) arrayList.get(i3);
                for (String str : persistableBundle6.keySet()) {
                    knj.b(!persistableBundle5.containsKey(str), String.format("Found duplicate key [%s] while attempting to merge bundles.", str));
                }
                persistableBundle5.putAll(persistableBundle6);
            }
            kpw.a(getContext(), CustomEvent.a(MetricKey.b("SetupCompatMetrics", this.a), persistableBundle5));
        }
        getViewTreeObserver().removeOnWindowFocusChangeListener(this.b);
    }

    public kpf(Context context, int i2) {
        this(context, i2, 0);
    }

    public kpf(Context context, int i2, int i3) {
        super(context, i2, i3);
        this.b = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: kpe
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                kpf kpfVar = kpf.this;
                kpp a = kpp.a(kpfVar.getContext());
                String shortString = kpfVar.a.getComponentName().toShortString();
                Activity activity = kpfVar.a;
                Bundle bundle = new Bundle();
                bundle.putString("packageName", activity.getComponentName().getPackageName());
                bundle.putString("screenName", activity.getComponentName().getShortClassName());
                bundle.putInt("hash", kpfVar.hashCode());
                bundle.putBoolean("focus", z);
                bundle.putLong("timeInMillis", System.currentTimeMillis());
                a.e(shortString, bundle);
            }
        };
        l(null, R.attr.sucLayoutTheme);
    }

    public kpf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: kpe
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                kpf kpfVar = kpf.this;
                kpp a = kpp.a(kpfVar.getContext());
                String shortString = kpfVar.a.getComponentName().toShortString();
                Activity activity = kpfVar.a;
                Bundle bundle = new Bundle();
                bundle.putString("packageName", activity.getComponentName().getPackageName());
                bundle.putString("screenName", activity.getComponentName().getShortClassName());
                bundle.putInt("hash", kpfVar.hashCode());
                bundle.putBoolean("focus", z);
                bundle.putLong("timeInMillis", System.currentTimeMillis());
                a.e(shortString, bundle);
            }
        };
        l(attributeSet, R.attr.sucLayoutTheme);
    }

    public kpf(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.b = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: kpe
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                kpf kpfVar = kpf.this;
                kpp a = kpp.a(kpfVar.getContext());
                String shortString = kpfVar.a.getComponentName().toShortString();
                Activity activity = kpfVar.a;
                Bundle bundle = new Bundle();
                bundle.putString("packageName", activity.getComponentName().getPackageName());
                bundle.putString("screenName", activity.getComponentName().getShortClassName());
                bundle.putInt("hash", kpfVar.hashCode());
                bundle.putBoolean("focus", z);
                bundle.putLong("timeInMillis", System.currentTimeMillis());
                a.e(shortString, bundle);
            }
        };
        l(attributeSet, i2);
    }
}
