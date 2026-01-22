package com.google.android.gms.internal.play_billing;

import java.io.IOException;
/* loaded from: classes.dex */
public class q2 extends IOException {

    /* renamed from: e  reason: collision with root package name */
    private m3 f6899e;

    public q2(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f6899e = null;
    }

    public q2(String str) {
        super(str);
        this.f6899e = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static p2 a() {
        return new p2("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q2 b() {
        return new q2("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q2 c() {
        return new q2("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q2 d() {
        return new q2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q2 e() {
        return new q2("Failed to parse the message.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q2 g() {
        return new q2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final q2 f(m3 m3Var) {
        this.f6899e = m3Var;
        return this;
    }
}
