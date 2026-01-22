package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
/* compiled from: PG */
/* renamed from: mmh  reason: default package */
/* loaded from: classes.dex */
public abstract class mmh implements mpk {
    protected int memoizedHashCode = 0;

    public static void addAll(Iterable iterable, List list) {
        mop.b(iterable);
        if (iterable instanceof moy) {
            List a = ((moy) iterable).a();
            moy moyVar = (moy) list;
            int size = list.size();
            for (Object obj : a) {
                if (obj == null) {
                    String str = "Element at index " + (moyVar.size() - size) + " is null.";
                    int size2 = moyVar.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            break;
                        }
                        moyVar.remove(size2);
                    }
                    throw new NullPointerException(str);
                } else if (obj instanceof mmy) {
                    mmy mmyVar = (mmy) obj;
                    moyVar.b();
                } else if (obj instanceof byte[]) {
                    mmy.q((byte[]) obj);
                    moyVar.b();
                } else {
                    moyVar.add((String) obj);
                }
            }
        } else if (!(iterable instanceof mps)) {
            if (iterable instanceof Collection) {
                int size3 = ((Collection) iterable).size();
                if (list instanceof ArrayList) {
                    ((ArrayList) list).ensureCapacity(list.size() + size3);
                } else if (list instanceof mpu) {
                    ((mpu) list).e(list.size() + size3);
                }
            }
            int size4 = list.size();
            if ((iterable instanceof List) && (iterable instanceof RandomAccess)) {
                List list2 = (List) iterable;
                int size5 = list2.size();
                for (int i = 0; i < size5; i++) {
                    Object obj2 = list2.get(i);
                    if (obj2 == null) {
                        mmg.f(list, size4);
                    }
                    list.add(obj2);
                }
                return;
            }
            for (Object obj3 : iterable) {
                if (obj3 == null) {
                    mmg.f(list, size4);
                }
                list.add(obj3);
            }
        } else {
            list.addAll((Collection) iterable);
        }
    }

    private String getSerializingExceptionMessage(String str) {
        String name = getClass().getName();
        return "Serializing " + name + " to a " + str + " threw an IOException (should never happen).";
    }

    public int getSerializedSize(mpz mpzVar) {
        throw null;
    }

    public mqh newUninitializedMessageException() {
        return new mqh();
    }

    @Override // defpackage.mpk
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            mnh af = mnh.af(bArr);
            writeTo(af);
            af.ag();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e);
        }
    }

    @Override // defpackage.mpk
    public mmy toByteString() {
        try {
            int serializedSize = getSerializedSize();
            mmy mmyVar = mmy.b;
            byte[] bArr = new byte[serializedSize];
            mnh af = mnh.af(bArr);
            writeTo(af);
            return mic.y(af, bArr);
        } catch (IOException e) {
            throw new RuntimeException(this.getSerializingExceptionMessage("ByteString"), e);
        }
    }

    @Override // defpackage.mpk
    public void writeTo(OutputStream outputStream) {
        int serializedSize = getSerializedSize();
        boolean z = mnh.e;
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        mne mneVar = new mne(outputStream, serializedSize);
        writeTo(mneVar);
        if (mneVar.c > 0) {
            mneVar.i();
        }
    }
}
