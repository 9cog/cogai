package defpackage;

import com.google.android.libraries.pcc.chronicle.storage.blobstore.db.BlobDatabase_Impl;
/* compiled from: PG */
/* renamed from: jey  reason: default package */
/* loaded from: classes.dex */
public final class jey extends ogp implements ofi {
    final /* synthetic */ BlobDatabase_Impl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jey(BlobDatabase_Impl blobDatabase_Impl) {
        super(0);
        this.a = blobDatabase_Impl;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        return new jex(this.a);
    }
}
