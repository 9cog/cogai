package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jrd  reason: default package */
/* loaded from: classes.dex */
final class jrd implements maa {
    final /* synthetic */ Optional a;
    final /* synthetic */ jre b;

    public jrd(jre jreVar, Optional optional) {
        this.a = optional;
        this.b = jreVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lnz) ((lnz) jre.a.b().h(lpi.a, "ScheduleDownloadHelper")).j("com/google/android/libraries/speech/modelmanager/languagepack/ScheduleDownloadHelper$1", "onFailure", 125, "ScheduleDownloadHelper.java")).v("#onFailure: %s", th.getMessage());
        this.b.b.ifPresent(new jra(0));
        jre.b(this.a, 3);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        final bjs b = bjs.b(((bjt) obj).c);
        if (b == null) {
            b = bjs.ENQUEUE_STATUS_FAIL;
        }
        if (b == bjs.ENQUEUE_STATUS_SUCCESS) {
            jre jreVar = this.b;
            final Optional optional = this.a;
            jreVar.b.ifPresent(new Consumer() { // from class: jrb
                @Override // java.util.function.Consumer
                public final void accept(Object obj2) {
                    jrf jrfVar = (jrf) obj2;
                    jrfVar.f(bjs.this);
                    if (optional.isPresent()) {
                        return;
                    }
                    jrfVar.a();
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return;
        }
        jre jreVar2 = this.b;
        jreVar2.b.ifPresent(new Consumer() { // from class: jrc
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                jrf jrfVar = (jrf) obj2;
                jrfVar.f(bjs.this);
                jrfVar.a();
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        int ordinal = b.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        return;
                    }
                    this.a.ifPresent(new jra(2));
                    return;
                }
                jre.b(this.a, 13);
                return;
            }
            this.a.ifPresent(new jra(3));
            return;
        }
        jre.b(this.a, 3);
    }
}
