package defpackage;

import android.os.RemoteException;
/* compiled from: PG */
/* renamed from: cng  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cng implements kza {
    public final /* synthetic */ cnq a;
    private final /* synthetic */ int b;

    public /* synthetic */ cng(cnq cnqVar, int i) {
        this.b = i;
        this.a = cnqVar;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        if (this.b != 0) {
            cky ckyVar = (cky) obj;
            return (lgy) this.a.h.get();
        }
        cky ckyVar2 = (cky) obj;
        try {
            ckyVar2.b.g(new cnp(this.a));
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) cnq.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl", "initialize", (char) 686, "RemoteLanguageManagerImpl.java")).s("initialize(): Remote error while initializing remote language manager.");
        }
        return ckyVar2;
    }
}
