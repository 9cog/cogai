package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: PG */
/* renamed from: eo  reason: default package */
/* loaded from: classes.dex */
public final class eo extends MenuInflater {
    static final Class[] a;
    static final Class[] b;
    final Object[] c;
    final Object[] d;
    final Context e;
    public Object f;

    static {
        Class[] clsArr = {Context.class};
        a = clsArr;
        b = clsArr;
    }

    public eo(Context context) {
        super(context);
        this.e = context;
        Object[] objArr = {context};
        this.c = objArr;
        this.d = objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        boolean z;
        boolean z2;
        en enVar = new en(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got ".concat(String.valueOf(name)));
                }
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        String str = null;
        boolean z3 = false;
        boolean z4 = false;
        while (!z3) {
            if (eventType != 1) {
                z3 = z3;
                boolean z5 = z4;
                if (eventType != 2) {
                    if (eventType == 3) {
                        String name2 = xmlPullParser.getName();
                        if (z4) {
                            if (name2.equals(str)) {
                                str = null;
                                z = false;
                            } else {
                                z2 = true;
                            }
                        } else {
                            z2 = false;
                        }
                        if (name2.equals("group")) {
                            enVar.c();
                            z3 = z3;
                            z5 = z2;
                        } else if (name2.equals("item")) {
                            z3 = z3;
                            z5 = z2;
                            if (!enVar.h) {
                                wl wlVar = enVar.F;
                                if (wlVar != null && wlVar.c()) {
                                    enVar.a();
                                    z3 = z3;
                                    z5 = z2;
                                } else {
                                    enVar.h = true;
                                    enVar.d(enVar.a.add(enVar.b, enVar.i, enVar.j, enVar.k));
                                    z3 = z3;
                                    z5 = z2;
                                }
                            }
                        } else {
                            z3 = z3;
                            z5 = z2;
                            if (name2.equals("menu")) {
                                z3 = true;
                                z5 = z2;
                            }
                        }
                    }
                    z = z5;
                } else {
                    if (!z4) {
                        String name3 = xmlPullParser.getName();
                        if (name3.equals("group")) {
                            TypedArray obtainStyledAttributes = enVar.E.e.obtainStyledAttributes(attributeSet, ed.p);
                            enVar.b = obtainStyledAttributes.getResourceId(1, 0);
                            enVar.c = obtainStyledAttributes.getInt(3, 0);
                            enVar.d = obtainStyledAttributes.getInt(4, 0);
                            enVar.e = obtainStyledAttributes.getInt(5, 0);
                            enVar.f = obtainStyledAttributes.getBoolean(2, true);
                            enVar.g = obtainStyledAttributes.getBoolean(0, true);
                            obtainStyledAttributes.recycle();
                        } else if (name3.equals("item")) {
                            iru s = iru.s(enVar.E.e, attributeSet, ed.q);
                            enVar.i = s.i(2, 0);
                            enVar.j = (s.f(5, enVar.c) & (-65536)) | ((char) s.f(6, enVar.d));
                            enVar.k = s.m(7);
                            enVar.l = s.m(8);
                            enVar.m = s.i(0, 0);
                            enVar.n = en.e(s.n(9));
                            enVar.o = s.f(16, 4096);
                            enVar.p = en.e(s.n(10));
                            enVar.q = s.f(20, 4096);
                            if (s.q(11)) {
                                enVar.r = s.p(11, false) ? 1 : 0;
                            } else {
                                enVar.r = enVar.e;
                            }
                            enVar.s = s.p(3, false);
                            enVar.t = s.p(4, enVar.f);
                            enVar.u = s.p(1, enVar.g);
                            enVar.v = s.f(21, -1);
                            enVar.z = s.n(12);
                            enVar.w = s.i(13, 0);
                            enVar.x = s.n(15);
                            enVar.y = s.n(14);
                            String str2 = enVar.y;
                            if (str2 != null) {
                                if (enVar.w == 0 && enVar.x == null) {
                                    enVar.F = (wl) enVar.b(str2, b, enVar.E.d);
                                    enVar.A = s.m(17);
                                    enVar.B = s.m(22);
                                    if (!s.q(19)) {
                                        int f = s.f(19, -1);
                                        PorterDuff.Mode mode = enVar.D;
                                        Rect rect = ja.a;
                                        enVar.D = a.f(f, mode);
                                    } else {
                                        enVar.D = null;
                                    }
                                    if (!s.q(18)) {
                                        enVar.C = s.j(18);
                                    } else {
                                        enVar.C = null;
                                    }
                                    s.o();
                                    enVar.h = false;
                                } else {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                            }
                            enVar.F = null;
                            enVar.A = s.m(17);
                            enVar.B = s.m(22);
                            if (!s.q(19)) {
                            }
                            if (!s.q(18)) {
                            }
                            s.o();
                            enVar.h = false;
                        } else if (name3.equals("menu")) {
                            b(xmlPullParser, attributeSet, enVar.a());
                            z = false;
                        } else {
                            str = name3;
                        }
                        z = false;
                    }
                    z = true;
                }
                z4 = z;
                eventType = xmlPullParser.next();
                z3 = z3;
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    public final Object a(Object obj) {
        if (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) {
            return a(((ContextWrapper) obj).getBaseContext());
        }
        return obj;
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (menu instanceof uq) {
            XmlResourceParser xmlResourceParser = null;
            boolean z = false;
            try {
                try {
                    xmlResourceParser = this.e.getResources().getLayout(i);
                    AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                    if (menu instanceof fg) {
                        fg fgVar = (fg) menu;
                        if (!fgVar.h) {
                            fgVar.s();
                            z = true;
                        }
                    }
                    b(xmlResourceParser, asAttributeSet, menu);
                    if (xmlResourceParser != null) {
                        return;
                    }
                    return;
                } catch (IOException e) {
                    throw new InflateException("Error inflating menu XML", e);
                } catch (XmlPullParserException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } finally {
                if (z) {
                    ((fg) menu).r();
                }
                if (xmlResourceParser != null) {
                    xmlResourceParser.close();
                }
            }
        }
        super.inflate(i, menu);
    }
}
