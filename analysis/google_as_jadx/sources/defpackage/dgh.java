package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dgh  reason: default package */
/* loaded from: classes.dex */
public final class dgh {
    public final String b;
    public final Locale c;
    public final dgm d;
    public final Optional e;
    public final String f;
    private final Optional h;
    private static final Locale g = Locale.US;
    static final dgm a = dgm.IOG_VOICE;

    public dgh() {
        throw null;
    }

    public static dgg a() {
        dgg dggVar = new dgg((byte[]) null);
        dggVar.c(g);
        dggVar.f(a);
        return dggVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dgh) {
            dgh dghVar = (dgh) obj;
            if (this.b.equals(dghVar.b) && this.c.equals(dghVar.c) && this.d.equals(dghVar.d) && this.e.equals(dghVar.e) && this.h.equals(dghVar.h) && this.f.equals(dghVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        return this.f.hashCode() ^ (((hashCode * 1000003) ^ this.h.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.h;
        Optional optional2 = this.e;
        dgm dgmVar = this.d;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(dgmVar);
        String valueOf3 = String.valueOf(optional2);
        String valueOf4 = String.valueOf(optional);
        return "TtsRequest{text=" + this.b + ", locale=" + valueOf + ", ttsVoice=" + valueOf2 + ", customEngineVoiceName=" + valueOf3 + ", targetVoiceSignature=" + valueOf4 + ", synthesizedAudioPath=" + this.f + "}";
    }

    public dgh(String str, Locale locale, dgm dgmVar, Optional optional, Optional optional2, String str2) {
        this.b = str;
        this.c = locale;
        this.d = dgmVar;
        this.e = optional;
        this.h = optional2;
        this.f = str2;
    }
}
