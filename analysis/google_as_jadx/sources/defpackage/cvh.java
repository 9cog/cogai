package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cvh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cvh implements Function {
    private final /* synthetic */ int a;

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        switch (this.a) {
            case 0:
                return Function$CC.$default$andThen(this, function);
            case 1:
                return Function$CC.$default$andThen(this, function);
            case 2:
                return Function$CC.$default$andThen(this, function);
            case 3:
                return Function$CC.$default$andThen(this, function);
            case 4:
                return Function$CC.$default$andThen(this, function);
            case Barcode.PRODUCT /* 5 */:
                return Function$CC.$default$andThen(this, function);
            case Barcode.SMS /* 6 */:
                return Function$CC.$default$andThen(this, function);
            default:
                return Function$CC.$default$andThen(this, function);
        }
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                lph lphVar = cvs.a;
                return Integer.valueOf(((clx) obj).h());
            case 1:
                lph lphVar2 = cvs.a;
                return Integer.valueOf(((clx) obj).g());
            case 2:
                return Integer.valueOf(((clx) obj).g());
            case 3:
                lph lphVar3 = cvs.a;
                ((clx) obj).r();
                return 0;
            case 4:
                return Boolean.valueOf(((clx) obj).q());
            case Barcode.PRODUCT /* 5 */:
                lph lphVar4 = cvs.a;
                return Integer.valueOf(((clx) obj).h());
            case Barcode.SMS /* 6 */:
                lph lphVar5 = cvs.a;
                ((clx) obj).r();
                return 0;
            default:
                return ((clx) obj).i();
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        switch (this.a) {
            case 0:
                return Function$CC.$default$compose(this, function);
            case 1:
                return Function$CC.$default$compose(this, function);
            case 2:
                return Function$CC.$default$compose(this, function);
            case 3:
                return Function$CC.$default$compose(this, function);
            case 4:
                return Function$CC.$default$compose(this, function);
            case Barcode.PRODUCT /* 5 */:
                return Function$CC.$default$compose(this, function);
            case Barcode.SMS /* 6 */:
                return Function$CC.$default$compose(this, function);
            default:
                return Function$CC.$default$compose(this, function);
        }
    }
}
