package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.n0;
import com.google.android.gms.internal.play_billing.o0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public abstract class o0<MessageType extends o0<MessageType, BuilderType>, BuilderType extends n0<MessageType, BuilderType>> implements m3 {
    protected int zza = 0;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public static void g(Iterable iterable, List list) {
        byte[] bArr = o2.f6865d;
        iterable.getClass();
        if (iterable instanceof u2) {
            List f10 = ((u2) iterable).f();
            u2 u2Var = (u2) list;
            int size = list.size();
            for (Object obj : f10) {
                if (obj == null) {
                    String str = "Element at index " + (u2Var.size() - size) + " is null.";
                    int size2 = u2Var.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            break;
                        }
                        u2Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                } else if (obj instanceof f1) {
                    u2Var.l((f1) obj);
                } else {
                    u2Var.add((String) obj);
                }
            }
        } else if (iterable instanceof t3) {
            list.addAll(iterable);
        } else {
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + iterable.size());
            }
            int size3 = list.size();
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    String str2 = "Element at index " + (list.size() - size3) + " is null.";
                    int size4 = list.size();
                    while (true) {
                        size4--;
                        if (size4 < size3) {
                            break;
                        }
                        list.remove(size4);
                    }
                    throw new NullPointerException(str2);
                }
                list.add(obj2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(x3 x3Var) {
        throw null;
    }

    public final byte[] h() {
        try {
            int f10 = f();
            byte[] bArr = new byte[f10];
            n1 y9 = n1.y(bArr, 0, f10);
            d(y9);
            y9.z();
            return bArr;
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException("Serializing " + name + " to a byte array threw an IOException (should never happen).", e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.m3
    public final f1 zzb() {
        try {
            int f10 = f();
            f1 f1Var = f1.f6798f;
            byte[] bArr = new byte[f10];
            n1 y9 = n1.y(bArr, 0, f10);
            d(y9);
            y9.z();
            return new b1(bArr);
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException("Serializing " + name + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }
}
