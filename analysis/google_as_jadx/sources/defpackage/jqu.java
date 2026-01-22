package defpackage;

import android.speech.ModelDownloadListener;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jqu  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jqu implements Consumer {
    public final /* synthetic */ int a;
    private final /* synthetic */ int b;

    public /* synthetic */ jqu(int i, int i2) {
        this.b = i2;
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i;
        if (this.b != 0) {
            ModelDownloadListener modelDownloadListener = (ModelDownloadListener) obj;
            switch (this.a - 1) {
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 3;
                    break;
                case 4:
                    i = 4;
                    break;
                case Barcode.PRODUCT /* 5 */:
                default:
                    i = 5;
                    break;
                case Barcode.SMS /* 6 */:
                    i = 6;
                    break;
                case Barcode.TEXT /* 7 */:
                    i = 7;
                    break;
                case 8:
                    i = 8;
                    break;
                case Barcode.WIFI /* 9 */:
                    i = 9;
                    break;
                case Barcode.GEO /* 10 */:
                    i = 10;
                    break;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    i = 11;
                    break;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    i = 12;
                    break;
            }
            modelDownloadListener.onError(i);
            return;
        }
        ((ModelDownloadListener) obj).onProgress(this.a);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.b != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
