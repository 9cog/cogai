package defpackage;

import android.app.assist.AssistStructure;
/* compiled from: PG */
/* renamed from: fty  reason: default package */
/* loaded from: classes.dex */
final class fty implements ftz {
    public static final fty a = new fty();

    private fty() {
    }

    @Override // defpackage.ftz
    public final fos a(AssistStructure.ViewNode viewNode, int i, int i2) {
        int left = i + viewNode.getLeft();
        int top = i2 + viewNode.getTop();
        mns D = doz.D(viewNode, left, top);
        for (int i3 = 0; i3 < viewNode.getChildCount(); i3++) {
            AssistStructure.ViewNode childAt = viewNode.getChildAt(i3);
            if (doz.C(childAt)) {
                D.D(a(childAt, left, top));
            }
        }
        return (fos) D.m();
    }
}
