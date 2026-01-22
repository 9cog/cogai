package defpackage;

import j$.util.DesugarArrays;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Locale;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: dgm  reason: default package */
/* loaded from: classes.dex */
public enum dgm {
    IOG_VOICE("en-us-x-iog", "en", true),
    IOB_VOICE("en-us-x-iob", "en", true),
    TPD_VOICE("en-us-x-tpd", "en", true),
    IOM_VOICE("en-us-x-iom", "en", true),
    IOL_VOICE("en-us-x-iol", "en", false),
    SFG_VOICE("en-us-x-sfg", "en", false),
    IOD_VOICE("en-us-x-iod", "en", false),
    IOF_VOICE("en-us-x-iof", "en", false),
    IOH_VOICE("en-us-x-ioh", "en", false),
    IOJ_VOICE("en-us-x-ioj", "en", false),
    IOP_VOICE("en-us-x-iop", "en", false),
    BEST_AVAILABLE_FOR_LOCALE("", "", false),
    CUSTOM_ENGINE_VOICE("", "", false);
    
    public static final lgq n;
    public final String o;
    public final boolean p;

    static {
        Stream filter = DesugarArrays.stream(values()).filter(new Predicate() { // from class: dgl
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
                return ((dgm) obj).p;
            }
        });
        int i = lgq.d;
        n = (lgq) filter.collect(led.a);
    }

    dgm(String str, String str2, boolean z) {
        this.o = str;
        Locale.forLanguageTag(str2);
        this.p = z;
    }
}
