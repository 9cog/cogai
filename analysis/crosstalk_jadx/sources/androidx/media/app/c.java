package androidx.media.app;

import android.app.PendingIntent;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.core.app.v;
import androidx.core.app.w;
/* loaded from: classes.dex */
public class c extends w.i {

    /* renamed from: f  reason: collision with root package name */
    MediaSessionCompat.Token f4684f;

    /* renamed from: g  reason: collision with root package name */
    CharSequence f4685g;

    /* renamed from: h  reason: collision with root package name */
    int f4686h;

    /* renamed from: i  reason: collision with root package name */
    PendingIntent f4687i;

    /* renamed from: e  reason: collision with root package name */
    int[] f4683e = null;

    /* renamed from: j  reason: collision with root package name */
    boolean f4688j = false;

    @Override // androidx.core.app.w.i
    public void b(v vVar) {
        a.d(vVar.a(), Build.VERSION.SDK_INT >= 34 ? a.b(b.a(a.a(), this.f4685g, this.f4686h, this.f4687i, Boolean.valueOf(this.f4688j)), this.f4683e, this.f4684f) : a.b(a.a(), this.f4683e, this.f4684f));
    }

    @Override // androidx.core.app.w.i
    public RemoteViews d(v vVar) {
        return null;
    }

    @Override // androidx.core.app.w.i
    public RemoteViews e(v vVar) {
        return null;
    }

    public c h(MediaSessionCompat.Token token) {
        this.f4684f = token;
        return this;
    }

    public c i(int... iArr) {
        this.f4683e = iArr;
        return this;
    }

    public c j(boolean z9) {
        return this;
    }
}
