package defpackage;

import com.google.android.libraries.assistant.soda.Soda;
/* compiled from: PG */
/* renamed from: hpr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hpr implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ hpr(Object obj, Object obj2, int i) {
        this.c = i;
        this.a = obj;
        this.b = obj2;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            ((lnz) ((lnz) Soda.a.f()).j("com/google/android/libraries/assistant/soda/Soda", "updateSharedResourcesTimeout", 1243, "Soda.java")).u("TTL (%d seconds) reached - destroy SodaSharedResources", ((mnj) this.b).b);
            ((Soda) this.a).j(nav.STOP_TYPE_TIMEOUT);
            return;
        }
        ((lnz) ((lnz) Soda.a.f()).j("com/google/android/libraries/assistant/soda/Soda", "scheduleLiveTimeout", 1202, "Soda.java")).u("TTL (%d seconds) reached - run scheduled task", ((mnj) this.a).b);
        this.b.run();
    }
}
