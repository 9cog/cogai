package com.google.android.libraries.vision.visionkit.pipeline;

import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class PipelineException extends Exception {
    private static final String ROOT_CAUSE_DELIMITER = "#vk ";
    private final kgt statusCode;
    private final String statusMessage;
    private final khc visionkitStatus;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PipelineException(int i, String str) {
        super(r0 + ": " + str);
        String str2 = kgt.values()[i].r;
        this.statusCode = kgt.values()[i];
        this.statusMessage = str;
        this.visionkitStatus = null;
    }

    public List getComponentStatuses() {
        khc khcVar = this.visionkitStatus;
        if (khcVar != null) {
            return khcVar.d;
        }
        int i = lgq.d;
        return lmc.a;
    }

    public kzi getRootCauseMessage() {
        if (this.statusMessage.contains(ROOT_CAUSE_DELIMITER)) {
            return kzi.h((String) hgz.v(mjx.f(ROOT_CAUSE_DELIMITER).c(this.statusMessage)));
        }
        return kyi.a;
    }

    public kgt getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private PipelineException(khc khcVar) {
        super(r0 + ": " + r1);
        String str = kgt.values()[khcVar.b].r;
        String str2 = khcVar.c;
        this.statusCode = kgt.values()[khcVar.b];
        this.statusMessage = khcVar.c;
        this.visionkitStatus = khcVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    PipelineException(byte[] bArr) {
        this((khc) mnz.parseFrom(khc.a, bArr, mnl.a));
        mnl mnlVar = mnl.a;
        mpt mptVar = mpt.a;
    }
}
