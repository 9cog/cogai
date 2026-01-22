.class public final synthetic Ldbc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ldbe;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ldbe;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldbc;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldbc;->a:Ldbe;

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
    .locals 5

    .line 1
    iget v0, p0, Ldbc;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Ldbc;->a:Ldbe;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object p0, v0, Ldbe;->j:Landroid/media/MediaPlayer;

    .line 9
    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    iget-object v1, v0, Ldbe;->j:Landroid/media/MediaPlayer;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->getDuration()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    iget v2, v0, Ldbe;->m:I

    .line 26
    .line 27
    if-ge p0, v2, :cond_1

    .line 28
    .line 29
    sget-object v0, Ldbe;->a:Llph;

    .line 30
    .line 31
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Llpe;

    .line 36
    .line 37
    const-string v1, "TtsVoicesSamplePlayer.java"

    .line 38
    .line 39
    const-string v2, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer"

    .line 40
    .line 41
    const-string v3, "schedulePlaybackUiUpdate"

    .line 42
    .line 43
    const/16 v4, 0xc0

    .line 44
    .line 45
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Llpe;

    .line 50
    .line 51
    const-string v1, "TypingVoicesViewModel::schedulePlaybackUiUpdate(): Skipping position: %d"

    .line 52
    .line 53
    invoke-interface {v0, v1, p0}, Llpe;->t(Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    iput p0, v0, Ldbe;->m:I

    .line 58
    .line 59
    iget-object v2, v0, Ldbe;->i:Ljava/util/concurrent/Executor;

    .line 60
    .line 61
    new-instance v3, Lday;

    .line 62
    .line 63
    invoke-direct {v3, v0, p0, v1}, Lday;-><init>(Ldbe;II)V

    .line 64
    .line 65
    .line 66
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :catchall_0
    move-exception p0

    .line 71
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    throw p0

    .line 73
    :cond_2
    iget-object p0, p0, Ldbc;->a:Ldbe;

    .line 74
    .line 75
    iget-object p0, p0, Ldbe;->o:Lpac;

    .line 76
    .line 77
    const/16 v0, 0x64

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Lpac;->x(I)V

    .line 80
    .line 81
    .line 82
    return-void
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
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
