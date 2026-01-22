package defpackage;

import j$.util.Optional;
import java.util.function.Supplier;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cyf  reason: default package */
/* loaded from: classes.dex */
public final class cyf implements Supplier {
    final /* synthetic */ cyh a;

    public cyf(cyh cyhVar) {
        this.a = cyhVar;
    }

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        cul culVar = this.a.h;
        if (culVar == null) {
            ((lpe) ((lpe) cyh.a.h()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl$CallSessionUserEventListenerSupplier", "get", 489, "SessionManagerImpl.java")).s("SessionManagerImpl::CallSessionUserEventListenerSupplier: captionsSession is null - cannot provide a UserEventListener. ");
            return Optional.empty();
        }
        return culVar.m();
    }
}
