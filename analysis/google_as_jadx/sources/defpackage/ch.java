package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
/* compiled from: PG */
/* renamed from: ch  reason: default package */
/* loaded from: classes.dex */
public class ch extends Activity implements abc, vy {
    public final aaz f;

    public ch() {
        new qa((byte[]) null);
        this.f = new aaz(this);
    }

    @Override // defpackage.abc
    public final aaz J() {
        return this.f;
    }

    @Override // defpackage.vy
    public final boolean bi(KeyEvent keyEvent) {
        ogo.e(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ogo.e(keyEvent, "event");
        ogo.d(getWindow().getDecorView(), "window.decorView");
        int i = wt.a;
        return wl.k(this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        ogo.e(keyEvent, "event");
        ogo.d(getWindow().getDecorView(), "window.decorView");
        int i = wt.a;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = abq.a;
        wn.t(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        ogo.e(bundle, "outState");
        this.f.e(aay.CREATED);
        super.onSaveInstanceState(bundle);
    }
}
