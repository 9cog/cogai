package defpackage;

import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gpy  reason: default package */
/* loaded from: classes.dex */
public final class gpy implements ned {
    public static gps b(gpu gpuVar) {
        final gpx gpxVar = new gpx();
        Optional a = gpuVar.a(gpxVar);
        Objects.requireNonNull(gpxVar);
        a.ifPresent(new Consumer() { // from class: gpw
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                gpx.this.d((mrs) obj);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return gpxVar;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
