package defpackage;

import android.app.assist.AssistStructure;
import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: ftx  reason: default package */
/* loaded from: classes.dex */
final class ftx implements ftz {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flo.b;
    private static final lhz c = lhz.J("backdrop", "add_items_layout");
    private final AssistStructure d;

    public ftx(AssistStructure assistStructure) {
        this.d = assistStructure;
    }

    @Override // defpackage.ftz
    public final fos a(AssistStructure.ViewNode viewNode, int i, int i2) {
        int left = i + viewNode.getLeft();
        int top = i2 + viewNode.getTop();
        mns D = doz.D(viewNode, left, top);
        for (int i3 = 0; i3 < viewNode.getChildCount(); i3++) {
            AssistStructure.ViewNode childAt = viewNode.getChildAt(i3);
            if (doz.C(childAt)) {
                if (c.contains(childAt.getIdEntry())) {
                    mjc G = doz.G(this.d, new Predicate() { // from class: ftw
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
                            int i4 = ftx.a;
                            return doz.B((AssistStructure.ViewNode) obj, "editor_fragment_container");
                        }
                    });
                    if (G == null) {
                        ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/GoogleKeepViewParser", "isSingleNoteMode", 73, "GoogleKeepViewParser.java")).s("Couldn't find editor view for Google Keep.");
                    } else {
                        ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/GoogleKeepViewParser", "isSingleNoteMode", 77, "GoogleKeepViewParser.java")).t("Found editor view for Google Keep (%d children)", ((AssistStructure.ViewNode) G.b).getChildCount());
                    }
                    if (G != null && G.a && ((AssistStructure.ViewNode) G.b).getChildCount() > 0) {
                    }
                }
                D.D(a(childAt, left, top));
            }
        }
        return (fos) D.m();
    }
}
