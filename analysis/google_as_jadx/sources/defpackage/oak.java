package defpackage;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
/* compiled from: PG */
/* renamed from: oak  reason: default package */
/* loaded from: classes.dex */
public final class oak extends InputStream implements InputStreamRetargetInterface, nhu {
    public mpk a;
    public final mpr b;
    public ByteArrayInputStream c;

    public oak(mpk mpkVar, mpr mprVar) {
        this.a = mpkVar;
        this.b = mprVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        mpk mpkVar = this.a;
        if (mpkVar != null) {
            return mpkVar.getSerializedSize();
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        mpk mpkVar = this.a;
        if (mpkVar != null) {
            this.c = new ByteArrayInputStream(mpkVar.toByteArray());
            this.a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // j$.io.InputStreamRetargetInterface
    public final /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        mpk mpkVar = this.a;
        if (mpkVar != null) {
            int serializedSize = mpkVar.getSerializedSize();
            if (serializedSize == 0) {
                this.a = null;
                this.c = null;
                return -1;
            } else if (i2 >= serializedSize) {
                boolean z = mnh.e;
                mnf mnfVar = new mnf(bArr, i, serializedSize);
                this.a.writeTo(mnfVar);
                mnfVar.ag();
                this.a = null;
                this.c = null;
                return serializedSize;
            } else {
                this.c = new ByteArrayInputStream(this.a.toByteArray());
                this.a = null;
            }
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }
}
