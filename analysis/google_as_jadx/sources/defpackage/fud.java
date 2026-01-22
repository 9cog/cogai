package defpackage;

import android.app.assist.AssistStructure;
import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: fud  reason: default package */
/* loaded from: classes.dex */
final class fud implements ftz {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flo.b;
    private final AssistStructure c;

    public fud(AssistStructure assistStructure) {
        this.c = assistStructure;
    }

    @Override // defpackage.ftz
    public final fos a(AssistStructure.ViewNode viewNode, int i, int i2) {
        int top;
        int left = i + viewNode.getLeft();
        if (doz.B(viewNode, "video_metadata_layout")) {
            mjc G = doz.G(this.c, new Predicate() { // from class: fuc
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
                    int i3 = fud.a;
                    return doz.B((AssistStructure.ViewNode) obj, "watch_player");
                }
            });
            if (G == null) {
                ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/YouTubeViewParser", "getPlayerViewHeight", 57, "YouTubeViewParser.java")).s("Could not find YouTube player view.");
            } else {
                ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/YouTubeViewParser", "getPlayerViewHeight", 61, "YouTubeViewParser.java")).t("Found YouTube player view (height=%d)", ((AssistStructure.ViewNode) G.b).getHeight());
                if (G.a) {
                    top = ((AssistStructure.ViewNode) G.b).getHeight();
                }
            }
            top = 0;
        } else {
            top = viewNode.getTop();
        }
        int i3 = i2 + top;
        mns D = doz.D(viewNode, left, i3);
        for (int i4 = 0; i4 < viewNode.getChildCount(); i4++) {
            AssistStructure.ViewNode childAt = viewNode.getChildAt(i4);
            if (doz.C(childAt)) {
                D.D(a(childAt, left, i3));
            }
        }
        return (fos) D.m();
    }
}
