package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f2751a;

    /* renamed from: b  reason: collision with root package name */
    int f2752b = -1;

    /* renamed from: c  reason: collision with root package name */
    int f2753c = -1;

    /* renamed from: d  reason: collision with root package name */
    private SparseArray<a> f2754d = new SparseArray<>();

    /* renamed from: e  reason: collision with root package name */
    private SparseArray<e> f2755e = new SparseArray<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f2756a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<b> f2757b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        int f2758c;

        /* renamed from: d  reason: collision with root package name */
        e f2759d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f2758c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), k.f2883d5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == k.f2890e5) {
                    this.f2756a = obtainStyledAttributes.getResourceId(index, this.f2756a);
                } else if (index == k.f2897f5) {
                    this.f2758c = obtainStyledAttributes.getResourceId(index, this.f2758c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2758c);
                    context.getResources().getResourceName(this.f2758c);
                    if ("layout".equals(resourceTypeName)) {
                        e eVar = new e();
                        this.f2759d = eVar;
                        eVar.e(context, this.f2758c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f2757b.add(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        float f2760a;

        /* renamed from: b  reason: collision with root package name */
        float f2761b;

        /* renamed from: c  reason: collision with root package name */
        float f2762c;

        /* renamed from: d  reason: collision with root package name */
        float f2763d;

        /* renamed from: e  reason: collision with root package name */
        int f2764e;

        /* renamed from: f  reason: collision with root package name */
        e f2765f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f2760a = Float.NaN;
            this.f2761b = Float.NaN;
            this.f2762c = Float.NaN;
            this.f2763d = Float.NaN;
            this.f2764e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), k.f3037z5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == k.A5) {
                    this.f2764e = obtainStyledAttributes.getResourceId(index, this.f2764e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2764e);
                    context.getResources().getResourceName(this.f2764e);
                    if ("layout".equals(resourceTypeName)) {
                        e eVar = new e();
                        this.f2765f = eVar;
                        eVar.e(context, this.f2764e);
                    }
                } else if (index == k.B5) {
                    this.f2763d = obtainStyledAttributes.getDimension(index, this.f2763d);
                } else if (index == k.C5) {
                    this.f2761b = obtainStyledAttributes.getDimension(index, this.f2761b);
                } else if (index == k.D5) {
                    this.f2762c = obtainStyledAttributes.getDimension(index, this.f2762c);
                } else if (index == k.E5) {
                    this.f2760a = obtainStyledAttributes.getDimension(index, this.f2760a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f2751a = constraintLayout;
        a(context, i10);
    }

    private void a(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        a aVar = null;
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                    continue;
                } else if (eventType != 2) {
                    continue;
                } else {
                    String name = xml.getName();
                    char c10 = 65535;
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c10 = 4;
                                break;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c10 = 2;
                                break;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                c10 = 0;
                                break;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c10 = 3;
                                break;
                            }
                            break;
                    }
                    if (c10 != 0 && c10 != 1) {
                        if (c10 == 2) {
                            aVar = new a(context, xml);
                            this.f2754d.put(aVar.f2756a, aVar);
                            continue;
                        } else if (c10 == 3) {
                            b bVar = new b(context, xml);
                            if (aVar != null) {
                                aVar.a(bVar);
                                continue;
                            } else {
                                continue;
                            }
                        } else if (c10 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            continue;
                        } else {
                            b(context, xml);
                            continue;
                        }
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        e eVar = new e();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if ("id".equals(xmlPullParser.getAttributeName(i10))) {
                String attributeValue = xmlPullParser.getAttributeValue(i10);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                eVar.m(context, xmlPullParser);
                this.f2755e.put(identifier, eVar);
                return;
            }
        }
    }

    public void c(g gVar) {
    }
}
