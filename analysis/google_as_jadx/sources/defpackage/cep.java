package defpackage;

import j$.util.Optional;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: PG */
/* renamed from: cep  reason: default package */
/* loaded from: classes.dex */
public final class cep implements ceg {
    private static final lph a = flc.a;
    private final Optional b;
    private final cej c;
    private final Optional d;
    private final mar e;
    private final cji f;
    private volatile cev g;

    public cep(Optional optional, cej cejVar, Optional optional2, cji cjiVar, mar marVar) {
        this.b = optional;
        this.c = cejVar;
        this.d = optional2;
        this.f = cjiVar;
        this.e = marVar;
    }

    @Override // defpackage.ceg
    public final synchronized ceh a(InputStream inputStream, cef cefVar, crk crkVar) {
        if (this.g != null && !this.g.l) {
            throw new ceb();
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/SoundRecognitionRunnerImpl", "startRecognizer", 56, "SoundRecognitionRunnerImpl.java")).s("initializeRecognizer(): initializing");
        mar marVar = this.e;
        cji cjiVar = this.f;
        this.g = new cev(inputStream, cefVar, crkVar, marVar, cjiVar.P(), this.c, this.d, this.b);
        final cev cevVar = this.g;
        mgb.Q(lys.h(maf.q(cevVar.j.b(new lab() { // from class: cet
            @Override // defpackage.lab
            public final Object a() {
                cev cevVar2 = cev.this;
                return lys.h(lxz.h(cevVar2.d.e(), IOException.class, new lzc() { // from class: cer
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        lph lphVar = cev.a;
                        return mgb.H(new ceb("Failed to initialize Sound Recognition session", (IOException) obj, 2));
                    }
                }, cevVar2.k), new ces(cevVar2, 1), cevVar2.k);
            }
        })), new ces(cevVar, 0), cevVar.k), new ceu(cevVar), cevVar.k);
        return this.g;
    }
}
