package defpackage;

import j$.util.Collection;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Consumer$CC;
import j$.util.function.Predicate$CC;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jvv  reason: default package */
/* loaded from: classes.dex */
public final class jvv {
    public static final lob a = lob.m("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceWrapper");
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final jvm c;
    private final Set d;

    public jvv(jvm jvmVar, Set set) {
        this.c = jvmVar;
        this.d = set;
    }

    public final void a() {
        Collection.EL.stream(this.d).filter(new Predicate() { // from class: jvo
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((jva) obj).a();
            }
        }).forEach(new Consumer() { // from class: jvp
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((jva) obj).b();
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
