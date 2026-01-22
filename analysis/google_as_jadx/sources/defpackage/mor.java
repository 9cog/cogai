package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: mor  reason: default package */
/* loaded from: classes.dex */
public class mor extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;
    public boolean a;

    public mor(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.a = true;
    }

    public mor(String str) {
        super(str);
    }

    public mor(IOException iOException, byte[] bArr) {
        super("Unable to decode to byte array", iOException);
    }
}
