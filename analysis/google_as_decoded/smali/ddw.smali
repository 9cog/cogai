.class public final Lddw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcfc;


# static fields
.field public static final a:Llph;

.field public static final b:Lchv;


# instance fields
.field public final c:Lmaq;

.field public d:Lcfa;

.field public volatile e:I

.field private final f:Landroid/content/Context;

.field private final g:Landroid/media/AudioManager;

.field private final h:Lddv;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lddw;->a:Llph;

    .line 4
    .line 5
    sget-object v0, Lchv;->b:Lchv;

    .line 6
    .line 7
    sput-object v0, Lddw;->b:Lchv;

    .line 8
    .line 9
    return-void
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Landroid/content/Context;Lmaq;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x7

    .line 5
    iput v0, p0, Lddw;->e:I

    .line 6
    .line 7
    iput-object p1, p0, Lddw;->f:Landroid/content/Context;

    .line 8
    .line 9
    new-instance v0, Lddv;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lddv;-><init>(Lddw;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lddw;->h:Lddv;

    .line 15
    .line 16
    iput-object p2, p0, Lddw;->c:Lmaq;

    .line 17
    .line 18
    const-class p2, Landroid/media/AudioManager;

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/media/AudioManager;

    .line 25
    .line 26
    iput-object p1, p0, Lddw;->g:Landroid/media/AudioManager;

    .line 27
    .line 28
    return-void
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
.method public final a()I
    .locals 1

    .line 1
    iget-object p0, p0, Lddw;->g:Landroid/media/AudioManager;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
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
.end method

.method public final b(I)V
    .locals 5

    .line 1
    sget-object v0, Lddw;->a:Llph;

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
    const-string v1, "setCurrentCallState"

    .line 10
    .line 11
    const/16 v2, 0x7a

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver"

    .line 14
    .line 15
    const-string v4, "RemoteInCallServiceSourceObserver.java"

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
    const-string v1, "RemoteInCallServiceSourceObserver.setCurrentCallState(): New call state is set to: %d"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    iput p1, p0, Lddw;->e:I

    .line 29
    .line 30
    return-void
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

.method public final f()V
    .locals 7

    .line 1
    sget-object v0, Lddw;->a:Llph;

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
    const-string v1, "destroy"

    .line 10
    .line 11
    const/16 v2, 0x5e

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver"

    .line 14
    .line 15
    const-string v4, "RemoteInCallServiceSourceObserver.java"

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
    const-string v1, "RemoteInCallServiceSourceObserver.destroy(): Stop listening to call events"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x7

    .line 29
    iput v0, p0, Lddw;->e:I

    .line 30
    .line 31
    :try_start_0
    iget-object v0, p0, Lddw;->f:Landroid/content/Context;

    .line 32
    .line 33
    iget-object p0, p0, Lddw;->h:Lddv;

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catch_0
    move-exception p0

    .line 40
    move-object v6, p0

    .line 41
    sget-object p0, Lddw;->a:Llph;

    .line 42
    .line 43
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v3, "destroy"

    .line 48
    .line 49
    const/16 v4, 0x65

    .line 50
    .line 51
    const-string v1, "RemoteInCallServiceSourceObserver.destroy(): failed to unregisterReceiver"

    .line 52
    .line 53
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver"

    .line 54
    .line 55
    const-string v5, "RemoteInCallServiceSourceObserver.java"

    .line 56
    .line 57
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    return-void
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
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

.method public final g(Lcfa;)V
    .locals 5

    .line 1
    sget-object v0, Lddw;->a:Llph;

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
    const-string v1, "start"

    .line 10
    .line 11
    const/16 v2, 0x3b

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver"

    .line 14
    .line 15
    const-string v4, "RemoteInCallServiceSourceObserver.java"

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
    const-string v1, "RemoteInCallServiceSourceObserver.start(): Start listening to call events"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lddw;->d:Lcfa;

    .line 29
    .line 30
    iget-object v0, p0, Lddw;->g:Landroid/media/AudioManager;

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/media/AudioManager;->getMode()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/4 v1, 0x2

    .line 37
    const/4 v2, 0x4

    .line 38
    if-ne v0, v1, :cond_0

    .line 39
    .line 40
    iput v2, p0, Lddw;->e:I

    .line 41
    .line 42
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0}, Lddw;->a()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    sget-object v3, Lddw;->b:Lchv;

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    invoke-interface {p1, v0, v1, v3, v4}, Lcfa;->b(Lj$/util/Optional;ILchv;I)V

    .line 54
    .line 55
    .line 56
    :cond_0
    iget-object p1, p0, Lddw;->f:Landroid/content/Context;

    .line 57
    .line 58
    iget-object p0, p0, Lddw;->h:Lddv;

    .line 59
    .line 60
    new-instance v0, Landroid/content/IntentFilter;

    .line 61
    .line 62
    const-string v1, "com.google.android.apps.miphone.aiai.captions.INCALL_SERVICE_CALL_STATE_ACTION"

    .line 63
    .line 64
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p1, p0, v0, v2}, Ltx;->d(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)V

    .line 68
    .line 69
    .line 70
    return-void
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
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

.method public final h()Z
    .locals 2

    .line 1
    iget v0, p0, Lddw;->e:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lddw;->g:Landroid/media/AudioManager;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/media/AudioManager;->getMode()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p0, v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method
