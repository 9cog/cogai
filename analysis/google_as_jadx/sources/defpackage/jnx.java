package defpackage;

import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jnx  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jnx implements Callable {
    public final /* synthetic */ joc a;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return (lgq) Collection.EL.stream(this.a.b).map(new Function() { // from class: joa
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v12, types: [kzi] */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                kyi kyiVar;
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return (jkw) ((kzi) obj).b();
                        }
                        File file = (File) obj;
                        lph lphVar = joc.a;
                        File file2 = new File(file, "metadata");
                        if (!file2.exists()) {
                            ((lpe) ((lpe) joc.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 137, "SystemImageLanguagePackSourceImpl.java")).v("Metadata file is not present in dir: %s", file2.getParent());
                            kyiVar = kyi.a;
                        } else {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file2);
                                ((lpe) ((lpe) joc.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 142, "SystemImageLanguagePackSourceImpl.java")).v("Parsed system partition LanguagePack metadata file: %s", file2.getAbsolutePath());
                                ?? h = kzi.h((mdc) mnz.parseFrom(mdc.b, fileInputStream, mnl.a()));
                                fileInputStream.close();
                                kyiVar = h;
                            } catch (IOException e) {
                                ((lpe) ((lpe) ((lpe) joc.a.g()).i(e)).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 146, "SystemImageLanguagePackSourceImpl.java")).v("Could not parse metadata file: %s", file2.getAbsolutePath());
                                kyiVar = kyi.a;
                            }
                        }
                        return kyiVar.a(new kza() { // from class: jny
                            @Override // defpackage.kza
                            public final Object a(Object obj2) {
                                return jna.c((mdc) obj2);
                            }
                        }).a(new jnz(file, 1));
                    }
                    return new File((String) obj);
                }
                lph lphVar2 = joc.a;
                File[] listFiles = ((File) obj).listFiles();
                hgz.at(listFiles);
                return DesugarArrays.stream(listFiles);
            }

            public final /* synthetic */ Function compose(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: job
            public final /* synthetic */ Predicate and(Predicate predicate) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return ((kzi) obj).e();
                    }
                    return ((File) obj).isDirectory();
                }
                lph lphVar = joc.a;
                int indexOf = ((File) obj).getName().indexOf(45);
                if (indexOf == 2 || indexOf == 3) {
                    return true;
                }
                return false;
            }
        }).flatMap(new Function() { // from class: joa
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v12, types: [kzi] */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                kyi kyiVar;
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return (jkw) ((kzi) obj).b();
                        }
                        File file = (File) obj;
                        lph lphVar = joc.a;
                        File file2 = new File(file, "metadata");
                        if (!file2.exists()) {
                            ((lpe) ((lpe) joc.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 137, "SystemImageLanguagePackSourceImpl.java")).v("Metadata file is not present in dir: %s", file2.getParent());
                            kyiVar = kyi.a;
                        } else {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file2);
                                ((lpe) ((lpe) joc.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 142, "SystemImageLanguagePackSourceImpl.java")).v("Parsed system partition LanguagePack metadata file: %s", file2.getAbsolutePath());
                                ?? h = kzi.h((mdc) mnz.parseFrom(mdc.b, fileInputStream, mnl.a()));
                                fileInputStream.close();
                                kyiVar = h;
                            } catch (IOException e) {
                                ((lpe) ((lpe) ((lpe) joc.a.g()).i(e)).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 146, "SystemImageLanguagePackSourceImpl.java")).v("Could not parse metadata file: %s", file2.getAbsolutePath());
                                kyiVar = kyi.a;
                            }
                        }
                        return kyiVar.a(new kza() { // from class: jny
                            @Override // defpackage.kza
                            public final Object a(Object obj2) {
                                return jna.c((mdc) obj2);
                            }
                        }).a(new jnz(file, 1));
                    }
                    return new File((String) obj);
                }
                lph lphVar2 = joc.a;
                File[] listFiles = ((File) obj).listFiles();
                hgz.at(listFiles);
                return DesugarArrays.stream(listFiles);
            }

            public final /* synthetic */ Function compose(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: job
            public final /* synthetic */ Predicate and(Predicate predicate) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return ((kzi) obj).e();
                    }
                    return ((File) obj).isDirectory();
                }
                lph lphVar = joc.a;
                int indexOf = ((File) obj).getName().indexOf(45);
                if (indexOf == 2 || indexOf == 3) {
                    return true;
                }
                return false;
            }
        }).filter(new Predicate() { // from class: job
            public final /* synthetic */ Predicate and(Predicate predicate) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return ((kzi) obj).e();
                    }
                    return ((File) obj).isDirectory();
                }
                lph lphVar = joc.a;
                int indexOf = ((File) obj).getName().indexOf(45);
                if (indexOf == 2 || indexOf == 3) {
                    return true;
                }
                return false;
            }
        }).map(new Function() { // from class: joa
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v12, types: [kzi] */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                kyi kyiVar;
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return (jkw) ((kzi) obj).b();
                        }
                        File file = (File) obj;
                        lph lphVar = joc.a;
                        File file2 = new File(file, "metadata");
                        if (!file2.exists()) {
                            ((lpe) ((lpe) joc.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 137, "SystemImageLanguagePackSourceImpl.java")).v("Metadata file is not present in dir: %s", file2.getParent());
                            kyiVar = kyi.a;
                        } else {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file2);
                                ((lpe) ((lpe) joc.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 142, "SystemImageLanguagePackSourceImpl.java")).v("Parsed system partition LanguagePack metadata file: %s", file2.getAbsolutePath());
                                ?? h = kzi.h((mdc) mnz.parseFrom(mdc.b, fileInputStream, mnl.a()));
                                fileInputStream.close();
                                kyiVar = h;
                            } catch (IOException e) {
                                ((lpe) ((lpe) ((lpe) joc.a.g()).i(e)).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 146, "SystemImageLanguagePackSourceImpl.java")).v("Could not parse metadata file: %s", file2.getAbsolutePath());
                                kyiVar = kyi.a;
                            }
                        }
                        return kyiVar.a(new kza() { // from class: jny
                            @Override // defpackage.kza
                            public final Object a(Object obj2) {
                                return jna.c((mdc) obj2);
                            }
                        }).a(new jnz(file, 1));
                    }
                    return new File((String) obj);
                }
                lph lphVar2 = joc.a;
                File[] listFiles = ((File) obj).listFiles();
                hgz.at(listFiles);
                return DesugarArrays.stream(listFiles);
            }

            public final /* synthetic */ Function compose(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: job
            public final /* synthetic */ Predicate and(Predicate predicate) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        return ((kzi) obj).e();
                    }
                    return ((File) obj).isDirectory();
                }
                lph lphVar = joc.a;
                int indexOf = ((File) obj).getName().indexOf(45);
                if (indexOf == 2 || indexOf == 3) {
                    return true;
                }
                return false;
            }
        }).map(new Function() { // from class: joa
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v12, types: [kzi] */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                kyi kyiVar;
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return (jkw) ((kzi) obj).b();
                        }
                        File file = (File) obj;
                        lph lphVar = joc.a;
                        File file2 = new File(file, "metadata");
                        if (!file2.exists()) {
                            ((lpe) ((lpe) joc.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 137, "SystemImageLanguagePackSourceImpl.java")).v("Metadata file is not present in dir: %s", file2.getParent());
                            kyiVar = kyi.a;
                        } else {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file2);
                                ((lpe) ((lpe) joc.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 142, "SystemImageLanguagePackSourceImpl.java")).v("Parsed system partition LanguagePack metadata file: %s", file2.getAbsolutePath());
                                ?? h = kzi.h((mdc) mnz.parseFrom(mdc.b, fileInputStream, mnl.a()));
                                fileInputStream.close();
                                kyiVar = h;
                            } catch (IOException e) {
                                ((lpe) ((lpe) ((lpe) joc.a.g()).i(e)).j("com/google/android/libraries/speech/modeldownload/languagepacks/systempartition/SystemImageLanguagePackSourceImpl", "maybeParseMetadata", 146, "SystemImageLanguagePackSourceImpl.java")).v("Could not parse metadata file: %s", file2.getAbsolutePath());
                                kyiVar = kyi.a;
                            }
                        }
                        return kyiVar.a(new kza() { // from class: jny
                            @Override // defpackage.kza
                            public final Object a(Object obj2) {
                                return jna.c((mdc) obj2);
                            }
                        }).a(new jnz(file, 1));
                    }
                    return new File((String) obj);
                }
                lph lphVar2 = joc.a;
                File[] listFiles = ((File) obj).listFiles();
                hgz.at(listFiles);
                return DesugarArrays.stream(listFiles);
            }

            public final /* synthetic */ Function compose(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).collect(led.a);
    }
}
