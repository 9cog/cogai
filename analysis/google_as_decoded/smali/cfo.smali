.class final Lcfo;
.super Landroid/media/AudioManager$AudioPlaybackCallback;
.source "PG"


# instance fields
.field final synthetic a:Lcfv;


# direct methods
.method public constructor <init>(Lcfv;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcfo;->a:Lcfv;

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
    sget-object v0, Lcfv;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onPlaybackConfigChanged"

    .line 10
    .line 11
    const/16 v2, 0x84

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl$2"

    .line 14
    .line 15
    const-string v4, "AudioPlaybackSourceObserverImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "onPlaybackConfigChanged() - posting call to handlePlaybackConfigChanged"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcfn;

    .line 29
    .line 30
    invoke-direct {v0, p0, p1}, Lcfn;-><init>(Lcfo;Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lcfo;->a:Lcfv;

    .line 34
    .line 35
    iget-object p0, p0, Lcfv;->j:Ljava/util/concurrent/Executor;

    .line 36
    .line 37
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    return-void
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
