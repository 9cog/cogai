package defpackage;

import com.google.android.setupdesign.view.BottomScrollView;
/* compiled from: PG */
/* renamed from: krk  reason: default package */
/* loaded from: classes.dex */
public final class krk implements Runnable {
    final /* synthetic */ BottomScrollView a;

    public krk(BottomScrollView bottomScrollView) {
        this.a = bottomScrollView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a();
    }
}
