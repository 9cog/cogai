package io.flutter.embedding.android;

import android.view.KeyEvent;
import e7.e;
import io.flutter.embedding.android.b0;
/* loaded from: classes.dex */
public class v implements b0.d {

    /* renamed from: a  reason: collision with root package name */
    private final e7.e f9944a;

    /* renamed from: b  reason: collision with root package name */
    private final b0.b f9945b = new b0.b();

    public v(e7.e eVar) {
        this.f9944a = eVar;
    }

    @Override // io.flutter.embedding.android.b0.d
    public void a(KeyEvent keyEvent, final b0.d.a aVar) {
        int action = keyEvent.getAction();
        if (action == 0 || action == 1) {
            this.f9944a.e(new e.b(keyEvent, this.f9945b.a(keyEvent.getUnicodeChar())), action != 0, new e.a() { // from class: io.flutter.embedding.android.u
                @Override // e7.e.a
                public final void a(boolean z9) {
                    b0.d.a.this.a(z9);
                }
            });
        } else {
            aVar.a(false);
        }
    }
}
