package defpackage;

import java.io.OutputStream;
/* compiled from: PG */
/* renamed from: mpk  reason: default package */
/* loaded from: classes.dex */
public interface mpk extends mpl {
    mpr getParserForType();

    int getSerializedSize();

    mpj newBuilderForType();

    mpj toBuilder();

    byte[] toByteArray();

    mmy toByteString();

    void writeTo(OutputStream outputStream);

    void writeTo(mnh mnhVar);
}
