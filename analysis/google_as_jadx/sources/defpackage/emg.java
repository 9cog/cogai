package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.TextureView;
import com.google.android.apps.miphone.aiai.common.settings.ui.AssetPlayerView;
/* compiled from: PG */
/* renamed from: emg  reason: default package */
/* loaded from: classes.dex */
public final class emg implements TextureView.SurfaceTextureListener {
    final /* synthetic */ AssetPlayerView a;

    public emg(AssetPlayerView assetPlayerView) {
        this.a = assetPlayerView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ogo.e(surfaceTexture, "texture");
        try {
            AssetPlayerView assetPlayerView = this.a;
            MediaPlayer mediaPlayer = new MediaPlayer();
            AssetPlayerView assetPlayerView2 = this.a;
            mediaPlayer.setDataSource(assetPlayerView2.getContext().getAssets().openFd(assetPlayerView2.b));
            mediaPlayer.setSurface(new Surface(surfaceTexture));
            mediaPlayer.prepare();
            mediaPlayer.setLooping(true);
            mediaPlayer.start();
            assetPlayerView.c = mediaPlayer;
        } catch (Exception e) {
            ((lpe) ((lpe) AssetPlayerView.a.h()).i(e)).s("Unable to prepare the video");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ogo.e(surfaceTexture, "surface");
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ogo.e(surfaceTexture, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ogo.e(surfaceTexture, "surface");
    }
}
