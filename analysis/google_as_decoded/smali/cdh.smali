.class final Lcdh;
.super Landroid/media/AudioManager$AudioPlaybackCallback;
.source "PG"


# instance fields
.field final synthetic a:Lcdi;


# direct methods
.method public constructor <init>(Lcdi;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcdh;->a:Lcdi;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/media/AudioManager$AudioPlaybackCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final onPlaybackConfigChanged(Ljava/util/List;)V
    .locals 5

    .line 1
    sget-object v0, Lcdi;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onPlaybackConfigChanged"

    .line 8
    .line 9
    const/16 v2, 0xfc

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl$3"

    .line 12
    .line 13
    const-string v4, "ActivationManagerImpl.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "onPlaybackConfigChanged(), configs: %s"

    .line 22
    .line 23
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcdh;->a:Lcdi;

    .line 27
    .line 28
    iget-object v0, v0, Lcdi;->d:Lcji;

    .line 29
    .line 30
    invoke-interface {v0}, Lcji;->F()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lcdh;->a:Lcdi;

    .line 37
    .line 38
    iget-object v0, v0, Lcdi;->b:Landroid/view/accessibility/CaptioningManager;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/accessibility/CaptioningManager;->isSystemAudioCaptioningEnabled()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object v0, p0, Lcdh;->a:Lcdi;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcdi;->d()Lman;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v1, Lcdg;

    .line 54
    .line 55
    invoke-direct {v1, p0, p1}, Lcdg;-><init>(Lcdh;Ljava/util/List;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Llzj;->a:Llzj;

    .line 59
    .line 60
    invoke-static {v0, v1, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    :goto_0
    return-void
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
