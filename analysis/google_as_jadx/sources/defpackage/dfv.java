package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
/* compiled from: PG */
/* renamed from: dfv  reason: default package */
/* loaded from: classes.dex */
public final class dfv implements dfu {
    private static final lph a = flc.a;
    private final Context b;
    private byte[] e;
    private final Random f = new Random();
    private final List c = new ArrayList();
    private final List d = new ArrayList();

    public dfv(Context context) {
        this.b = context;
        AssetManager assets = context.getAssets();
        try {
            String[] list = assets.list("typing");
            if (list != null) {
                for (String str : list) {
                    this.c.add(dor.s(assets.open("typing" + File.separator + str)));
                }
            }
            String[] list2 = assets.list("typingQuick");
            if (list2 != null) {
                for (String str2 : list2) {
                    this.d.add(dor.s(assets.open("typingQuick" + File.separator + str2)));
                }
            }
            this.e = dor.s(assets.open("message_sent.ogg"));
            dor.s(assets.open("indeterminate.ogg"));
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/tulip/sounds/typingimpl/SoundFileProviderImpl", "loadSoundFiles", '\\', "SoundFileProviderImpl.java")).s("Couldn't load sound files.");
        }
    }

    @Override // defpackage.dfu
    public final byte[] a(int i) {
        int i2 = i - 1;
        if (i2 != 0 && i2 != 1) {
            return this.e;
        }
        Random random = this.f;
        int nextInt = random.nextInt(Integer.MAX_VALUE);
        if (random.nextBoolean()) {
            List list = this.c;
            return (byte[]) list.get(nextInt % list.size());
        }
        List list2 = this.d;
        return (byte[]) list2.get(nextInt % list2.size());
    }
}
