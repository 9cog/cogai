package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;
/* compiled from: PG */
/* renamed from: afw  reason: default package */
/* loaded from: classes.dex */
public final class afw extends Binder implements afx {
    final /* synthetic */ MultiInstanceInvalidationService a;

    public afw() {
        attachInterface(this, b);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = b;
        if (i > 0 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        Object obj = null;
        int i3 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                int readInt = parcel.readInt();
                String[] createStringArray = parcel.createStringArray();
                ogo.e(createStringArray, "tables");
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
                synchronized (multiInstanceInvalidationService.c) {
                    String str2 = (String) multiInstanceInvalidationService.b.get(Integer.valueOf(readInt));
                    if (str2 == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                    } else {
                        int beginBroadcast = multiInstanceInvalidationService.c.beginBroadcast();
                        while (i3 < beginBroadcast) {
                            Object broadcastCookie = multiInstanceInvalidationService.c.getBroadcastCookie(i3);
                            ogo.c(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) broadcastCookie;
                            int intValue = num.intValue();
                            String str3 = (String) multiInstanceInvalidationService.b.get(num);
                            if (readInt != intValue && ogo.i(str2, str3)) {
                                try {
                                    ((afv) multiInstanceInvalidationService.c.getBroadcastItem(i3)).a(createStringArray);
                                } catch (RemoteException e) {
                                    Log.w("ROOM", "Error invoking a remote callback", e);
                                }
                            }
                            i3++;
                        }
                        multiInstanceInvalidationService.c.finishBroadcast();
                    }
                }
            } else {
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i4 = afu.a;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(afu.b);
                    if (queryLocalInterface != null && (queryLocalInterface instanceof afv)) {
                        obj = (afv) queryLocalInterface;
                    } else {
                        obj = new aft(readStrongBinder);
                    }
                }
                int readInt2 = parcel.readInt();
                ogo.e(obj, "callback");
                MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.a;
                synchronized (multiInstanceInvalidationService2.c) {
                    multiInstanceInvalidationService2.c.unregister(obj);
                    String str4 = (String) multiInstanceInvalidationService2.b.remove(Integer.valueOf(readInt2));
                }
                parcel2.writeNoException();
            }
        } else {
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            int i5 = afu.a;
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface(afu.b);
                if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof afv)) {
                    obj = (afv) queryLocalInterface2;
                } else {
                    obj = new aft(readStrongBinder2);
                }
            }
            String readString = parcel.readString();
            ogo.e(obj, "callback");
            if (readString != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.a;
                synchronized (multiInstanceInvalidationService3.c) {
                    int i6 = multiInstanceInvalidationService3.a + 1;
                    multiInstanceInvalidationService3.a = i6;
                    RemoteCallbackList remoteCallbackList = multiInstanceInvalidationService3.c;
                    Integer valueOf = Integer.valueOf(i6);
                    if (remoteCallbackList.register(obj, valueOf)) {
                        multiInstanceInvalidationService3.b.put(valueOf, readString);
                        i3 = i6;
                    } else {
                        multiInstanceInvalidationService3.a--;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
        }
        return true;
    }

    public afw(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
        attachInterface(this, b);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
