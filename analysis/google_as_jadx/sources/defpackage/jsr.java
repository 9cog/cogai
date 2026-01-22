package defpackage;

import android.content.Context;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jsr  reason: default package */
/* loaded from: classes.dex */
public final class jsr {
    public static final lob a = lob.m("com/google/android/libraries/speech/transcription/languages/VoiceLanguageHelper");
    public final Context b;
    public jsn c;
    private final maq d;

    public jsr(Context context, maq maqVar) {
        this.b = context;
        this.d = maqVar;
    }

    public final man a(final String str) {
        return kxc.d(b()).f(new lzc() { // from class: jsp
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Stream stream = Collection.EL.stream(((jsn) obj).b);
                final String str2 = str;
                Optional findFirst = stream.filter(new Predicate() { // from class: jso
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
                    public final boolean test(Object obj2) {
                        return ((jsm) obj2).c.equals(str2);
                    }
                }).findFirst();
                if (findFirst.isPresent()) {
                    return mgb.I(((jsm) findFirst.get()).b);
                }
                return mgb.I("Unknown");
            }
        }, this.d);
    }

    public final synchronized man b() {
        jsn jsnVar = this.c;
        if (jsnVar == null) {
            return this.d.b(kwy.e(new Callable() { // from class: jsq
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ((lnz) ((lnz) jsr.a.f()).j("com/google/android/libraries/speech/transcription/languages/VoiceLanguageHelper", "initializeLanguages", 66, "VoiceLanguageHelper.java")).s("#initializeLanguages");
                    mpr parserForType = jsn.a.getParserForType();
                    jsr jsrVar = jsr.this;
                    try {
                        try {
                            InputStream openRawResource = jsrVar.b.getResources().openRawResource(R.raw.languages_data_pb);
                            if (jxe.b() && openRawResource.available() > 1024) {
                                throw new IllegalStateException("parseFromRawRes can only parse small Protocol Buffers on the UI thread. This provides a best effort protection against dropping frames for parsing.");
                            }
                            Object e = parserForType.e(openRawResource);
                            lua.a(openRawResource);
                            jsrVar.c = (jsn) ((jsn) e).toBuilder().m();
                            return jsrVar.c;
                        } catch (IOException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (Throwable th) {
                        lua.a(null);
                        throw th;
                    }
                }
            }));
        }
        return mgb.I(jsnVar);
    }
}
