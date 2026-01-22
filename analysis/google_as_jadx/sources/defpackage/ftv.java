package defpackage;

import android.app.assist.AssistStructure;
import android.webkit.WebView;
import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: ftv  reason: default package */
/* loaded from: classes.dex */
final class ftv implements ftz {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flo.b;
    private final AssistStructure c;

    public ftv(AssistStructure assistStructure) {
        this.c = assistStructure;
    }

    @Override // defpackage.ftz
    public final fos a(AssistStructure.ViewNode viewNode, int i, int i2) {
        int top;
        int left = i + viewNode.getLeft();
        String className = viewNode.getClassName();
        int i3 = fqa.a;
        if (className == null) {
            className = "";
        }
        if (className.equals(WebView.class.getName())) {
            mjc G = doz.G(this.c, new Predicate() { // from class: ftu
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    int i4 = ftv.a;
                    return doz.B((AssistStructure.ViewNode) obj, "toolbar");
                }
            });
            if (G == null) {
                ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/ChromeViewParser", "getVisibleToolbarHeight", 63, "ChromeViewParser.java")).s("Could not find Chrome toolbar.");
            } else {
                ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/ChromeViewParser", "getVisibleToolbarHeight", 67, "ChromeViewParser.java")).A("Found Chrome toolbar (height=%d, is_visible=%b)", ((AssistStructure.ViewNode) G.b).getHeight(), G.a);
                if (G.a) {
                    top = ((AssistStructure.ViewNode) G.b).getHeight();
                }
            }
            top = 0;
        } else {
            top = viewNode.getTop();
        }
        int i4 = i2 + top;
        mns D = doz.D(viewNode, left, i4);
        for (int i5 = 0; i5 < viewNode.getChildCount(); i5++) {
            AssistStructure.ViewNode childAt = viewNode.getChildAt(i5);
            if (doz.C(childAt)) {
                D.D(a(childAt, left, i4));
            }
        }
        return (fos) D.m();
    }
}
