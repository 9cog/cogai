package defpackage;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gco  reason: default package */
/* loaded from: classes.dex */
public final class gco implements maa {
    final /* synthetic */ long a;
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ Bundle e;
    final /* synthetic */ fsi f;
    final /* synthetic */ egy g;
    final /* synthetic */ String h;
    final /* synthetic */ fsf i;
    final /* synthetic */ int j;
    final /* synthetic */ gcp k;

    public gco(gcp gcpVar, long j, int i, String str, String str2, Bundle bundle, fsi fsiVar, egy egyVar, String str3, fsf fsfVar, int i2) {
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = bundle;
        this.f = fsiVar;
        this.g = egyVar;
        this.h = str3;
        this.i = fsfVar;
        this.j = i2;
        this.k = gcpVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) gcp.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl$1", "onFailure", (char) 752, "ContentSuggestionsConnectorImpl.java")).s("Encountered exception waiting for ContentInfo update.");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r15 = (Void) obj;
        synchronized (this) {
            if (!this.k.g().c(this.a, this.b)) {
                return;
            }
            final Bitmap bitmap = this.k.g().b;
            if (bitmap == null) {
                ((lpe) ((lpe) gcp.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl$1", "onSuccess", 720, "ContentSuggestionsConnectorImpl.java")).t("No bitmap found for taskId = %d", this.b);
                return;
            }
            final long j = this.a;
            final int i = this.b;
            final String str = this.c;
            final String str2 = this.d;
            final Bundle bundle = this.e;
            final fsi fsiVar = this.f;
            final egy egyVar = this.g;
            final String str3 = this.h;
            final fsf fsfVar = this.i;
            final int i2 = this.j;
            dwy.g(new Runnable() { // from class: gcn
                @Override // java.lang.Runnable
                public final void run() {
                    RemoteException remoteException;
                    gcp gcpVar;
                    egy egyVar2;
                    Cfor ak;
                    int i3 = i;
                    String str4 = str;
                    Bitmap bitmap2 = bitmap;
                    long j2 = j;
                    String str5 = str2;
                    Bundle bundle2 = bundle;
                    String str6 = str3;
                    fsf fsfVar2 = fsfVar;
                    int i4 = i2;
                    gco gcoVar = gco.this;
                    synchronized (gcoVar.k) {
                        if (bitmap2.getConfig() != Bitmap.Config.ARGB_8888) {
                            bitmap2 = bitmap2.copy(Bitmap.Config.ARGB_8888, false);
                        }
                        gcoVar.k.g().a(bitmap2, j2);
                    }
                    egy egyVar3 = egyVar;
                    fsi fsiVar2 = fsiVar;
                    gcp gcpVar2 = gcoVar.k;
                    if (fsiVar2 != null) {
                        try {
                            ak = doz.ak(fsiVar2);
                        } catch (RemoteException e) {
                            remoteException = e;
                            gcpVar = gcpVar2;
                            egyVar2 = egyVar3;
                            egyVar2.b();
                            gcpVar.c.b(String.format("Overview.%s.RemoteException", "extractContents"));
                            ((lpe) ((lpe) ((lpe) gcp.a.h()).i(remoteException)).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentAsyncInternal", (char) 819, "ContentSuggestionsConnectorImpl.java")).s("OverviewService#binder#extractContentAsync: remote failure.");
                            return;
                        }
                    } else {
                        ak = null;
                    }
                    try {
                        egyVar2 = egyVar3;
                        try {
                            ((lpe) gcp.a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentAsyncInternal", 780, "ContentSuggestionsConnectorImpl.java")).u("-- Processing extractContents (initial) %d.", j2);
                            if (ak == null) {
                                try {
                                    gcpVar2.f(bundle2);
                                } catch (RemoteException e2) {
                                    remoteException = e2;
                                    gcpVar = gcpVar2;
                                    egyVar2.b();
                                    gcpVar.c.b(String.format("Overview.%s.RemoteException", "extractContents"));
                                    ((lpe) ((lpe) ((lpe) gcp.a.h()).i(remoteException)).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentAsyncInternal", (char) 819, "ContentSuggestionsConnectorImpl.java")).s("OverviewService#binder#extractContentAsync: remote failure.");
                                    return;
                                }
                            }
                            fon fonVar = new fon(doz.aj(fsfVar2));
                            if (fsfVar2.q == 2 && fsfVar2.b && fsfVar2.c != null) {
                                ((lpe) gcp.a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentAsyncInternal", 795, "ContentSuggestionsConnectorImpl.java")).s("-- Processing long-press.");
                                gcpVar = gcpVar2;
                                try {
                                    gcpVar.i.a(i3, str4, str5, doz.E(doz.Y(gcpVar2.e.b(new ComponentName(str4, str5), bitmap2, fonVar, str6, ((fte) gcpVar2.f.f()).c).a), i4));
                                } catch (RemoteException e3) {
                                    e = e3;
                                    remoteException = e;
                                    egyVar2.b();
                                    gcpVar.c.b(String.format("Overview.%s.RemoteException", "extractContents"));
                                    ((lpe) ((lpe) ((lpe) gcp.a.h()).i(remoteException)).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentAsyncInternal", (char) 819, "ContentSuggestionsConnectorImpl.java")).s("OverviewService#binder#extractContentAsync: remote failure.");
                                    return;
                                }
                            } else {
                                gcpVar = gcpVar2;
                            }
                            egyVar2.e();
                            gcpVar.c.b(String.format("Overview.%s.Succeeded", "extractContents"));
                        } catch (RemoteException e4) {
                            e = e4;
                            gcpVar = gcpVar2;
                        }
                    } catch (RemoteException e5) {
                        e = e5;
                        gcpVar = gcpVar2;
                        egyVar2 = egyVar3;
                    }
                }
            });
        }
    }
}
