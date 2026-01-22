package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: ous  reason: default package */
/* loaded from: classes.dex */
public final class ous extends RuntimeException {
    public final IOException a;
    public IOException b;

    public ous(IOException iOException) {
        super(iOException);
        this.a = iOException;
        this.b = iOException;
    }
}
