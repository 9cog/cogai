package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
/* loaded from: classes.dex */
public class d extends ContextWrapper {

    /* renamed from: f  reason: collision with root package name */
    private static Configuration f580f;

    /* renamed from: a  reason: collision with root package name */
    private int f581a;

    /* renamed from: b  reason: collision with root package name */
    private Resources.Theme f582b;

    /* renamed from: c  reason: collision with root package name */
    private LayoutInflater f583c;

    /* renamed from: d  reason: collision with root package name */
    private Configuration f584d;

    /* renamed from: e  reason: collision with root package name */
    private Resources f585e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static Context a(d dVar, Configuration configuration) {
            return dVar.createConfigurationContext(configuration);
        }
    }

    public d() {
        super(null);
    }

    public d(Context context, int i10) {
        super(context);
        this.f581a = i10;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f582b = theme;
    }

    private Resources b() {
        if (this.f585e == null) {
            Configuration configuration = this.f584d;
            this.f585e = (configuration == null || (Build.VERSION.SDK_INT >= 26 && e(configuration))) ? super.getResources() : a.a(this, this.f584d).getResources();
        }
        return this.f585e;
    }

    private void d() {
        boolean z9 = this.f582b == null;
        if (z9) {
            this.f582b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f582b.setTo(theme);
            }
        }
        f(this.f582b, this.f581a, z9);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f580f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f580f = configuration2;
        }
        return configuration.equals(f580f);
    }

    public void a(Configuration configuration) {
        if (this.f585e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f584d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f584d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f581a;
    }

    protected void f(Resources.Theme theme, int i10, boolean z9) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.f583c == null) {
                this.f583c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
            }
            return this.f583c;
        }
        return getBaseContext().getSystemService(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f582b;
        if (theme != null) {
            return theme;
        }
        if (this.f581a == 0) {
            this.f581a = h.i.f9253e;
        }
        d();
        return this.f582b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f581a != i10) {
            this.f581a = i10;
            d();
        }
    }
}
