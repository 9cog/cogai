package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.IntConsumer$CC;
import java.util.function.IntConsumer;
/* compiled from: PG */
/* renamed from: bsy  reason: default package */
/* loaded from: classes.dex */
public final class bsy implements edl {
    @Override // defpackage.edl
    public final /* synthetic */ Object a(Object obj) {
        neo neoVar = (neo) obj;
        lph lphVar = bsx.a;
        final bsw bswVar = new bsw();
        bswVar.n((int) neoVar.o);
        bswVar.f((int) neoVar.g);
        bswVar.e((int) neoVar.e);
        bswVar.d = neoVar.f;
        bswVar.r |= 8;
        bswVar.m((int) neoVar.q);
        bswVar.f = neoVar.p;
        int i = bswVar.r;
        bswVar.r = i | 32;
        bswVar.g = neoVar.b;
        bswVar.r = i | 96;
        bswVar.h = neoVar.a;
        bswVar.r = i | 224;
        bswVar.d((float) neoVar.d);
        bswVar.c((int) neoVar.c);
        bswVar.g((int) neoVar.h);
        bswVar.h((int) neoVar.i);
        bswVar.l((int) neoVar.n);
        bswVar.k((int) neoVar.m);
        bswVar.i((int) neoVar.k);
        bswVar.p = (int) neoVar.j;
        bswVar.r |= 32768;
        bswVar.j((int) neoVar.l);
        if ((bswVar.r & 1024) != 0) {
            bsw.a(bswVar.k, 0, 10000, 1000, new IntConsumer() { // from class: bsv
                @Override // java.util.function.IntConsumer
                public final void accept(int i2) {
                    switch (r2) {
                        case 0:
                            bswVar.c(i2);
                            return;
                        case 1:
                            bswVar.g(i2);
                            return;
                        case 2:
                            bswVar.j(i2);
                            return;
                        case 3:
                            bswVar.h(i2);
                            return;
                        case 4:
                            bswVar.n(i2);
                            return;
                        case Barcode.PRODUCT /* 5 */:
                            bswVar.f(i2);
                            return;
                        case Barcode.SMS /* 6 */:
                            bswVar.e(i2);
                            return;
                        case Barcode.TEXT /* 7 */:
                            bswVar.m(i2);
                            return;
                        case 8:
                            bswVar.l(i2);
                            return;
                        case Barcode.WIFI /* 9 */:
                            bswVar.k(i2);
                            return;
                        default:
                            bswVar.i(i2);
                            return;
                    }
                }

                public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                    switch (r2) {
                        case 0:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        case 1:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        case 2:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        case 3:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        case 4:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        case Barcode.PRODUCT /* 5 */:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        case Barcode.SMS /* 6 */:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        case Barcode.TEXT /* 7 */:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        case 8:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        case Barcode.WIFI /* 9 */:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        default:
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                    }
                }
            });
            if ((bswVar.r & 2048) != 0) {
                bsw.a(bswVar.l, 0, 10000, 1000, new IntConsumer() { // from class: bsv
                    @Override // java.util.function.IntConsumer
                    public final void accept(int i2) {
                        switch (r2) {
                            case 0:
                                bswVar.c(i2);
                                return;
                            case 1:
                                bswVar.g(i2);
                                return;
                            case 2:
                                bswVar.j(i2);
                                return;
                            case 3:
                                bswVar.h(i2);
                                return;
                            case 4:
                                bswVar.n(i2);
                                return;
                            case Barcode.PRODUCT /* 5 */:
                                bswVar.f(i2);
                                return;
                            case Barcode.SMS /* 6 */:
                                bswVar.e(i2);
                                return;
                            case Barcode.TEXT /* 7 */:
                                bswVar.m(i2);
                                return;
                            case 8:
                                bswVar.l(i2);
                                return;
                            case Barcode.WIFI /* 9 */:
                                bswVar.k(i2);
                                return;
                            default:
                                bswVar.i(i2);
                                return;
                        }
                    }

                    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                        switch (r2) {
                            case 0:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                            case 1:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                            case 2:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                            case 3:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                            case 4:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                            case Barcode.PRODUCT /* 5 */:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                            case Barcode.SMS /* 6 */:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                            case Barcode.TEXT /* 7 */:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                            case 8:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                            case Barcode.WIFI /* 9 */:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                            default:
                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                        }
                    }
                });
                if ((bswVar.r & 1) != 0) {
                    bsw.a(bswVar.a, 0, 1000, 10, new IntConsumer() { // from class: bsv
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i2) {
                            switch (r2) {
                                case 0:
                                    bswVar.c(i2);
                                    return;
                                case 1:
                                    bswVar.g(i2);
                                    return;
                                case 2:
                                    bswVar.j(i2);
                                    return;
                                case 3:
                                    bswVar.h(i2);
                                    return;
                                case 4:
                                    bswVar.n(i2);
                                    return;
                                case Barcode.PRODUCT /* 5 */:
                                    bswVar.f(i2);
                                    return;
                                case Barcode.SMS /* 6 */:
                                    bswVar.e(i2);
                                    return;
                                case Barcode.TEXT /* 7 */:
                                    bswVar.m(i2);
                                    return;
                                case 8:
                                    bswVar.l(i2);
                                    return;
                                case Barcode.WIFI /* 9 */:
                                    bswVar.k(i2);
                                    return;
                                default:
                                    bswVar.i(i2);
                                    return;
                            }
                        }

                        public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                            switch (r2) {
                                case 0:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                case 1:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                case 2:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                case 3:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                case 4:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                case Barcode.PRODUCT /* 5 */:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                case Barcode.SMS /* 6 */:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                case Barcode.TEXT /* 7 */:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                case 8:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                case Barcode.WIFI /* 9 */:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                default:
                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                            }
                        }
                    });
                    if ((bswVar.r & 2) != 0) {
                        bsw.a(bswVar.b, 0, 50, 5, new IntConsumer() { // from class: bsv
                            @Override // java.util.function.IntConsumer
                            public final void accept(int i2) {
                                switch (r2) {
                                    case 0:
                                        bswVar.c(i2);
                                        return;
                                    case 1:
                                        bswVar.g(i2);
                                        return;
                                    case 2:
                                        bswVar.j(i2);
                                        return;
                                    case 3:
                                        bswVar.h(i2);
                                        return;
                                    case 4:
                                        bswVar.n(i2);
                                        return;
                                    case Barcode.PRODUCT /* 5 */:
                                        bswVar.f(i2);
                                        return;
                                    case Barcode.SMS /* 6 */:
                                        bswVar.e(i2);
                                        return;
                                    case Barcode.TEXT /* 7 */:
                                        bswVar.m(i2);
                                        return;
                                    case 8:
                                        bswVar.l(i2);
                                        return;
                                    case Barcode.WIFI /* 9 */:
                                        bswVar.k(i2);
                                        return;
                                    default:
                                        bswVar.i(i2);
                                        return;
                                }
                            }

                            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                                switch (r2) {
                                    case 0:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    case 1:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    case 2:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    case 3:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    case 4:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    case Barcode.PRODUCT /* 5 */:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    case Barcode.SMS /* 6 */:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    case Barcode.TEXT /* 7 */:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    case 8:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    case Barcode.WIFI /* 9 */:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    default:
                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                }
                            }
                        });
                        if ((bswVar.r & 4) != 0) {
                            bsw.a(bswVar.c, 10, 1000, 150, new IntConsumer() { // from class: bsv
                                @Override // java.util.function.IntConsumer
                                public final void accept(int i2) {
                                    switch (r2) {
                                        case 0:
                                            bswVar.c(i2);
                                            return;
                                        case 1:
                                            bswVar.g(i2);
                                            return;
                                        case 2:
                                            bswVar.j(i2);
                                            return;
                                        case 3:
                                            bswVar.h(i2);
                                            return;
                                        case 4:
                                            bswVar.n(i2);
                                            return;
                                        case Barcode.PRODUCT /* 5 */:
                                            bswVar.f(i2);
                                            return;
                                        case Barcode.SMS /* 6 */:
                                            bswVar.e(i2);
                                            return;
                                        case Barcode.TEXT /* 7 */:
                                            bswVar.m(i2);
                                            return;
                                        case 8:
                                            bswVar.l(i2);
                                            return;
                                        case Barcode.WIFI /* 9 */:
                                            bswVar.k(i2);
                                            return;
                                        default:
                                            bswVar.i(i2);
                                            return;
                                    }
                                }

                                public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                                    switch (r2) {
                                        case 0:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        case 1:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        case 2:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        case 3:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        case 4:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        case Barcode.PRODUCT /* 5 */:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        case Barcode.SMS /* 6 */:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        case Barcode.TEXT /* 7 */:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        case 8:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        case Barcode.WIFI /* 9 */:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        default:
                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                    }
                                }
                            });
                            if ((bswVar.r & 16) != 0) {
                                bsw.a(bswVar.e, 10, 1000, 100, new IntConsumer() { // from class: bsv
                                    @Override // java.util.function.IntConsumer
                                    public final void accept(int i2) {
                                        switch (r2) {
                                            case 0:
                                                bswVar.c(i2);
                                                return;
                                            case 1:
                                                bswVar.g(i2);
                                                return;
                                            case 2:
                                                bswVar.j(i2);
                                                return;
                                            case 3:
                                                bswVar.h(i2);
                                                return;
                                            case 4:
                                                bswVar.n(i2);
                                                return;
                                            case Barcode.PRODUCT /* 5 */:
                                                bswVar.f(i2);
                                                return;
                                            case Barcode.SMS /* 6 */:
                                                bswVar.e(i2);
                                                return;
                                            case Barcode.TEXT /* 7 */:
                                                bswVar.m(i2);
                                                return;
                                            case 8:
                                                bswVar.l(i2);
                                                return;
                                            case Barcode.WIFI /* 9 */:
                                                bswVar.k(i2);
                                                return;
                                            default:
                                                bswVar.i(i2);
                                                return;
                                        }
                                    }

                                    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                                        switch (r2) {
                                            case 0:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            case 1:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            case 2:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            case 3:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            case 4:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            case Barcode.PRODUCT /* 5 */:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            case Barcode.SMS /* 6 */:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            case Barcode.TEXT /* 7 */:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            case 8:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            case Barcode.WIFI /* 9 */:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            default:
                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                        }
                                    }
                                });
                                if ((bswVar.r & 4096) != 0) {
                                    bsw.a(bswVar.m, 1, 100, 7, new IntConsumer() { // from class: bsv
                                        @Override // java.util.function.IntConsumer
                                        public final void accept(int i2) {
                                            switch (r2) {
                                                case 0:
                                                    bswVar.c(i2);
                                                    return;
                                                case 1:
                                                    bswVar.g(i2);
                                                    return;
                                                case 2:
                                                    bswVar.j(i2);
                                                    return;
                                                case 3:
                                                    bswVar.h(i2);
                                                    return;
                                                case 4:
                                                    bswVar.n(i2);
                                                    return;
                                                case Barcode.PRODUCT /* 5 */:
                                                    bswVar.f(i2);
                                                    return;
                                                case Barcode.SMS /* 6 */:
                                                    bswVar.e(i2);
                                                    return;
                                                case Barcode.TEXT /* 7 */:
                                                    bswVar.m(i2);
                                                    return;
                                                case 8:
                                                    bswVar.l(i2);
                                                    return;
                                                case Barcode.WIFI /* 9 */:
                                                    bswVar.k(i2);
                                                    return;
                                                default:
                                                    bswVar.i(i2);
                                                    return;
                                            }
                                        }

                                        public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                                            switch (r2) {
                                                case 0:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                case 1:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                case 2:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                case 3:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                case 4:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                case Barcode.PRODUCT /* 5 */:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                case Barcode.SMS /* 6 */:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                case Barcode.TEXT /* 7 */:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                case 8:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                case Barcode.WIFI /* 9 */:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                default:
                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                            }
                                        }
                                    });
                                    if ((bswVar.r & 8192) != 0) {
                                        bsw.a(bswVar.n, 300, 10000, 1000, new IntConsumer() { // from class: bsv
                                            @Override // java.util.function.IntConsumer
                                            public final void accept(int i2) {
                                                switch (r2) {
                                                    case 0:
                                                        bswVar.c(i2);
                                                        return;
                                                    case 1:
                                                        bswVar.g(i2);
                                                        return;
                                                    case 2:
                                                        bswVar.j(i2);
                                                        return;
                                                    case 3:
                                                        bswVar.h(i2);
                                                        return;
                                                    case 4:
                                                        bswVar.n(i2);
                                                        return;
                                                    case Barcode.PRODUCT /* 5 */:
                                                        bswVar.f(i2);
                                                        return;
                                                    case Barcode.SMS /* 6 */:
                                                        bswVar.e(i2);
                                                        return;
                                                    case Barcode.TEXT /* 7 */:
                                                        bswVar.m(i2);
                                                        return;
                                                    case 8:
                                                        bswVar.l(i2);
                                                        return;
                                                    case Barcode.WIFI /* 9 */:
                                                        bswVar.k(i2);
                                                        return;
                                                    default:
                                                        bswVar.i(i2);
                                                        return;
                                                }
                                            }

                                            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                                                switch (r2) {
                                                    case 0:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    case 1:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    case 2:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    case 3:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    case 4:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    case Barcode.PRODUCT /* 5 */:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    case Barcode.SMS /* 6 */:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    case Barcode.TEXT /* 7 */:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    case 8:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    case Barcode.WIFI /* 9 */:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    default:
                                                        return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                }
                                            }
                                        });
                                        if ((bswVar.r & 16384) != 0) {
                                            bsw.a(bswVar.o, 300, 30000, 4000, new IntConsumer() { // from class: bsv
                                                @Override // java.util.function.IntConsumer
                                                public final void accept(int i2) {
                                                    switch (r2) {
                                                        case 0:
                                                            bswVar.c(i2);
                                                            return;
                                                        case 1:
                                                            bswVar.g(i2);
                                                            return;
                                                        case 2:
                                                            bswVar.j(i2);
                                                            return;
                                                        case 3:
                                                            bswVar.h(i2);
                                                            return;
                                                        case 4:
                                                            bswVar.n(i2);
                                                            return;
                                                        case Barcode.PRODUCT /* 5 */:
                                                            bswVar.f(i2);
                                                            return;
                                                        case Barcode.SMS /* 6 */:
                                                            bswVar.e(i2);
                                                            return;
                                                        case Barcode.TEXT /* 7 */:
                                                            bswVar.m(i2);
                                                            return;
                                                        case 8:
                                                            bswVar.l(i2);
                                                            return;
                                                        case Barcode.WIFI /* 9 */:
                                                            bswVar.k(i2);
                                                            return;
                                                        default:
                                                            bswVar.i(i2);
                                                            return;
                                                    }
                                                }

                                                public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                                                    switch (r2) {
                                                        case 0:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        case 1:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        case 2:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        case 3:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        case 4:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        case Barcode.PRODUCT /* 5 */:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        case Barcode.SMS /* 6 */:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        case Barcode.TEXT /* 7 */:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        case 8:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        case Barcode.WIFI /* 9 */:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        default:
                                                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                    }
                                                }
                                            });
                                            if ((bswVar.r & 512) != 0) {
                                                bsw.a(bswVar.j, 0, 300000, 120000, new IntConsumer() { // from class: bsv
                                                    @Override // java.util.function.IntConsumer
                                                    public final void accept(int i2) {
                                                        switch (r2) {
                                                            case 0:
                                                                bswVar.c(i2);
                                                                return;
                                                            case 1:
                                                                bswVar.g(i2);
                                                                return;
                                                            case 2:
                                                                bswVar.j(i2);
                                                                return;
                                                            case 3:
                                                                bswVar.h(i2);
                                                                return;
                                                            case 4:
                                                                bswVar.n(i2);
                                                                return;
                                                            case Barcode.PRODUCT /* 5 */:
                                                                bswVar.f(i2);
                                                                return;
                                                            case Barcode.SMS /* 6 */:
                                                                bswVar.e(i2);
                                                                return;
                                                            case Barcode.TEXT /* 7 */:
                                                                bswVar.m(i2);
                                                                return;
                                                            case 8:
                                                                bswVar.l(i2);
                                                                return;
                                                            case Barcode.WIFI /* 9 */:
                                                                bswVar.k(i2);
                                                                return;
                                                            default:
                                                                bswVar.i(i2);
                                                                return;
                                                        }
                                                    }

                                                    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                                                        switch (r2) {
                                                            case 0:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            case 1:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            case 2:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            case 3:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            case 4:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            case Barcode.PRODUCT /* 5 */:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            case Barcode.SMS /* 6 */:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            case Barcode.TEXT /* 7 */:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            case 8:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            case Barcode.WIFI /* 9 */:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            default:
                                                                return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                        }
                                                    }
                                                });
                                                if (bswVar.b() < 0.0f || bswVar.b() > 10.0f) {
                                                    ((lpe) ((lpe) bsx.a.h()).j("com/google/android/apps/miphone/aiai/attention/config/AttentionConfig$Builder", "build", 249, "AttentionConfig.java")).L("Bad value (%s); must be in [%s, %s]; applying default (%s).", Float.valueOf(bswVar.b()), Float.valueOf(0.0f), Float.valueOf(10.0f), Float.valueOf(0.2f));
                                                    bswVar.d(0.2f);
                                                }
                                                if ((bswVar.r & 65536) != 0) {
                                                    bsw.a(bswVar.q, 0, 180, 15, new IntConsumer() { // from class: bsv
                                                        @Override // java.util.function.IntConsumer
                                                        public final void accept(int i2) {
                                                            switch (r2) {
                                                                case 0:
                                                                    bswVar.c(i2);
                                                                    return;
                                                                case 1:
                                                                    bswVar.g(i2);
                                                                    return;
                                                                case 2:
                                                                    bswVar.j(i2);
                                                                    return;
                                                                case 3:
                                                                    bswVar.h(i2);
                                                                    return;
                                                                case 4:
                                                                    bswVar.n(i2);
                                                                    return;
                                                                case Barcode.PRODUCT /* 5 */:
                                                                    bswVar.f(i2);
                                                                    return;
                                                                case Barcode.SMS /* 6 */:
                                                                    bswVar.e(i2);
                                                                    return;
                                                                case Barcode.TEXT /* 7 */:
                                                                    bswVar.m(i2);
                                                                    return;
                                                                case 8:
                                                                    bswVar.l(i2);
                                                                    return;
                                                                case Barcode.WIFI /* 9 */:
                                                                    bswVar.k(i2);
                                                                    return;
                                                                default:
                                                                    bswVar.i(i2);
                                                                    return;
                                                            }
                                                        }

                                                        public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                                                            switch (r2) {
                                                                case 0:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                                case 1:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                                case 2:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                                case 3:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                                case 4:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                                case Barcode.PRODUCT /* 5 */:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                                case Barcode.SMS /* 6 */:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                                case Barcode.TEXT /* 7 */:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                                case 8:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                                case Barcode.WIFI /* 9 */:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                                default:
                                                                    return IntConsumer$CC.$default$andThen(this, intConsumer);
                                                            }
                                                        }
                                                    });
                                                    if (bswVar.r != 131071) {
                                                        StringBuilder sb = new StringBuilder();
                                                        if ((1 & bswVar.r) == 0) {
                                                            sb.append(" numFrames");
                                                        }
                                                        if ((2 & bswVar.r) == 0) {
                                                            sb.append(" facePoseNumFrames");
                                                        }
                                                        if ((bswVar.r & 4) == 0) {
                                                            sb.append(" captureIntervalMillis");
                                                        }
                                                        if ((bswVar.r & 8) == 0) {
                                                            sb.append(" attentionEnabled");
                                                        }
                                                        if ((bswVar.r & 16) == 0) {
                                                            sb.append(" sensorsOnlyBudgetMillis");
                                                        }
                                                        if ((bswVar.r & 32) == 0) {
                                                            sb.append(" proximitySensorEnabled");
                                                        }
                                                        if ((bswVar.r & 64) == 0) {
                                                            sb.append(" accelSensorEnabled");
                                                        }
                                                        if ((bswVar.r & 128) == 0) {
                                                            sb.append(" accelSensorCollectionEnabled");
                                                        }
                                                        if ((bswVar.r & 256) == 0) {
                                                            sb.append(" accelSensorThresholdMss");
                                                        }
                                                        if ((bswVar.r & 512) == 0) {
                                                            sb.append(" accelSensorMaxExtensionMillis");
                                                        }
                                                        if ((bswVar.r & 1024) == 0) {
                                                            sb.append(" marginHorizontalPx");
                                                        }
                                                        if ((bswVar.r & 2048) == 0) {
                                                            sb.append(" marginVerticalPx");
                                                        }
                                                        if ((bswVar.r & 4096) == 0) {
                                                            sb.append(" minNumberOfFramesRequiredForSingleCheck");
                                                        }
                                                        if ((bswVar.r & 8192) == 0) {
                                                            sb.append(" minDelayBetweenRequestsMillis");
                                                        }
                                                        if ((bswVar.r & 16384) == 0) {
                                                            sb.append(" maxRequestDurationMillis");
                                                        }
                                                        if ((bswVar.r & 32768) == 0) {
                                                            sb.append(" maxFacePoseRequestDurationMillis");
                                                        }
                                                        if ((bswVar.r & 65536) == 0) {
                                                            sb.append(" maxYawAllowedDegrees");
                                                        }
                                                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                                    }
                                                    return new bsx(bswVar.a, bswVar.b, bswVar.c, bswVar.d, bswVar.e, bswVar.f, bswVar.g, bswVar.h, bswVar.i, bswVar.j, bswVar.k, bswVar.l, bswVar.m, bswVar.n, bswVar.o, bswVar.p, bswVar.q);
                                                }
                                                throw new IllegalStateException("Property \"maxYawAllowedDegrees\" has not been set");
                                            }
                                            throw new IllegalStateException("Property \"accelSensorMaxExtensionMillis\" has not been set");
                                        }
                                        throw new IllegalStateException("Property \"maxRequestDurationMillis\" has not been set");
                                    }
                                    throw new IllegalStateException("Property \"minDelayBetweenRequestsMillis\" has not been set");
                                }
                                throw new IllegalStateException("Property \"minNumberOfFramesRequiredForSingleCheck\" has not been set");
                            }
                            throw new IllegalStateException("Property \"sensorsOnlyBudgetMillis\" has not been set");
                        }
                        throw new IllegalStateException("Property \"captureIntervalMillis\" has not been set");
                    }
                    throw new IllegalStateException("Property \"facePoseNumFrames\" has not been set");
                }
                throw new IllegalStateException("Property \"numFrames\" has not been set");
            }
            throw new IllegalStateException("Property \"marginVerticalPx\" has not been set");
        }
        throw new IllegalStateException("Property \"marginHorizontalPx\" has not been set");
    }
}
