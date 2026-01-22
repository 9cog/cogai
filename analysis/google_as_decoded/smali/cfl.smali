.class public final synthetic Lcfl;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcfl;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcfl;->a:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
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
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lcfl;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lcfl;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcfp;

    .line 12
    .line 13
    iget-object v0, p0, Lcfp;->a:Lcfv;

    .line 14
    .line 15
    iget-boolean v0, v0, Lcfv;->i:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object p0, Lcfv;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const-string v0, "AudioPlaybackSourceObserverImpl.java"

    .line 28
    .line 29
    const-string v1, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl$3"

    .line 30
    .line 31
    const-string v2, "onAudioRecordConfigChanged"

    .line 32
    .line 33
    const/16 v3, 0xa7

    .line 34
    .line 35
    invoke-interface {p0, v1, v2, v3, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Llpe;

    .line 40
    .line 41
    const-string v0, "onAudioRecordConfigChanged() - playback config changed already scheduled"

    .line 42
    .line 43
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    iget-object p0, p0, Lcfp;->a:Lcfv;

    .line 48
    .line 49
    iget-object v0, p0, Lcfv;->d:Landroid/media/AudioManager;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/media/AudioManager;->getActivePlaybackConfigurations()Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {p0, v0}, Lcfv;->d(Lcfv;Ljava/util/List;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    sget-object v0, Lcfv;->a:Llph;

    .line 60
    .line 61
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Llpe;

    .line 66
    .line 67
    const-string v2, "AudioPlaybackSourceObserverImpl.java"

    .line 68
    .line 69
    const-string v3, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 70
    .line 71
    const-string v4, "schedulePlaybackConfigChanged"

    .line 72
    .line 73
    const/16 v5, 0x23e

    .line 74
    .line 75
    invoke-interface {v0, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Llpe;

    .line 80
    .line 81
    const-string v2, "schedulePlaybackConfigChanged(): calling handlePlaybackConfigChanged"

    .line 82
    .line 83
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, p0, Lcfl;->a:Ljava/lang/Object;

    .line 87
    .line 88
    move-object v0, p0

    .line 89
    check-cast v0, Lcfv;

    .line 90
    .line 91
    iget-object v2, v0, Lcfv;->d:Landroid/media/AudioManager;

    .line 92
    .line 93
    invoke-virtual {v2}, Landroid/media/AudioManager;->getActivePlaybackConfigurations()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v0, v2, v1}, Lcfv;->b(Ljava/util/List;Z)V

    .line 98
    .line 99
    .line 100
    iput-boolean v1, v0, Lcfv;->i:Z

    .line 101
    .line 102
    iget-object v0, v0, Lcfv;->f:Ljava/lang/Object;

    .line 103
    .line 104
    monitor-enter v0

    .line 105
    :try_start_0
    check-cast p0, Lcfv;

    .line 106
    .line 107
    const/4 v1, 0x0

    .line 108
    iput-object v1, p0, Lcfv;->k:Lmap;

    .line 109
    .line 110
    monitor-exit v0

    .line 111
    return-void

    .line 112
    :catchall_0
    move-exception p0

    .line 113
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    throw p0

    .line 115
    :cond_2
    iget-object p0, p0, Lcfl;->a:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p0, Lcfv;

    .line 118
    .line 119
    iget-object v0, p0, Lcfv;->d:Landroid/media/AudioManager;

    .line 120
    .line 121
    invoke-virtual {v0}, Landroid/media/AudioManager;->getActivePlaybackConfigurations()Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {p0, v0, v1}, Lcfv;->b(Ljava/util/List;Z)V

    .line 126
    .line 127
    .line 128
    return-void
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method
