package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class e {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static int a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    /* loaded from: classes.dex */
    public static final class c implements b {

        /* renamed from: a  reason: collision with root package name */
        private final d[] f3319a;

        public c(d[] dVarArr) {
            this.f3319a = dVarArr;
        }

        public d[] a() {
            return this.f3319a;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f3320a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3321b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f3322c;

        /* renamed from: d  reason: collision with root package name */
        private final String f3323d;

        /* renamed from: e  reason: collision with root package name */
        private final int f3324e;

        /* renamed from: f  reason: collision with root package name */
        private final int f3325f;

        public d(String str, int i10, boolean z9, String str2, int i11, int i12) {
            this.f3320a = str;
            this.f3321b = i10;
            this.f3322c = z9;
            this.f3323d = str2;
            this.f3324e = i11;
            this.f3325f = i12;
        }

        public String a() {
            return this.f3320a;
        }

        public int b() {
            return this.f3325f;
        }

        public int c() {
            return this.f3324e;
        }

        public String d() {
            return this.f3323d;
        }

        public int e() {
            return this.f3321b;
        }

        public boolean f() {
            return this.f3322c;
        }
    }

    /* renamed from: androidx.core.content.res.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0031e implements b {

        /* renamed from: a  reason: collision with root package name */
        private final v0.g f3326a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3327b;

        /* renamed from: c  reason: collision with root package name */
        private final int f3328c;

        /* renamed from: d  reason: collision with root package name */
        private final String f3329d;

        public C0031e(v0.g gVar, int i10, int i11, String str) {
            this.f3326a = gVar;
            this.f3328c = i10;
            this.f3327b = i11;
            this.f3329d = str;
        }

        public int a() {
            return this.f3328c;
        }

        public v0.g b() {
            return this.f3326a;
        }

        public String c() {
            return this.f3329d;
        }

        public int d() {
            return this.f3327b;
        }
    }

    private static int a(TypedArray typedArray, int i10) {
        return a.a(typedArray, i10);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List<List<byte[]>> c(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(obtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < obtainTypedArray.length(); i11++) {
                    int resourceId = obtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), s0.g.f15272h);
        String string = obtainAttributes.getString(s0.g.f15273i);
        String string2 = obtainAttributes.getString(s0.g.f15277m);
        String string3 = obtainAttributes.getString(s0.g.f15278n);
        int resourceId = obtainAttributes.getResourceId(s0.g.f15274j, 0);
        int integer = obtainAttributes.getInteger(s0.g.f15275k, 1);
        int integer2 = obtainAttributes.getInteger(s0.g.f15276l, 500);
        String string4 = obtainAttributes.getString(s0.g.f15279o);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            return new C0031e(new v0.g(string, string2, string3, c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    private static d f(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), s0.g.f15280p);
        int i10 = s0.g.f15289y;
        if (!obtainAttributes.hasValue(i10)) {
            i10 = s0.g.f15282r;
        }
        int i11 = obtainAttributes.getInt(i10, 400);
        int i12 = s0.g.f15287w;
        if (!obtainAttributes.hasValue(i12)) {
            i12 = s0.g.f15283s;
        }
        boolean z9 = 1 == obtainAttributes.getInt(i12, 0);
        int i13 = s0.g.f15290z;
        if (!obtainAttributes.hasValue(i13)) {
            i13 = s0.g.f15284t;
        }
        int i14 = s0.g.f15288x;
        if (!obtainAttributes.hasValue(i14)) {
            i14 = s0.g.f15285u;
        }
        String string = obtainAttributes.getString(i14);
        int i15 = obtainAttributes.getInt(i13, 0);
        int i16 = s0.g.f15286v;
        if (!obtainAttributes.hasValue(i16)) {
            i16 = s0.g.f15281q;
        }
        int resourceId = obtainAttributes.getResourceId(i16, 0);
        String string2 = obtainAttributes.getString(i16);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(string2, i11, z9, string, i15, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    private static List<byte[]> h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
