package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.as.R;
import com.google.android.libraries.speech.modelmanager.languagepack.ui.DownloadActivity;
import com.google.protobuf.contrib.android.ProtoParsers$InternalDontUse;
/* compiled from: PG */
/* renamed from: jri  reason: default package */
/* loaded from: classes.dex */
public final class jri extends w {
    public static final lob ae = lob.m("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment");
    public Activity af;
    private String ag;
    private long ah;

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ((lnz) ((lnz) ae.c()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment", "onCreateView", 75, "DownloadDialogFragment.java")).s("#onCreateView");
        return layoutInflater.inflate(R.layout.download_fragment, viewGroup, false);
    }

    @Override // defpackage.w
    public final Dialog a(Bundle bundle) {
        kjr kjrVar = new kjr(this.af);
        kjrVar.p(this.af.getString(R.string.download_title, new Object[]{this.ag}));
        Activity activity = this.af;
        kjrVar.m(activity.getString(R.string.download_language_pack_details, new Object[]{Formatter.formatFileSize(activity, this.ah)}));
        kjrVar.o(R.string.download_prompt, new DialogInterface.OnClickListener(this) { // from class: jrh
            public final /* synthetic */ jri a;

            {
                this.a = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (r2 != 0) {
                    ((lnz) ((lnz) jri.ae.c()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment", "onCreateDialog", 56, "DownloadDialogFragment.java")).s("Download button pressed");
                    DownloadActivity downloadActivity = (DownloadActivity) this.a.af;
                    ((lnz) ((lnz) DownloadActivity.p.f()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity", "onDownloadClicked", 80, "DownloadActivity.java")).s("#onDownloadClicked");
                    mns createBuilder = jru.a.createBuilder();
                    long j = downloadActivity.r;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mnz mnzVar = createBuilder.b;
                    jru jruVar = (jru) mnzVar;
                    jruVar.b |= 1;
                    jruVar.c = j;
                    if (!mnzVar.isMutable()) {
                        createBuilder.o();
                    }
                    jru jruVar2 = (jru) createBuilder.b;
                    jruVar2.d = 1;
                    jruVar2.b |= 2;
                    jru jruVar3 = (jru) createBuilder.m();
                    downloadActivity.t.ad(new bdy(knj.C(downloadActivity.s.b(jruVar3), new jrg(), downloadActivity.q), (byte[]) null), downloadActivity.u, new ProtoParsers$InternalDontUse(null, jruVar3));
                    return;
                }
                ((lnz) ((lnz) jri.ae.c()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment", "onCreateDialog", 63, "DownloadDialogFragment.java")).s("Cancel button pressed");
                ((DownloadActivity) this.a.af).r();
            }
        });
        kjrVar.n(R.string.download_cancel, new DialogInterface.OnClickListener(this) { // from class: jrh
            public final /* synthetic */ jri a;

            {
                this.a = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (r2 != 0) {
                    ((lnz) ((lnz) jri.ae.c()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment", "onCreateDialog", 56, "DownloadDialogFragment.java")).s("Download button pressed");
                    DownloadActivity downloadActivity = (DownloadActivity) this.a.af;
                    ((lnz) ((lnz) DownloadActivity.p.f()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity", "onDownloadClicked", 80, "DownloadActivity.java")).s("#onDownloadClicked");
                    mns createBuilder = jru.a.createBuilder();
                    long j = downloadActivity.r;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mnz mnzVar = createBuilder.b;
                    jru jruVar = (jru) mnzVar;
                    jruVar.b |= 1;
                    jruVar.c = j;
                    if (!mnzVar.isMutable()) {
                        createBuilder.o();
                    }
                    jru jruVar2 = (jru) createBuilder.b;
                    jruVar2.d = 1;
                    jruVar2.b |= 2;
                    jru jruVar3 = (jru) createBuilder.m();
                    downloadActivity.t.ad(new bdy(knj.C(downloadActivity.s.b(jruVar3), new jrg(), downloadActivity.q), (byte[]) null), downloadActivity.u, new ProtoParsers$InternalDontUse(null, jruVar3));
                    return;
                }
                ((lnz) ((lnz) jri.ae.c()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment", "onCreateDialog", 63, "DownloadDialogFragment.java")).s("Cancel button pressed");
                ((DownloadActivity) this.a.af).r();
            }
        });
        cu b = kjrVar.b();
        b.setCanceledOnTouchOutside(true);
        return b;
    }

    @Override // defpackage.w, defpackage.ac
    public final void g(Bundle bundle) {
        super.g(bundle);
        this.af = D();
        Bundle bundle2 = this.l;
        if (bundle2 == null) {
            ((lnz) ((lnz) ae.g()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment", "onCreate", 38, "DownloadDialogFragment.java")).s("Missing arguments");
            this.af.finish();
            return;
        }
        this.ag = bundle2.getString("com.google.recognition.extra.DISPLAY_NAME", "");
        this.ah = bundle2.getLong("com.google.recognition.extra.DOWNLOAD_SIZE", 0L);
    }

    @Override // defpackage.w, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ((lnz) ((lnz) ae.c()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment", "onCancel", 81, "DownloadDialogFragment.java")).s("#onCancel");
        ((DownloadActivity) this.af).r();
    }
}
