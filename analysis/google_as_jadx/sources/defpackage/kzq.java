package defpackage;

import java.security.SecureRandom;
/* compiled from: PG */
/* renamed from: kzq  reason: default package */
/* loaded from: classes.dex */
public final class kzq {
    public static final SecureRandom a;
    public static final ThreadLocal b;

    static {
        new kzo();
        a = a();
        new kzp();
        b = new kzn();
    }

    public static SecureRandom a() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }
}
