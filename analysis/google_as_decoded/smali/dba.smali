.class public final synthetic Ldba;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ldbe;


# direct methods
.method public synthetic constructor <init>(Ldbe;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldba;->a:Ldbe;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Ldgi;

    .line 2
    .line 3
    iget-object p0, p0, Ldba;->a:Ldbe;

    .line 4
    .line 5
    :try_start_0
    sget-object v0, Ldbe;->a:Llph;

    .line 6
    .line 7
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Llpe;

    .line 12
    .line 13
    const-string v1, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer"

    .line 14
    .line 15
    const-string v2, "start"

    .line 16
    .line 17
    const-string v3, "TtsVoicesSamplePlayer.java"

    .line 18
    .line 19
    const/16 v4, 0x73

    .line 20
    .line 21
    invoke-interface {v0, v1, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llpe;

    .line 26
    .line 27
    const-string v1, "TtsVoicesSamplePlayer::start(): Playing sample file for voice: %s"

    .line 28
    .line 29
    iget-object v2, p0, Ldbe;->c:Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {v0, v1, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    monitor-enter p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    :try_start_1
    iget-object v0, p0, Ldbe;->j:Landroid/media/MediaPlayer;

    .line 36
    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    sget-object p1, Ldbe;->a:Llph;

    .line 40
    .line 41
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Llpe;

    .line 46
    .line 47
    const-string v0, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer"

    .line 48
    .line 49
    const-string v1, "start"

    .line 50
    .line 51
    const-string v2, "TtsVoicesSamplePlayer.java"

    .line 52
    .line 53
    const/16 v3, 0x7a

    .line 54
    .line 55
    invoke-interface {p1, v0, v1, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Llpe;

    .line 60
    .line 61
    const-string v0, "TtsVoicesSamplePlayer::start(): Can\'t start - the player is released."

    .line 62
    .line 63
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    monitor-exit p0

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    iget-object p1, p1, Ldgi;->a:Ldgh;

    .line 69
    .line 70
    iget-object p1, p1, Ldgh;->f:Ljava/lang/String;

    .line 71
    .line 72
    iput-object p1, p0, Ldbe;->l:Ljava/lang/String;

    .line 73
    .line 74
    iget-object p1, p0, Ldbe;->l:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0, p1}, Landroid/media/MediaPlayer;->setDataSource(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->prepare()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->start()V

    .line 83
    .line 84
    .line 85
    new-instance v1, Ldbc;

    .line 86
    .line 87
    const/4 p1, 0x1

    .line 88
    invoke-direct {v1, p0, p1}, Ldbc;-><init>(Ldbe;I)V

    .line 89
    .line 90
    .line 91
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 92
    .line 93
    iget-object v7, p0, Ldbe;->f:Lmar;

    .line 94
    .line 95
    const-wide/16 v2, 0x0

    .line 96
    .line 97
    const-wide/16 v4, 0x1e

    .line 98
    .line 99
    invoke-static/range {v1 .. v7}, Lknj;->x(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;Lmar;)Lman;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    iput-object p1, p0, Ldbe;->k:Lman;

    .line 104
    .line 105
    new-instance p1, Ldaz;

    .line 106
    .line 107
    invoke-direct {p1, p0}, Ldaz;-><init>(Ldbe;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, p1}, Landroid/media/MediaPlayer;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V

    .line 111
    .line 112
    .line 113
    monitor-exit p0

    .line 114
    goto :goto_0

    .line 115
    :catchall_0
    move-exception p1

    .line 116
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 117
    :try_start_2
    throw p1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 118
    :catch_0
    move-exception p1

    .line 119
    sget-object v0, Ldbe;->a:Llph;

    .line 120
    .line 121
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Llpe;

    .line 126
    .line 127
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    check-cast p1, Llpe;

    .line 132
    .line 133
    const-string v0, "TtsVoicesSamplePlayer.java"

    .line 134
    .line 135
    const-string v1, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer"

    .line 136
    .line 137
    const-string v2, "start"

    .line 138
    .line 139
    const/16 v3, 0x91

    .line 140
    .line 141
    invoke-interface {p1, v1, v2, v3, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    check-cast p1, Llpe;

    .line 146
    .line 147
    const-string v0, "TtsVoicesSamplePlayer::start(): Error preparing media player for voice %s"

    .line 148
    .line 149
    iget-object p0, p0, Ldbe;->c:Ljava/lang/String;

    .line 150
    .line 151
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :goto_0
    const/4 p0, 0x0

    .line 155
    return-object p0
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
