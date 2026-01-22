package io.flutter.embedding.android;

import android.app.Activity;
import androidx.window.java.layout.WindowInfoTrackerCallbackAdapter;
import androidx.window.layout.WindowLayoutInfo;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class g0 {

    /* renamed from: a  reason: collision with root package name */
    final WindowInfoTrackerCallbackAdapter f9890a;

    public g0(WindowInfoTrackerCallbackAdapter windowInfoTrackerCallbackAdapter) {
        this.f9890a = windowInfoTrackerCallbackAdapter;
    }

    public void a(Activity activity, Executor executor, w0.a<WindowLayoutInfo> aVar) {
        this.f9890a.addWindowLayoutInfoListener(activity, executor, aVar);
    }

    public void b(w0.a<WindowLayoutInfo> aVar) {
        this.f9890a.removeWindowLayoutInfoListener(aVar);
    }
}
