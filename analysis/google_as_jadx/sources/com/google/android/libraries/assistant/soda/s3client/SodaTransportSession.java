package com.google.android.libraries.assistant.soda.s3client;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SodaTransportSession {
    private static final lob a = lob.m("com/google/android/libraries/assistant/soda/s3client/SodaTransportSession");
    private final SodaTransportFactory b;
    private hqs c;

    public SodaTransportSession(SodaTransportFactory sodaTransportFactory) {
        this.b = sodaTransportFactory;
    }

    public final void sendRequest(byte[] bArr) {
        if (this.c == null) {
            return;
        }
        try {
            mxp mxpVar = (mxp) mnz.parseFrom(mxp.a, bArr, mnl.a());
            this.c.b();
        } catch (Exception e) {
            ((lnz) ((lnz) ((lnz) a.h()).i(e)).j("com/google/android/libraries/assistant/soda/s3client/SodaTransportSession", "sendRequest", 92, "SodaTransportSession.java")).s("S3Request parsing failed.");
        }
    }

    public final boolean start(long j, byte[] bArr) {
        if (j != 0) {
            try {
                nah nahVar = (nah) mnz.parseFrom(nah.a, bArr, mnl.a());
                hqs a2 = this.b.a();
                this.c = a2;
                if (a2 == null) {
                    return false;
                }
                return a2.c();
            } catch (Exception e) {
                ((lnz) ((lnz) ((lnz) a.h()).i(e)).j("com/google/android/libraries/assistant/soda/s3client/SodaTransportSession", "start", 77, "SodaTransportSession.java")).s("SodaS3TransportConfig parsing failed.");
            }
        }
        return false;
    }

    public final void stop() {
        hqs hqsVar = this.c;
        if (hqsVar == null) {
            return;
        }
        hqsVar.a();
        this.c = null;
    }
}
