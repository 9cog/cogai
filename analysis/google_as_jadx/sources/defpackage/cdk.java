package defpackage;

import android.media.AudioFormat;
/* compiled from: PG */
/* renamed from: cdk  reason: default package */
/* loaded from: classes.dex */
public final class cdk {
    public final mmy a;
    private final AudioFormat b;

    public cdk() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cdk) {
            cdk cdkVar = (cdk) obj;
            if (this.a.equals(cdkVar.a) && this.b.equals(cdkVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        AudioFormat audioFormat = this.b;
        String obj = this.a.toString();
        String obj2 = audioFormat.toString();
        return "AudioData{audio=" + obj + ", format=" + obj2 + "}";
    }

    public cdk(mmy mmyVar, AudioFormat audioFormat) {
        this.a = mmyVar;
        if (audioFormat == null) {
            throw new NullPointerException("Null format");
        }
        this.b = audioFormat;
    }
}
