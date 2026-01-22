package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.j;
import androidx.lifecycle.g;
/* loaded from: classes.dex */
public class o extends Activity implements androidx.lifecycle.l, j.a {
    private final l0.g<Class<? extends a>, a> extraDataMap = new l0.g<>();
    private final androidx.lifecycle.m lifecycleRegistry = new androidx.lifecycle.m(this);

    /* loaded from: classes.dex */
    public static class a {
    }

    private static /* synthetic */ void getExtraDataMap$annotations() {
    }

    private static /* synthetic */ void getLifecycleRegistry$annotations() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0046, code lost:
        if (r4.equals("--list-dumpables") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x004f, code lost:
        if (r4.equals("--dump-dumpable") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0056, code lost:
        if (android.os.Build.VERSION.SDK_INT < 33) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0059, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean shouldSkipDump(String[] strArr) {
        boolean z9;
        if (strArr != null) {
            if (!(strArr.length == 0)) {
                z9 = false;
                if (!z9) {
                    String str = strArr[0];
                    switch (str.hashCode()) {
                        case -645125871:
                            return str.equals("--translation") && Build.VERSION.SDK_INT >= 31;
                        case 100470631:
                            break;
                        case 472614934:
                            break;
                        case 1159329357:
                            return str.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29;
                        case 1455016274:
                            return str.equals("--autofill") && Build.VERSION.SDK_INT >= 26;
                    }
                }
                return false;
            }
        }
        z9 = true;
        if (!z9) {
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        kotlin.jvm.internal.k.e(event, "event");
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.d(decorView, "window.decorView");
        if (androidx.core.view.j.d(decorView, event)) {
            return true;
        }
        return androidx.core.view.j.e(this, decorView, this, event);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent event) {
        kotlin.jvm.internal.k.e(event, "event");
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.d(decorView, "window.decorView");
        if (androidx.core.view.j.d(decorView, event)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(event);
    }

    public <T extends a> T getExtraData(Class<T> extraDataClass) {
        kotlin.jvm.internal.k.e(extraDataClass, "extraDataClass");
        return (T) this.extraDataMap.get(extraDataClass);
    }

    public androidx.lifecycle.g getLifecycle() {
        return this.lifecycleRegistry;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.lifecycle.x.f4654f.c(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.k.e(outState, "outState");
        this.lifecycleRegistry.m(g.b.CREATED);
        super.onSaveInstanceState(outState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void putExtraData(a extraData) {
        kotlin.jvm.internal.k.e(extraData, "extraData");
        this.extraDataMap.put(extraData.getClass(), extraData);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean shouldDumpInternalState(String[] strArr) {
        return !shouldSkipDump(strArr);
    }

    @Override // androidx.core.view.j.a
    public boolean superDispatchKeyEvent(KeyEvent event) {
        kotlin.jvm.internal.k.e(event, "event");
        return super.dispatchKeyEvent(event);
    }
}
