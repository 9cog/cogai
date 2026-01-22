package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: ibk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ibk implements kza {
    private final /* synthetic */ int a;

    public /* synthetic */ ibk(int i) {
        this.a = i;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return dor.I(obj);
            case 1:
                iey.c("Failed to commit migration metadata to disk");
                new Exception("Migration to DownloadTransform failed.", (IOException) obj);
                return false;
            case 2:
                IOException iOException = (IOException) obj;
                return false;
            case 3:
                return dor.I(obj);
            case 4:
                IOException iOException2 = (IOException) obj;
                return false;
            case Barcode.PRODUCT /* 5 */:
                return dor.I(obj);
            case Barcode.SMS /* 6 */:
                iey.c("Failed to commit migration metadata to disk");
                new Exception("Migration to ChecksumOnly failed.", (IOException) obj);
                return false;
            case Barcode.TEXT /* 7 */:
                mns builder = ((hwa) obj).toBuilder();
                if (!builder.a.isMutable()) {
                    builder.b = builder.l();
                    return (hwa) builder.m();
                }
                throw new IllegalArgumentException("Default instance must be immutable.");
            default:
                return dor.I(obj);
        }
    }
}
