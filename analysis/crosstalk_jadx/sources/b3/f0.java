package b3;

import android.content.Intent;
/* loaded from: classes.dex */
final class f0 extends g0 {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ Intent f5597e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ a3.f f5598f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(Intent intent, a3.f fVar, int i10) {
        this.f5597e = intent;
        this.f5598f = fVar;
    }

    @Override // b3.g0
    public final void a() {
        Intent intent = this.f5597e;
        if (intent != null) {
            this.f5598f.startActivityForResult(intent, 2);
        }
    }
}
