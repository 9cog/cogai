package b3;

import android.app.Activity;
import android.content.Intent;
/* loaded from: classes.dex */
final class e0 extends g0 {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ Intent f5588e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ Activity f5589f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ int f5590g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0(Intent intent, Activity activity, int i10) {
        this.f5588e = intent;
        this.f5589f = activity;
        this.f5590g = i10;
    }

    @Override // b3.g0
    public final void a() {
        Intent intent = this.f5588e;
        if (intent != null) {
            this.f5589f.startActivityForResult(intent, this.f5590g);
        }
    }
}
