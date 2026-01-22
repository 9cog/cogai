package defpackage;

import java.io.Closeable;
/* compiled from: PG */
/* renamed from: ots  reason: default package */
/* loaded from: classes.dex */
public final class ots implements Closeable {
    public final otp a;
    public final otn b;
    public final String c;
    public final int d;
    public final otg e;
    public final oth f;
    public final otu g;
    public final ots h;
    public final ots i;
    public final ots j;
    public final long k;
    public final long l;
    public final oyz m;

    public ots(otp otpVar, otn otnVar, String str, int i, otg otgVar, oth othVar, otu otuVar, ots otsVar, ots otsVar2, ots otsVar3, long j, long j2, oyz oyzVar) {
        this.a = otpVar;
        this.b = otnVar;
        this.c = str;
        this.d = i;
        this.e = otgVar;
        this.f = othVar;
        this.g = otuVar;
        this.h = otsVar;
        this.i = otsVar2;
        this.j = otsVar3;
        this.k = j;
        this.l = j2;
        this.m = oyzVar;
    }

    public static /* synthetic */ String a(ots otsVar, String str) {
        String b = otsVar.f.b(str);
        if (b == null) {
            return null;
        }
        return b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        otu otuVar = this.g;
        if (otuVar != null) {
            otuVar.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    public final String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.d + ", message=" + this.c + ", url=" + this.a.a + "}";
    }
}
