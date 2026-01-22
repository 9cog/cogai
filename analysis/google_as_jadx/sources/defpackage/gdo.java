package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
/* compiled from: PG */
/* renamed from: gdo  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gdo implements lzc {
    private final /* synthetic */ int a;

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.a != 0) {
            CancellationException cancellationException = (CancellationException) obj;
            lph lphVar = gdt.a;
            return mgb.I(null);
        }
        TimeoutException timeoutException = (TimeoutException) obj;
        ((lpe) ((lpe) gdt.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "tryGetAllInputSources", 625, "ScreenProcessorManagerImpl.java")).s("tryGetAllInputSources timed out.");
        return mgb.I(null);
    }
}
