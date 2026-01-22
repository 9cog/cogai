package defpackage;
/* compiled from: PG */
/* renamed from: gqv  reason: default package */
/* loaded from: classes.dex */
public final class gqv implements gqr {
    public static final lph a = fmf.a;
    public final iwp b;
    final hdy c;
    private final gpf d;
    private mar e;

    public gqv(gpf gpfVar, iwp iwpVar, hdy hdyVar) {
        this.d = gpfVar;
        this.b = iwpVar;
        this.c = hdyVar;
    }

    @Override // defpackage.gqr
    public final void a(mar marVar) {
        this.e = marVar;
        b();
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/tokenizer/impl/SentencePieceTokenizerModelManagerImpl", "setDownloadTriggeringByModelVersion", 57, "SentencePieceTokenizerModelManagerImpl.java")).s("[SentencePieceTokenizerModelManagerImpl]: initializeTcLibModelDownload: Setting listener for model versions change.");
        this.c.g(new hel() { // from class: gqs
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                gqv gqvVar = gqv.this;
                gnm gnmVar = (gnm) obj;
                gnm gnmVar2 = (gnm) obj2;
                if (((gnm) gqvVar.c.f()).M) {
                    int i = gnmVar2.O;
                    int i2 = gnmVar.O;
                    if (i != i2) {
                        ((lpe) ((lpe) gqv.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/tokenizer/impl/SentencePieceTokenizerModelManagerImpl", "setDownloadTriggeringByModelVersion", 67, "SentencePieceTokenizerModelManagerImpl.java")).x("[SentencePieceTokenizerModelManagerImpl]: setDownloadTriggeringByModelVersion: Model version number changed, triggering a sync of a new model. Previous model version: %s, new model version: %s.", i, i2);
                        gqvVar.b();
                    }
                } else if (gnmVar.M != gnmVar2.M) {
                    gqvVar.b.f(lgq.m("sentence_piece_tokenizer"), new oft() { // from class: gqt
                        @Override // defpackage.oft
                        public final Object a(Object obj3) {
                            Throwable th = (Throwable) obj3;
                            lph lphVar = gqv.a;
                            if (th != null) {
                                ((lpe) ((lpe) ((lpe) gqv.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/textclassifier/model/tokenizer/impl/SentencePieceTokenizerModelManagerImpl", "deleteModel", (char) 133, "SentencePieceTokenizerModelManagerImpl.java")).s("[SentencePieceTokenizerModelManagerImpl]: deleteModel(): Failed to release resource.");
                            }
                            return ocn.a;
                        }
                    });
                }
            }
        });
    }

    public final void b() {
        gnm gnmVar = (gnm) this.c.f();
        if (!gnmVar.M) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/tokenizer/impl/SentencePieceTokenizerModelManagerImpl", "downloadNewModel", 87, "SentencePieceTokenizerModelManagerImpl.java")).s("[SentencePieceTokenizerModelManagerImpl]: downloadNewModel: Downloading Sentence Piece Tokenizer model using Superpacks is disabled.");
            return;
        }
        this.b.c("sentence_piece_tokenizer");
        int i = gnmVar.O;
        String replace = ((gnm) this.c.f()).N.replace("%{VERSION}", String.valueOf(i));
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/tokenizer/impl/SentencePieceTokenizerModelManagerImpl", "downloadNewModel", 97, "SentencePieceTokenizerModelManagerImpl.java")).t("[SentencePieceTokenizerModelManagerImpl]: downloadNewModel: Start download of Sentence Piece Tokenizer model version: %s.", i);
        gpf gpfVar = this.d;
        imc j = imd.j();
        j.a = replace;
        j.b = "zip";
        mgb.Q(maf.q(gpfVar.a(i, "sentence_piece_tokenizer", j.a())), new gqu(), this.e);
    }
}
