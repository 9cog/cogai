package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/* loaded from: classes.dex */
final class l0 extends a0 implements Serializable {

    /* renamed from: e  reason: collision with root package name */
    private final MessageDigest f6846e;

    /* renamed from: f  reason: collision with root package name */
    private final int f6847f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f6848g;

    /* renamed from: h  reason: collision with root package name */
    private final String f6849h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l0(String str, String str2) {
        MessageDigest b10 = b("SHA-256");
        this.f6846e = b10;
        this.f6847f = b10.getDigestLength();
        this.f6849h = "Hashing.sha256()";
        this.f6848g = c(b10);
    }

    private static MessageDigest b(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    private static boolean c(MessageDigest messageDigest) {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    public final String toString() {
        return this.f6849h;
    }

    @Override // com.google.android.gms.internal.play_billing.f0
    public final g0 zzb() {
        if (this.f6848g) {
            try {
                return new k0((MessageDigest) this.f6846e.clone(), this.f6847f, null);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new k0(b(this.f6846e.getAlgorithm()), this.f6847f, null);
    }
}
