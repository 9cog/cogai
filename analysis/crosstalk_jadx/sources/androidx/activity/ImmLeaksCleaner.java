package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.g;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public final class ImmLeaksCleaner implements androidx.lifecycle.j {

    /* renamed from: f  reason: collision with root package name */
    public static final c f242f = new c(null);

    /* renamed from: g  reason: collision with root package name */
    private static final o7.e<a> f243g;

    /* renamed from: e  reason: collision with root package name */
    private final Activity f244e;

    /* loaded from: classes.dex */
    public static abstract class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public abstract boolean a(InputMethodManager inputMethodManager);

        public abstract Object b(InputMethodManager inputMethodManager);

        public abstract View c(InputMethodManager inputMethodManager);
    }

    /* loaded from: classes.dex */
    static final class b extends kotlin.jvm.internal.l implements y7.a<a> {

        /* renamed from: e  reason: collision with root package name */
        public static final b f245e = new b();

        b() {
            super(0);
        }

        @Override // y7.a
        /* renamed from: a */
        public final a invoke() {
            try {
                Field servedViewField = InputMethodManager.class.getDeclaredField("mServedView");
                servedViewField.setAccessible(true);
                Field nextServedViewField = InputMethodManager.class.getDeclaredField("mNextServedView");
                nextServedViewField.setAccessible(true);
                Field hField = InputMethodManager.class.getDeclaredField("mH");
                hField.setAccessible(true);
                kotlin.jvm.internal.k.d(hField, "hField");
                kotlin.jvm.internal.k.d(servedViewField, "servedViewField");
                kotlin.jvm.internal.k.d(nextServedViewField, "nextServedViewField");
                return new e(hField, servedViewField, nextServedViewField);
            } catch (NoSuchFieldException unused) {
                return d.f246a;
            }
        }
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    /* loaded from: classes.dex */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final a a() {
            return (a) ImmLeaksCleaner.f243g.getValue();
        }
    }

    /* loaded from: classes.dex */
    public static final class d extends a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f246a = new d();

        private d() {
            super(null);
        }

        @Override // androidx.activity.ImmLeaksCleaner.a
        public boolean a(InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.k.e(inputMethodManager, "<this>");
            return false;
        }

        @Override // androidx.activity.ImmLeaksCleaner.a
        public Object b(InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.k.e(inputMethodManager, "<this>");
            return null;
        }

        @Override // androidx.activity.ImmLeaksCleaner.a
        public View c(InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.k.e(inputMethodManager, "<this>");
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static final class e extends a {

        /* renamed from: a  reason: collision with root package name */
        private final Field f247a;

        /* renamed from: b  reason: collision with root package name */
        private final Field f248b;

        /* renamed from: c  reason: collision with root package name */
        private final Field f249c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Field hField, Field servedViewField, Field nextServedViewField) {
            super(null);
            kotlin.jvm.internal.k.e(hField, "hField");
            kotlin.jvm.internal.k.e(servedViewField, "servedViewField");
            kotlin.jvm.internal.k.e(nextServedViewField, "nextServedViewField");
            this.f247a = hField;
            this.f248b = servedViewField;
            this.f249c = nextServedViewField;
        }

        @Override // androidx.activity.ImmLeaksCleaner.a
        public boolean a(InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.k.e(inputMethodManager, "<this>");
            try {
                this.f249c.set(inputMethodManager, null);
                return true;
            } catch (IllegalAccessException unused) {
                return false;
            }
        }

        @Override // androidx.activity.ImmLeaksCleaner.a
        public Object b(InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.k.e(inputMethodManager, "<this>");
            try {
                return this.f247a.get(inputMethodManager);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // androidx.activity.ImmLeaksCleaner.a
        public View c(InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.k.e(inputMethodManager, "<this>");
            try {
                return (View) this.f248b.get(inputMethodManager);
            } catch (ClassCastException | IllegalAccessException unused) {
                return null;
            }
        }
    }

    static {
        o7.e<a> a10;
        a10 = o7.g.a(b.f245e);
        f243g = a10;
    }

    public ImmLeaksCleaner(Activity activity) {
        kotlin.jvm.internal.k.e(activity, "activity");
        this.f244e = activity;
    }

    @Override // androidx.lifecycle.j
    public void g(androidx.lifecycle.l source, g.a event) {
        kotlin.jvm.internal.k.e(source, "source");
        kotlin.jvm.internal.k.e(event, "event");
        if (event != g.a.ON_DESTROY) {
            return;
        }
        Object systemService = this.f244e.getSystemService("input_method");
        kotlin.jvm.internal.k.c(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        a a10 = f242f.a();
        Object b10 = a10.b(inputMethodManager);
        if (b10 == null) {
            return;
        }
        synchronized (b10) {
            View c10 = a10.c(inputMethodManager);
            if (c10 == null) {
                return;
            }
            if (c10.isAttachedToWindow()) {
                return;
            }
            boolean a11 = a10.a(inputMethodManager);
            if (a11) {
                inputMethodManager.isActive();
            }
        }
    }
}
