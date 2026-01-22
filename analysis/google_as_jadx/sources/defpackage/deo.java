package defpackage;

import android.content.Context;
import j$.util.Optional;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: deo  reason: default package */
/* loaded from: classes.dex */
public final class deo implements ddy {
    public static final lph a = flc.a;
    public final dge c;
    public final maq d;
    public final Optional e;
    public final Optional f;
    public final Context g;
    public final dhh h;
    public File i;
    public final Optional j;
    public final ihp b = ihp.a(getClass());
    public final AtomicBoolean k = new AtomicBoolean();
    public final AtomicBoolean l = new AtomicBoolean();
    public man m = mai.a;

    public deo(dhh dhhVar, Optional optional, Optional optional2, Optional optional3, maq maqVar, Context context) {
        this.h = dhhVar;
        this.e = optional;
        this.j = optional2;
        this.f = optional3;
        this.d = maqVar;
        this.g = context;
        optional.isPresent();
        optional.get();
        this.c = dge.TTS_FILE_ENCODING_OGG;
    }
}
