package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
/* compiled from: PG */
/* renamed from: gdl  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gdl implements kza {
    private final /* synthetic */ int a;

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                TimeoutException timeoutException = (TimeoutException) obj;
                ((lpe) ((lpe) gdt.a.f()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "getBitmapFuture", 828, "ScreenProcessorManagerImpl.java")).s("Timed out waiting for Bitmap to be updated.");
                return null;
            }
            CancellationException cancellationException = (CancellationException) obj;
            lph lphVar = gdt.a;
            return null;
        }
        TimeoutException timeoutException2 = (TimeoutException) obj;
        ((lpe) ((lpe) gdt.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl", "getScreenContentFuture", 775, "ScreenProcessorManagerImpl.java")).s("Chips Timed out waiting for ScreenContent to be ready.");
        return eka.a;
    }
}
