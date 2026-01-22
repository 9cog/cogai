package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: ibc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ibc implements kza {
    private final /* synthetic */ int a;

    public /* synthetic */ ibc(int i) {
        this.a = i;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return dor.I(obj);
            case 1:
                mns builder = ((hvq) obj).toBuilder();
                if (!builder.a.isMutable()) {
                    builder.b = builder.l();
                    return (hvq) builder.m();
                }
                throw new IllegalArgumentException("Default instance must be immutable.");
            case 2:
                IOException iOException = (IOException) obj;
                return false;
            case 3:
                return ((hvq) obj).d;
            case 4:
                mns builder2 = ((hvq) obj).toBuilder();
                if (!builder2.b.isMutable()) {
                    builder2.o();
                }
                ((hvq) builder2.b).d = hvq.emptyProtobufList();
                return (hvq) builder2.m();
            case Barcode.PRODUCT /* 5 */:
                return dor.I(obj);
            case Barcode.SMS /* 6 */:
                return dor.I(obj);
            case Barcode.TEXT /* 7 */:
                IOException iOException2 = (IOException) obj;
                return false;
            case 8:
                IOException iOException3 = (IOException) obj;
                return false;
            case Barcode.WIFI /* 9 */:
                return dor.I(obj);
            default:
                IOException iOException4 = (IOException) obj;
                return false;
        }
    }
}
