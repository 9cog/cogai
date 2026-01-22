package defpackage;
/* compiled from: PG */
/* renamed from: gjm  reason: default package */
/* loaded from: classes.dex */
public final class gjm {
    public static final mda a;
    public static final jni b;
    public static final boolean c;
    public static final boolean d;
    public final String e;
    public final int f;
    public final mda g;
    public final jni h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    static {
        mns createBuilder = mda.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mda mdaVar = (mda) createBuilder.b;
        mdaVar.b |= 1;
        mdaVar.c = "empty";
        a = (mda) createBuilder.m();
        b = jni.a;
        c = true;
        d = true;
    }

    public gjm() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gjm) {
            gjm gjmVar = (gjm) obj;
            if (this.e.equals(gjmVar.e) && this.f == gjmVar.f && this.g.equals(gjmVar.g) && this.h.equals(gjmVar.h) && this.i == gjmVar.i && this.j == gjmVar.j && this.k == gjmVar.k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = ((((((this.e.hashCode() ^ 1000003) * 1000003) ^ this.f) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
        int i3 = 1237;
        if (true != this.i) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i4 = ((hashCode * 1000003) ^ i) * 1000003;
        if (true != this.j) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i5 = (i4 ^ i2) * 1000003;
        if (true == this.k) {
            i3 = 1231;
        }
        return i5 ^ i3;
    }

    public final String toString() {
        jni jniVar = this.h;
        String valueOf = String.valueOf(this.g);
        String valueOf2 = String.valueOf(jniVar);
        return "SpeechPackConfig{superpacksManifestUrl=" + this.e + ", resourceVersion=" + this.f + ", downloadableLanguagePacksRaw=" + valueOf + ", downloadableTrainingPlansConfig=" + valueOf2 + ", useMddDownloadSystem=" + this.i + ", enableMddDownloadNotifications=" + this.j + ", speechRecognitionServiceSettingsEnabled=" + this.k + "}";
    }

    public gjm(String str, int i, mda mdaVar, jni jniVar, boolean z, boolean z2, boolean z3) {
        this.e = str;
        this.f = i;
        this.g = mdaVar;
        this.h = jniVar;
        this.i = z;
        this.j = z2;
        this.k = z3;
    }
}
