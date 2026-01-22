package j$.util.stream;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.C0204w;
import j$.util.function.BiConsumer$CC;
import j$.util.function.Consumer$CC;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongFunction;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.function.ToLongFunction;
/* renamed from: j$.util.stream.c0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0080c0 implements Supplier, ObjIntConsumer, BiConsumer, ObjLongConsumer, LongBinaryOperator, ToLongFunction, IntFunction, LongFunction, Consumer {
    public final /* synthetic */ int a;

    public /* synthetic */ C0080c0(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        int i = this.a;
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.a) {
            case 2:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            case Barcode.SMS /* 6 */:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            default:
                return BiConsumer$CC.$default$andThen(this, biConsumer);
        }
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j) {
        return Long.valueOf(j);
    }

    @Override // java.util.function.LongBinaryOperator
    public long applyAsLong(long j, long j2) {
        switch (this.a) {
            case 4:
                return Math.min(j, j2);
            case Barcode.DRIVER_LICENSE /* 12 */:
                return Math.max(j, j2);
            default:
                return j + j2;
        }
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.a) {
            case 0:
                return new long[2];
            default:
                return new long[2];
        }
    }

    @Override // java.util.function.ObjLongConsumer
    public void accept(Object obj, long j) {
        switch (this.a) {
            case 3:
                ((C0204w) obj).accept(j);
                return;
            default:
                long[] jArr = (long[]) obj;
                jArr[0] = jArr[0] + 1;
                jArr[1] = jArr[1] + j;
                return;
        }
    }

    @Override // java.util.function.IntFunction
    public Object apply(int i) {
        switch (this.a) {
            case Barcode.TEXT /* 7 */:
                return new Long[i];
            case 8:
            case Barcode.WIFI /* 9 */:
            case Barcode.GEO /* 10 */:
            case Barcode.CALENDAR_EVENT /* 11 */:
            case Barcode.DRIVER_LICENSE /* 12 */:
            case Barcode.BOARDING_PASS /* 13 */:
            case 14:
            case 20:
            case 21:
            default:
                return new Double[i];
            case 15:
                return new Object[i];
            case 16:
                return new Object[i];
            case 17:
                return new Integer[i];
            case 18:
                return new Long[i];
            case 19:
                return new Double[i];
            case 22:
                return new Integer[i];
            case 23:
                return new Integer[i];
            case 24:
                return new Long[i];
            case 25:
                return new Long[i];
            case 26:
                return new Double[i];
        }
    }

    @Override // java.util.function.ToLongFunction
    public long applyAsLong(Object obj) {
        return ((Long) obj).longValue();
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.a) {
            case 14:
                return Consumer$CC.$default$andThen(this, consumer);
            case 20:
                return Consumer$CC.$default$andThen(this, consumer);
            default:
                return Consumer$CC.$default$andThen(this, consumer);
        }
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 2:
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                jArr[0] = jArr[0] + jArr2[0];
                jArr[1] = jArr[1] + jArr2[1];
                return;
            case Barcode.SMS /* 6 */:
                ((C0204w) obj).b((C0204w) obj2);
                return;
            default:
                long[] jArr3 = (long[]) obj;
                long[] jArr4 = (long[]) obj2;
                jArr3[0] = jArr3[0] + jArr4[0];
                jArr3[1] = jArr3[1] + jArr4[1];
                return;
        }
    }

    @Override // java.util.function.ObjIntConsumer
    public void accept(Object obj, int i) {
        long[] jArr = (long[]) obj;
        jArr[0] = jArr[0] + 1;
        jArr[1] = jArr[1] + i;
    }

    private final void accept$j$$util$stream$Node$$ExternalSyntheticLambda0(Object obj) {
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda0(Object obj) {
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfRef$$ExternalSyntheticLambda1(Object obj) {
    }
}
