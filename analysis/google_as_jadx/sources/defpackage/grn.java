package defpackage;

import android.content.Context;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLibImpl;
import j$.util.Optional;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: grn  reason: default package */
/* loaded from: classes.dex */
public final class grn implements gri {
    public static final lph a = fmf.a;
    public final grk b;
    public final gqf c;
    public final efw d;
    public final mar e;
    public Optional f = Optional.empty();
    private final Context g;

    public grn(Context context, grk grkVar, gqf gqfVar, efw efwVar, mar marVar) {
        this.g = context;
        this.b = grkVar;
        this.c = gqfVar;
        this.e = marVar;
        this.d = efwVar;
        c();
    }

    private final synchronized man b() {
        Optional of;
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/tclib/impl/TextClassifierLibProviderImpl", "getTextClassifierLibInitializationFuture", 142, "TextClassifierLibProviderImpl.java")).s("[TextClassifierLibProviderImpl]: getTextClassifierLibInitializationFuture: Beginning initialization of TcLib");
        of = Optional.of(TextClassifierLibImpl.n(this.g, this.b.a(), this.e));
        this.f = of;
        return lys.g(((TextClassifierLib) of.get()).f(), new kza() { // from class: grl
            @Override // defpackage.kza
            public final Object a(Object obj) {
                TextClassifierLib textClassifierLib = (TextClassifierLib) obj;
                lph lphVar = grn.a;
                return textClassifierLib;
            }
        }, this.e);
    }

    private final synchronized void c() {
        if (this.f.isPresent()) {
            this.c.a(this.f, this.b, this.d, this.e);
            return;
        }
        try {
            mgb.Q(b(), new grm(this), this.e);
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) a.h()).i(e)).j("com/google/android/apps/miphone/aiai/textclassifier/tclib/impl/TextClassifierLibProviderImpl", "initializeTcLibModelDownload", (char) 133, "TextClassifierLibProviderImpl.java")).s("[TextClassifierLibProviderImpl]: Failed to set get TextClassifierLib InitializationFuture.");
        }
    }

    @Override // defpackage.gri
    public final synchronized TextClassifierLib a() {
        if (this.f.isEmpty()) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/tclib/impl/TextClassifierLibProviderImpl", "textClassifierLib", 73, "TextClassifierLibProviderImpl.java")).s("[TextClassifierLibProviderImpl]: textClassifierLib: Beginning initialization of TcLib");
            Context context = this.g;
            grk grkVar = this.b;
            this.f = Optional.of((TextClassifierLib) TextClassifierLibImpl.n(context, grkVar.a(), this.e).d.get());
        }
        return (TextClassifierLib) this.f.get();
    }
}
