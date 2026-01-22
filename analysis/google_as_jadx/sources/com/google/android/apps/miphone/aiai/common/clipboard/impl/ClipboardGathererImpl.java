package com.google.android.apps.miphone.aiai.common.clipboard.impl;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import com.google.android.apps.miphone.aiai.common.clipboard.impl.ClipboardGathererImpl;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ClipboardGathererImpl implements ClipboardManager.OnPrimaryClipChangedListener, bnt {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flq.a;
    private final ClipboardManager c;
    private final Set d;
    private final Executor e;
    private ClipData f;

    public ClipboardGathererImpl(ClipboardManager clipboardManager, Set set, Executor executor) {
        this.c = clipboardManager;
        this.d = set;
        this.e = executor;
    }

    @Override // defpackage.bnt
    public final void k() {
        this.c.addPrimaryClipChangedListener(this);
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public final void onPrimaryClipChanged() {
        ClipData clipData;
        boolean z;
        try {
            final ClipData primaryClip = this.c.getPrimaryClip();
            if (primaryClip == null) {
                ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/common/clipboard/impl/ClipboardGathererImpl", "onPrimaryClipChanged", 45, "ClipboardGathererImpl.java")).s("Received null ClipData.");
                return;
            }
            if (primaryClip.getItemCount() > 0 && (clipData = this.f) != null && clipData.getItemCount() > 0) {
                if (this.f.getDescription() != null && primaryClip.getDescription() != null && this.f.getDescription().getTimestamp() == primaryClip.getDescription().getTimestamp()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean equals = TextUtils.equals(this.f.getItemAt(0).getText(), primaryClip.getItemAt(0).getText());
                if (z && equals) {
                    ((lpe) b.l().j("com/google/android/apps/miphone/aiai/common/clipboard/impl/ClipboardGathererImpl", "onPrimaryClipChanged", 63, "ClipboardGathererImpl.java")).s("Skipping clipboard event because the data was the same as the last one.");
                    return;
                }
            }
            this.f = primaryClip;
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/common/clipboard/impl/ClipboardGathererImpl", "onPrimaryClipChanged", 70, "ClipboardGathererImpl.java")).v("Clip data: %s", primaryClip);
            for (final ebz ebzVar : this.d) {
                this.e.execute(new Runnable() { // from class: ech
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = ClipboardGathererImpl.a;
                        ebz.this.a(primaryClip);
                    }
                });
            }
        } catch (RuntimeException e) {
            ((lpe) ((lpe) ((lpe) b.h()).i(e)).j("com/google/android/apps/miphone/aiai/common/clipboard/impl/ClipboardGathererImpl", "onPrimaryClipChanged", 'K', "ClipboardGathererImpl.java")).s("Couldn't get the clip data.");
        }
    }
}
