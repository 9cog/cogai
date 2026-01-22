package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: gmd  reason: default package */
/* loaded from: classes.dex */
final class gmd extends gmr {
    public final String a;
    public final ncc b;
    private final long c;
    private final int d;

    public gmd(long j, int i, String str, ncc nccVar) {
        this.c = j;
        this.d = i;
        this.a = str;
        this.b = nccVar;
    }

    @Override // defpackage.gmr
    public final long a() {
        return this.c;
    }

    @Override // defpackage.gmr
    public final ncc b() {
        return this.b;
    }

    @Override // defpackage.gmr
    public final String c() {
        return this.a;
    }

    @Override // defpackage.gmr
    public final int d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gmr) {
            gmr gmrVar = (gmr) obj;
            if (this.c == gmrVar.a() && this.d == gmrVar.d() && this.a.equals(gmrVar.c()) && this.b.equals(gmrVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.c;
        return this.b.hashCode() ^ ((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.d) * 1000003) ^ this.a.hashCode()) * 1000003);
    }

    public final String toString() {
        String str;
        switch (this.d) {
            case 1:
                str = "INPUT_CONTEXT";
                break;
            case 2:
                str = "START_RECOGNITION";
                break;
            case 3:
                str = "END_RECOGNITION";
                break;
            case 4:
                str = "RESTART_RECOGNITION";
                break;
            case Barcode.PRODUCT /* 5 */:
                str = "SODA_PARTIAL_RESULT";
                break;
            case Barcode.SMS /* 6 */:
                str = "SODA_FINAL_RESULT";
                break;
            case Barcode.TEXT /* 7 */:
                str = "SODA_SPEECH_START";
                break;
            default:
                str = "SODA_SPEECH_END";
                break;
        }
        long j = this.c;
        String str2 = this.a;
        String obj = this.b.toString();
        return "LoggingEvent{timestampMs=" + j + ", eventType=" + str + ", textInWindow=" + str2 + ", snapshot=" + obj + "}";
    }
}
