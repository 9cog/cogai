package defpackage;

import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.stream.Stream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: del  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class del implements Callable {
    public final /* synthetic */ deo a;
    private final /* synthetic */ int b;

    public /* synthetic */ del(deo deoVar, int i) {
        this.b = i;
        this.a = deoVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (this.b != 0) {
            deo deoVar = this.a;
            deoVar.i = new File(deoVar.g.getCacheDir(), "cpt_synth");
            if (!deoVar.i.exists()) {
                deoVar.i.mkdir();
            }
            return null;
        }
        ((lpe) ((lpe) deo.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/calluplinkcontrol/impl/ContentPlayerImpl", "clearSynthesizedAudioDir", 281, "ContentPlayerImpl.java")).s("ContentPlayerImpl::clearSynthesizedAudioDir(): About to delete cache dir");
        File file = this.a.i;
        BigInteger bigInteger = ozn.a;
        boolean z = false;
        if (file != null) {
            try {
                if (file.isDirectory()) {
                    Objects.requireNonNull(file, "directory");
                    if (!file.isDirectory()) {
                        if (file.exists()) {
                            String obj = file.toString();
                            throw new IllegalArgumentException("Parameter 'directory' is not a directory: '" + obj + "'");
                        }
                        String obj2 = file.toString();
                        throw new FileNotFoundException("Directory '" + obj2 + "' does not exist.");
                    }
                    File[] listFiles = file.listFiles((FileFilter) null);
                    if (listFiles != null) {
                        Stream of = Stream.CC.of(listFiles);
                        int i = pam.a;
                        pak a = pak.a(of);
                        final pam pamVar = new pam(1);
                        final AtomicReference atomicReference = new AtomicReference();
                        final AtomicInteger atomicInteger = new AtomicInteger();
                        ((Stream) a.a).forEach(new Consumer() { // from class: pal
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj3) {
                                AtomicInteger atomicInteger2 = atomicInteger;
                                try {
                                    ozn.a((File) obj3);
                                } catch (IOException e) {
                                    AtomicReference atomicReference2 = atomicReference;
                                    if (atomicReference2.get() == null) {
                                        atomicReference2.set(new ArrayList());
                                    }
                                    ((List) atomicReference2.get()).add((IOException) pamVar.apply(Integer.valueOf(atomicInteger2.get()), e));
                                }
                                atomicInteger2.incrementAndGet();
                            }

                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        List list = (List) atomicReference.get();
                        if (!ozo.a(list)) {
                            throw new ozo(Objects.toString(null, null), list);
                        }
                    } else {
                        throw new IOException("Unknown I/O error listing contents of directory: ".concat(file.toString()));
                    }
                }
            } catch (Exception unused) {
            }
            try {
                z = file.delete();
            } catch (Exception unused2) {
            }
        }
        return Boolean.valueOf(z);
    }
}
