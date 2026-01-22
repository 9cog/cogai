package defpackage;

import j$.util.Optional;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: PG */
/* renamed from: cev  reason: default package */
/* loaded from: classes.dex */
public final class cev implements ceh {
    public static final lph a = flc.a;
    public final cef b;
    public final InputStream c;
    public final crk d;
    public final cej e;
    public final Optional f;
    public cej g;
    public final boolean h;
    public final Optional i;
    public final mar k;
    public final ihp j = ihp.a(Void.class);
    public volatile boolean l = false;

    public cev(InputStream inputStream, cef cefVar, crk crkVar, mar marVar, boolean z, cej cejVar, Optional optional, Optional optional2) {
        this.c = inputStream;
        this.b = cefVar;
        this.d = crkVar;
        this.k = marVar;
        this.e = cejVar;
        this.f = optional;
        this.i = optional2;
        this.h = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.l) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/SoundRecognitionSessionImpl", "close", 176, "SoundRecognitionSessionImpl.java")).s("close(): Already closed sound recognition session");
            return;
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/SoundRecognitionSessionImpl", "close", 179, "SoundRecognitionSessionImpl.java")).s("close(): closing sound recognition session");
        this.l = true;
        try {
            cej cejVar = this.g;
            if (cejVar != null) {
                cejVar.close();
            }
            this.c.close();
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) a.f()).i(e)).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/SoundRecognitionSessionImpl", "close", (char) 188, "SoundRecognitionSessionImpl.java")).s("close(): failed to close sound recognition inputstream.");
        }
    }
}
