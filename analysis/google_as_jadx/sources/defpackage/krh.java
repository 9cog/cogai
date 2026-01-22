package defpackage;

import android.util.Log;
import android.widget.ScrollView;
import com.google.android.setupdesign.view.BottomScrollView;
/* compiled from: PG */
/* renamed from: krh  reason: default package */
/* loaded from: classes.dex */
public final class krh implements krl {
    public krh(ScrollView scrollView) {
        if (scrollView instanceof BottomScrollView) {
            BottomScrollView bottomScrollView = (BottomScrollView) scrollView;
        } else {
            Log.w("ScrollViewDelegate", "Cannot set non-BottomScrollView. Found=".concat(scrollView.toString()));
        }
    }
}
