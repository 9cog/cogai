package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.l2;
import androidx.appcompat.widget.m1;
import androidx.core.view.d0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class g extends MenuInflater {

    /* renamed from: e  reason: collision with root package name */
    static final Class<?>[] f599e;

    /* renamed from: f  reason: collision with root package name */
    static final Class<?>[] f600f;

    /* renamed from: a  reason: collision with root package name */
    final Object[] f601a;

    /* renamed from: b  reason: collision with root package name */
    final Object[] f602b;

    /* renamed from: c  reason: collision with root package name */
    Context f603c;

    /* renamed from: d  reason: collision with root package name */
    private Object f604d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c  reason: collision with root package name */
        private static final Class<?>[] f605c = {MenuItem.class};

        /* renamed from: a  reason: collision with root package name */
        private Object f606a;

        /* renamed from: b  reason: collision with root package name */
        private Method f607b;

        public a(Object obj, String str) {
            this.f606a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f607b = cls.getMethod(str, f605c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f607b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f607b.invoke(this.f606a, menuItem)).booleanValue();
                }
                this.f607b.invoke(this.f606a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b {
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* renamed from: a  reason: collision with root package name */
        private Menu f608a;

        /* renamed from: b  reason: collision with root package name */
        private int f609b;

        /* renamed from: c  reason: collision with root package name */
        private int f610c;

        /* renamed from: d  reason: collision with root package name */
        private int f611d;

        /* renamed from: e  reason: collision with root package name */
        private int f612e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f613f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f614g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f615h;

        /* renamed from: i  reason: collision with root package name */
        private int f616i;

        /* renamed from: j  reason: collision with root package name */
        private int f617j;

        /* renamed from: k  reason: collision with root package name */
        private CharSequence f618k;

        /* renamed from: l  reason: collision with root package name */
        private CharSequence f619l;

        /* renamed from: m  reason: collision with root package name */
        private int f620m;

        /* renamed from: n  reason: collision with root package name */
        private char f621n;

        /* renamed from: o  reason: collision with root package name */
        private int f622o;

        /* renamed from: p  reason: collision with root package name */
        private char f623p;

        /* renamed from: q  reason: collision with root package name */
        private int f624q;

        /* renamed from: r  reason: collision with root package name */
        private int f625r;

        /* renamed from: s  reason: collision with root package name */
        private boolean f626s;

        /* renamed from: t  reason: collision with root package name */
        private boolean f627t;

        /* renamed from: u  reason: collision with root package name */
        private boolean f628u;

        /* renamed from: v  reason: collision with root package name */
        private int f629v;

        /* renamed from: w  reason: collision with root package name */
        private int f630w;

        /* renamed from: x  reason: collision with root package name */
        private String f631x;

        /* renamed from: y  reason: collision with root package name */
        private String f632y;

        /* renamed from: z  reason: collision with root package name */
        private String f633z;

        public b(Menu menu) {
            this.f608a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f603c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z9 = false;
            menuItem.setChecked(this.f626s).setVisible(this.f627t).setEnabled(this.f628u).setCheckable(this.f625r >= 1).setTitleCondensed(this.f619l).setIcon(this.f620m);
            int i10 = this.f629v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f633z != null) {
                if (g.this.f603c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f633z));
            }
            if (this.f625r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.i) {
                    ((androidx.appcompat.view.menu.i) menuItem).t(true);
                } else if (menuItem instanceof androidx.appcompat.view.menu.j) {
                    ((androidx.appcompat.view.menu.j) menuItem).h(true);
                }
            }
            String str = this.f631x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f599e, g.this.f601a));
                z9 = true;
            }
            int i11 = this.f630w;
            if (i11 > 0) {
                if (z9) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                d0.a(menuItem, bVar);
            }
            d0.c(menuItem, this.B);
            d0.g(menuItem, this.C);
            d0.b(menuItem, this.f621n, this.f622o);
            d0.f(menuItem, this.f623p, this.f624q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                d0.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                d0.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f615h = true;
            i(this.f608a.add(this.f609b, this.f616i, this.f617j, this.f618k));
        }

        public SubMenu b() {
            this.f615h = true;
            SubMenu addSubMenu = this.f608a.addSubMenu(this.f609b, this.f616i, this.f617j, this.f618k);
            i(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean d() {
            return this.f615h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = g.this.f603c.obtainStyledAttributes(attributeSet, h.j.f9326o1);
            this.f609b = obtainStyledAttributes.getResourceId(h.j.f9336q1, 0);
            this.f610c = obtainStyledAttributes.getInt(h.j.f9346s1, 0);
            this.f611d = obtainStyledAttributes.getInt(h.j.f9351t1, 0);
            this.f612e = obtainStyledAttributes.getInt(h.j.f9356u1, 0);
            this.f613f = obtainStyledAttributes.getBoolean(h.j.f9341r1, true);
            this.f614g = obtainStyledAttributes.getBoolean(h.j.f9331p1, true);
            obtainStyledAttributes.recycle();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void g(AttributeSet attributeSet) {
            l2 u9 = l2.u(g.this.f603c, attributeSet, h.j.f9361v1);
            this.f616i = u9.n(h.j.f9376y1, 0);
            this.f617j = (u9.k(h.j.B1, this.f610c) & (-65536)) | (u9.k(h.j.C1, this.f611d) & 65535);
            this.f618k = u9.p(h.j.D1);
            this.f619l = u9.p(h.j.E1);
            this.f620m = u9.n(h.j.f9366w1, 0);
            this.f621n = c(u9.o(h.j.F1));
            this.f622o = u9.k(h.j.M1, RecognitionOptions.AZTEC);
            this.f623p = c(u9.o(h.j.G1));
            this.f624q = u9.k(h.j.Q1, RecognitionOptions.AZTEC);
            int i10 = h.j.H1;
            this.f625r = u9.s(i10) ? u9.a(i10, false) : this.f612e;
            this.f626s = u9.a(h.j.f9381z1, false);
            this.f627t = u9.a(h.j.A1, this.f613f);
            this.f628u = u9.a(h.j.f9371x1, this.f614g);
            this.f629v = u9.k(h.j.R1, -1);
            this.f633z = u9.o(h.j.I1);
            this.f630w = u9.n(h.j.J1, 0);
            this.f631x = u9.o(h.j.L1);
            String o10 = u9.o(h.j.K1);
            this.f632y = o10;
            boolean z9 = o10 != null;
            if (z9 && this.f630w == 0 && this.f631x == null) {
                this.A = (androidx.core.view.b) e(o10, g.f600f, g.this.f602b);
            } else {
                if (z9) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = u9.p(h.j.N1);
            this.C = u9.p(h.j.S1);
            int i11 = h.j.P1;
            if (u9.s(i11)) {
                this.E = m1.d(u9.k(i11, -1), this.E);
            } else {
                this.E = null;
            }
            int i12 = h.j.O1;
            if (u9.s(i12)) {
                this.D = u9.c(i12);
            } else {
                this.D = null;
            }
            u9.w();
            this.f615h = false;
        }

        public void h() {
            this.f609b = 0;
            this.f610c = 0;
            this.f611d = 0;
            this.f612e = 0;
            this.f613f = true;
            this.f614g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f599e = clsArr;
        f600f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f603c = context;
        Object[] objArr = {context};
        this.f601a = objArr;
        this.f602b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
        r8 = null;
        r6 = false;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
        if (r6 != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        if (r15 == 1) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        if (r15 == 2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
        if (r15 == 3) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
        if (r7 == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
        if (r15.equals(r8) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
        r8 = null;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
        if (r15.equals("group") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
        r0.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
        if (r15.equals("item") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
        if (r0.d() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
        r15 = r0.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
        if (r15 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        if (r15.a() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
        r0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
        r0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
        if (r15.equals("menu") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
        if (r7 == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0099, code lost:
        if (r15.equals("group") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009b, code lost:
        r0.f(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a3, code lost:
        if (r15.equals("item") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a5, code lost:
        r0.g(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ad, code lost:
        if (r15.equals("menu") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
        c(r13, r14, r0.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b7, code lost:
        r8 = r15;
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b9, code lost:
        r15 = r13.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c5, code lost:
        throw new java.lang.RuntimeException("Unexpected end of document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c6, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            }
        }
    }

    Object b() {
        if (this.f604d == null) {
            this.f604d = a(this.f603c);
        }
        return this.f604d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof t0.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f603c.getResources().getLayout(i10);
                    c(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                } catch (XmlPullParserException e10) {
                    throw new InflateException("Error inflating menu XML", e10);
                }
            } catch (IOException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }
}
