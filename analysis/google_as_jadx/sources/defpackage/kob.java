package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import android.widget.Button;
import com.google.android.as.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: PG */
/* renamed from: kob  reason: default package */
/* loaded from: classes.dex */
public final class kob {
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public kob() {
    }

    private final void c() {
        this.b = new knr();
        this.c = new int[10];
        this.d = new knr[10];
    }

    public final huu a() {
        hgz.at(this.d);
        if (this.c == null) {
            this.c = "Download result code: ".concat(String.valueOf(((hut) this.d).name()));
        }
        return new huu(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$OnClickListener, java.lang.Object] */
    public final void b() {
        ((Button) this.c).setText((CharSequence) this.b);
        ((Button) this.c).setOnClickListener(this.d);
        ((Button) this.c).setTextColor(this.a);
        if (!TextUtils.isEmpty(this.b)) {
            ((Button) this.c).setVisibility(0);
        } else {
            ((Button) this.c).setVisibility(8);
        }
    }

    public kob(Context context, int i) {
        int depth;
        TypedArray obtainStyledAttributes;
        c();
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                int next = xml.next();
                if (next == 2) {
                    if (xml.getName().equals("selector")) {
                        Resources.Theme theme = context.getTheme();
                        int depth2 = xml.getDepth() + 1;
                        while (true) {
                            int next2 = xml.next();
                            if (next2 == 1 || ((depth = xml.getDepth()) < depth2 && next2 == 3)) {
                                break;
                            } else if (next2 == 2 && depth <= depth2 && xml.getName().equals("item")) {
                                Resources resources = context.getResources();
                                if (theme == null) {
                                    obtainStyledAttributes = resources.obtainAttributes(asAttributeSet, knn.a);
                                } else {
                                    obtainStyledAttributes = theme.obtainStyledAttributes(asAttributeSet, knn.a, 0, 0);
                                }
                                knr knrVar = new knr(knr.b(context, obtainStyledAttributes.getResourceId(0, 0), obtainStyledAttributes.getResourceId(1, 0), new kne(0.0f)));
                                obtainStyledAttributes.recycle();
                                int attributeCount = asAttributeSet.getAttributeCount();
                                int[] iArr = new int[attributeCount];
                                int i2 = 0;
                                for (int i3 = 0; i3 < attributeCount; i3++) {
                                    int attributeNameResource = asAttributeSet.getAttributeNameResource(i3);
                                    if (attributeNameResource != R.attr.shapeAppearance && attributeNameResource != R.attr.shapeAppearanceOverlay) {
                                        int i4 = i2 + 1;
                                        iArr[i2] = asAttributeSet.getAttributeBooleanValue(i3, false) ? attributeNameResource : -attributeNameResource;
                                        i2 = i4;
                                    }
                                }
                                int[] trimStateSet = StateSet.trimStateSet(iArr, i2);
                                int i5 = this.a;
                                if (i5 == 0 || trimStateSet.length == 0) {
                                    this.b = knrVar;
                                }
                                Object obj = this.c;
                                if (i5 >= ((int[][]) obj).length) {
                                    int i6 = i5 + 10;
                                    int[][] iArr2 = new int[i6];
                                    System.arraycopy(obj, 0, iArr2, 0, i5);
                                    this.c = iArr2;
                                    knr[] knrVarArr = new knr[i6];
                                    System.arraycopy(this.d, 0, knrVarArr, 0, i5);
                                    this.d = knrVarArr;
                                }
                                Object obj2 = this.c;
                                int i7 = this.a;
                                ((int[][]) obj2)[i7] = trimStateSet;
                                ((knr[]) this.d)[i7] = knrVar;
                                this.a = i7 + 1;
                            }
                        }
                    }
                    if (xml != null) {
                        xml.close();
                        return;
                    }
                    return;
                } else if (next == 1) {
                    throw new XmlPullParserException("No start tag found");
                }
            }
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            c();
        }
    }
}
