package defpackage;

import java.util.zip.Adler32;
import java.util.zip.CRC32;
/* compiled from: PG */
/* renamed from: iqq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iqq implements lab {
    private final /* synthetic */ int a;

    @Override // defpackage.lab
    public final Object a() {
        if (this.a != 0) {
            return new Adler32();
        }
        return new CRC32();
    }
}
