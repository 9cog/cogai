package defpackage;

import com.google.android.libraries.assistant.soda.data.SodaDataProviderJni;
/* compiled from: PG */
/* renamed from: hqo  reason: default package */
/* loaded from: classes.dex */
public final class hqo implements maa {
    final /* synthetic */ long a;
    final /* synthetic */ long b;
    final /* synthetic */ SodaDataProviderJni c;

    public hqo(SodaDataProviderJni sodaDataProviderJni, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = sodaDataProviderJni;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        mns createBuilder = mzg.a.createBuilder();
        mns createBuilder2 = mze.a.createBuilder();
        String message = th.getMessage();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mze mzeVar = (mze) createBuilder2.b;
        message.getClass();
        mzeVar.b |= 1;
        mzeVar.c = message;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mzg mzgVar = (mzg) createBuilder.b;
        mze mzeVar2 = (mze) createBuilder2.m();
        mzeVar2.getClass();
        mzgVar.c = mzeVar2;
        mzgVar.b = 1;
        mzg mzgVar2 = (mzg) createBuilder.m();
        this.c.b.readLock().lock();
        try {
            SodaDataProviderJni sodaDataProviderJni = this.c;
            if (!sodaDataProviderJni.c) {
                sodaDataProviderJni.nativeHandleDataResponse(this.a, this.b, mzgVar2.toByteArray());
            } else {
                ((lnz) ((lnz) SodaDataProviderJni.a.h()).j("com/google/android/libraries/assistant/soda/data/SodaDataProviderJni$1", "onFailure", 62, "SodaDataProviderJni.java")).v("Ignoring failed DataResponse because SODA has shut down. Failure reason: %s", th.getMessage());
            }
        } finally {
            this.c.b.readLock().unlock();
        }
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        mzg mzgVar = (mzg) obj;
        this.c.b.readLock().lock();
        try {
            SodaDataProviderJni sodaDataProviderJni = this.c;
            if (!sodaDataProviderJni.c) {
                sodaDataProviderJni.nativeHandleDataResponse(this.a, this.b, mzgVar.toByteArray());
            } else {
                ((lnz) ((lnz) SodaDataProviderJni.a.h()).j("com/google/android/libraries/assistant/soda/data/SodaDataProviderJni$1", "onSuccess", 44, "SodaDataProviderJni.java")).s("Ignoring DataResponse because SODA has shut down.");
            }
        } finally {
            this.c.b.readLock().unlock();
        }
    }
}
