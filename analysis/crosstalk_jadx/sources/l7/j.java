package l7;

import android.util.Log;
import x6.a;
/* loaded from: classes.dex */
public final class j implements x6.a, y6.a {

    /* renamed from: e  reason: collision with root package name */
    private i f11595e;

    @Override // y6.a
    public void onAttachedToActivity(y6.c cVar) {
        i iVar = this.f11595e;
        if (iVar == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            iVar.l(cVar.getActivity());
        }
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
        this.f11595e = new i(bVar.a());
        g.g(bVar.b(), this.f11595e);
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        i iVar = this.f11595e;
        if (iVar == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            iVar.l(null);
        }
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
        if (this.f11595e == null) {
            Log.wtf("UrlLauncherPlugin", "Already detached from the engine.");
            return;
        }
        g.g(bVar.b(), null);
        this.f11595e = null;
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(y6.c cVar) {
        onAttachedToActivity(cVar);
    }
}
