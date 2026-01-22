package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsx  reason: default package */
/* loaded from: classes.dex */
public final class fsx {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;

    public fsx() {
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putLong("startTimestampMs", this.a);
        bundle.putLong("endTimestampMs", this.b);
        bundle.putLong("ocrMs", this.c);
        bundle.putLong("ocrDetectionMs", this.d);
        bundle.putLong("entityExtractionMs", this.e);
        return bundle;
    }

    public fsx(Bundle bundle) {
        if (bundle.containsKey("startTimestampMs")) {
            this.a = bundle.getLong("startTimestampMs");
        }
        if (bundle.containsKey("endTimestampMs")) {
            this.b = bundle.getLong("endTimestampMs");
        }
        if (bundle.containsKey("ocrMs")) {
            this.c = bundle.getLong("ocrMs");
        }
        if (bundle.containsKey("ocrDetectionMs")) {
            this.d = bundle.getLong("ocrDetectionMs");
        }
        if (bundle.containsKey("entityExtractionMs")) {
            this.e = bundle.getLong("entityExtractionMs");
        }
    }
}
