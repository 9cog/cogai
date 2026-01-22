package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.AndroidRuntimeException;
import java.io.InputStream;
import java.nio.charset.Charset;
/* compiled from: PG */
/* renamed from: nmg  reason: default package */
/* loaded from: classes.dex */
public final class nmg {
    private static final nit a = new nmf(null, true);

    private nmg() {
    }

    public static niy a(Parcel parcel, nfs nfsVar) {
        int readInt = parcel.readInt();
        if (readInt == 0) {
            return new niy();
        }
        Object[] objArr = new Object[readInt + readInt];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < readInt; i3++) {
            int readInt2 = parcel.readInt();
            int i4 = i + 4;
            byte[] c = c(parcel, readInt2, i4);
            int i5 = i4 + readInt2;
            int i6 = i3 + i3;
            objArr[i6] = c;
            int readInt3 = parcel.readInt();
            i = i5 + 4;
            if (readInt3 == -1) {
                nkv nkvVar = (nkv) nfsVar.a(nlp.h);
                if (nkvVar.b) {
                    int dataPosition = parcel.dataPosition();
                    try {
                        Parcelable readParcelable = parcel.readParcelable(nmg.class.getClassLoader());
                        if (readParcelable != null) {
                            nit nitVar = a;
                            Charset charset = nhq.a;
                            objArr[i6 + 1] = new mam(nitVar, readParcelable);
                            i2 += parcel.dataPosition() - dataPosition;
                            int i7 = nkvVar.c;
                            if (i2 > 32768) {
                                throw new nkg(nkf.g.f("Inbound Parcelables too large according to policy (see InboundParcelablePolicy)"));
                            }
                        } else {
                            throw new nkg(nkf.j.f("Read null parcelable in metadata"));
                        }
                    } catch (AndroidRuntimeException e) {
                        throw new nkg(nkf.j.e(e).f("Failure reading parcelable in metadata"));
                    }
                } else {
                    throw new nkg(nkf.f.f("Parcelable metadata values not allowed"));
                }
            } else if (readInt3 >= 0) {
                byte[] c2 = c(parcel, readInt3, i);
                i += readInt3;
                objArr[i6 + 1] = c2;
            } else {
                throw new nkg(nkf.j.f("Unrecognized metadata sentinel"));
            }
        }
        Charset charset2 = nhq.a;
        return new niy(readInt, objArr);
    }

    public static void b(Parcel parcel, niy niyVar) {
        int i;
        int length;
        int read;
        if (niyVar != null) {
            Charset charset = nhq.a;
            i = niyVar.d;
        } else {
            i = 0;
        }
        if (i == 0) {
            parcel.writeInt(0);
            return;
        }
        Charset charset2 = nhq.a;
        Object[] objArr = new Object[niyVar.a()];
        for (int i2 = 0; i2 < niyVar.d; i2++) {
            int i3 = i2 + i2;
            objArr[i3] = niyVar.g(i2);
            int i4 = i3 + 1;
            Object c = niyVar.c(i2);
            if (!(c instanceof byte[])) {
                c = ((mam) c).c();
            }
            objArr[i4] = c;
        }
        parcel.writeInt(i);
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = i5 + i5;
            byte[] bArr = (byte[]) objArr[i6];
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
            Object obj = objArr[i6 + 1];
            if (obj instanceof byte[]) {
                byte[] bArr2 = (byte[]) obj;
                parcel.writeInt(bArr2.length);
                parcel.writeByteArray(bArr2);
            } else if (obj instanceof nmr) {
                parcel.writeInt(-1);
                ((nmr) obj).a(parcel);
            } else {
                byte[] b = nlv.b();
                try {
                    InputStream inputStream = (InputStream) obj;
                    int i7 = 0;
                    while (true) {
                        length = b.length;
                        if (i7 >= length || (read = inputStream.read(b, i7, length - i7)) == -1) {
                            break;
                        }
                        i7 += read;
                    }
                    if (i7 != length) {
                        parcel.writeInt(i7);
                        if (i7 > 0) {
                            parcel.writeByteArray(b, 0, i7);
                        }
                    } else {
                        throw new nkg(nkf.g.f("Metadata value too large"));
                    }
                } finally {
                    nlv.a(b);
                }
            }
        }
    }

    private static byte[] c(Parcel parcel, int i, int i2) {
        if (i2 + i <= 8192) {
            byte[] bArr = new byte[i];
            if (i > 0) {
                parcel.readByteArray(bArr);
            }
            return bArr;
        }
        throw new nkg(nkf.g.f("Metadata too large"));
    }
}
