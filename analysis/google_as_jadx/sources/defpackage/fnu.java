package defpackage;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;
import java.util.HashMap;
/* compiled from: PG */
/* renamed from: fnu  reason: default package */
/* loaded from: classes.dex */
final class fnu implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        byte[] createByteArray = parcel.createByteArray();
        if (createByteArray != null) {
            try {
                foy foyVar = (foy) mnz.parseFrom(foy.a, createByteArray);
                HashMap hashMap = new HashMap();
                if ((foyVar.b & 16) != 0) {
                    fpc fpcVar = foyVar.h;
                    if (fpcVar == null) {
                        fpcVar = fpc.a;
                    }
                    if (fpcVar.d) {
                        parcel.readMap(hashMap, Bitmap.class.getClassLoader());
                    }
                }
                HashMap hashMap2 = new HashMap();
                if ((foyVar.b & 16) != 0) {
                    fpc fpcVar2 = foyVar.h;
                    if (fpcVar2 == null) {
                        fpcVar2 = fpc.a;
                    }
                    if (fpcVar2.c) {
                        parcel.readMap(hashMap2, PendingIntent.class.getClassLoader());
                    }
                }
                return new fnv(foyVar, hashMap, hashMap2);
            } catch (mor e) {
                throw new ParcelFormatException("Invalid attempt to read Entities proto".concat(e.toString()));
            }
        }
        throw new ParcelFormatException("Invalid attempt to read Entities proto");
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new fnv[i];
    }
}
