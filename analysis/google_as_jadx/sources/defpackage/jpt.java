package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jpt  reason: default package */
/* loaded from: classes.dex */
public final class jpt {
    public static final lob a = lob.m("com/google/android/libraries/speech/modelmanager/languagepack/DialogStarterGrpcImpl");
    public final Optional b;
    public final mar c;
    public final Optional d;
    public final jre e;

    public jpt(Optional optional, mar marVar, Optional optional2, jre jreVar) {
        this.b = optional;
        this.c = marVar;
        this.d = optional2;
        this.e = jreVar;
    }

    public static final void a(Optional optional, final int i) {
        optional.ifPresent(new Consumer() { // from class: jpr
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((bdy) obj).B(i);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
