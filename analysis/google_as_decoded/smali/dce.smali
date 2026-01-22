.class final Ldce;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ldca;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Landroid/os/PowerManager;

.field public volatile c:Lchv;

.field private final d:Landroid/content/Context;

.field private final e:Lmar;

.field private final f:Lcji;

.field private final g:Landroid/content/BroadcastReceiver;

.field private final h:Landroid/content/BroadcastReceiver;

.field private i:Z

.field private volatile j:Z

.field private volatile k:Lchv;

.field private volatile l:Lman;

.field private m:Lpac;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldce;->a:Llph;

    .line 4
    .line 5
    return-void
    .line 6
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
.end method

.method public constructor <init>(Landroid/content/Context;Lmar;Lcji;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ldcc;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Ldcc;-><init>(Ldce;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ldce;->g:Landroid/content/BroadcastReceiver;

    .line 10
    .line 11
    new-instance v0, Ldcd;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Ldcd;-><init>(Ldce;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Ldce;->h:Landroid/content/BroadcastReceiver;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Ldce;->i:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Ldce;->j:Z

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Ldce;->c:Lchv;

    .line 25
    .line 26
    iput-object v0, p0, Ldce;->k:Lchv;

    .line 27
    .line 28
    iput-object p1, p0, Ldce;->d:Landroid/content/Context;

    .line 29
    .line 30
    iput-object p2, p0, Ldce;->e:Lmar;

    .line 31
    .line 32
    iput-object p3, p0, Ldce;->f:Lcji;

    .line 33
    .line 34
    const-class p2, Landroid/os/PowerManager;

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Landroid/os/PowerManager;

    .line 41
    .line 42
    iput-object p1, p0, Ldce;->b:Landroid/os/PowerManager;

    .line 43
    .line 44
    return-void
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
.end method

.method private final f()V
    .locals 2

    .line 1
    iget-object v0, p0, Ldce;->l:Lman;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Lman;->cancel(Z)Z

    .line 7
    .line 8
    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Ldce;->l:Lman;

    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private final g()V
    .locals 5

    .line 1
    iget-object v0, p0, Ldce;->l:Lman;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lman;->isCancelled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    iget-object v0, p0, Ldce;->k:Lchv;

    .line 14
    .line 15
    sget-object v1, Lchv;->a:Lchv;

    .line 16
    .line 17
    if-ne v0, v1, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, Ldce;->f:Lcji;

    .line 20
    .line 21
    invoke-interface {v0}, Lcji;->c()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    iget-object v0, p0, Ldce;->f:Lcji;

    .line 27
    .line 28
    invoke-interface {v0}, Lcji;->m()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    :goto_1
    iget-object v1, p0, Ldce;->e:Lmar;

    .line 33
    .line 34
    new-instance v2, Ldcb;

    .line 35
    .line 36
    invoke-direct {v2, p0}, Ldcb;-><init>(Ldce;)V

    .line 37
    .line 38
    .line 39
    int-to-long v3, v0

    .line 40
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 41
    .line 42
    invoke-interface {v1, v2, v3, v4, v0}, Lmar;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Ldce;->l:Lman;

    .line 47
    .line 48
    return-void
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
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Ldce;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Ldce;->f()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v0, p0, Ldce;->d:Landroid/content/Context;

    .line 9
    .line 10
    iget-object v1, p0, Ldce;->g:Landroid/content/BroadcastReceiver;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Ldce;->d:Landroid/content/Context;

    .line 16
    .line 17
    iget-object v1, p0, Ldce;->h:Landroid/content/BroadcastReceiver;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    sget-object v0, Ldce;->a:Llph;

    .line 24
    .line 25
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Llpe;

    .line 30
    .line 31
    const-string v1, "destroy"

    .line 32
    .line 33
    const/16 v2, 0x9c

    .line 34
    .line 35
    const-string v3, "com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl"

    .line 36
    .line 37
    const-string v4, "CaptionsTeardownImpl.java"

    .line 38
    .line 39
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Llpe;

    .line 44
    .line 45
    const-string v1, "destroy(): Receiver wasn\'t registered"

    .line 46
    .line 47
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    const/4 v0, 0x0

    .line 51
    iput-boolean v0, p0, Ldce;->i:Z

    .line 52
    .line 53
    const/4 v0, 0x0

    .line 54
    iput-object v0, p0, Ldce;->k:Lchv;

    .line 55
    .line 56
    :cond_0
    return-void
    .line 57
    .line 58
    .line 59
.end method

.method public final b(Lchv;)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Ldce;->i:Z

    .line 2
    .line 3
    const-string v1, "setActiveSource"

    .line 4
    .line 5
    const-string v2, "com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl"

    .line 6
    .line 7
    const-string v3, "CaptionsTeardownImpl.java"

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object p0, Ldce;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Llpe;

    .line 18
    .line 19
    const/16 p1, 0x7c

    .line 20
    .line 21
    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const-string p1, "CaptionsTeardown::setActiveSource(): Teardown module is not initialized!"

    .line 28
    .line 29
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iput-object p1, p0, Ldce;->c:Lchv;

    .line 34
    .line 35
    sget-object v0, Ldce;->a:Llph;

    .line 36
    .line 37
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Llpe;

    .line 42
    .line 43
    const/16 v5, 0x83

    .line 44
    .line 45
    invoke-interface {v4, v2, v1, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Llpe;

    .line 50
    .line 51
    const-string v5, "CaptionsTeardown::setActiveSource(): New source: %s is reported"

    .line 52
    .line 53
    invoke-interface {v4, v5, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iput-object p1, p0, Ldce;->k:Lchv;

    .line 59
    .line 60
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Llpe;

    .line 65
    .line 66
    const/16 v4, 0x88

    .line 67
    .line 68
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Llpe;

    .line 73
    .line 74
    const-string v1, "CaptionsTeardown::setActiveSource(): New source: %s is reported - cancelling timeout."

    .line 75
    .line 76
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-direct {p0}, Ldce;->f()V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_1
    iget-boolean p1, p0, Ldce;->j:Z

    .line 84
    .line 85
    if-nez p1, :cond_2

    .line 86
    .line 87
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Llpe;

    .line 92
    .line 93
    const/16 v0, 0x8d

    .line 94
    .line 95
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Llpe;

    .line 100
    .line 101
    const-string v0, "CaptionsTeardown::setActiveSource(): There is no active source and captions are not visible - setting the timeout"

    .line 102
    .line 103
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-direct {p0}, Ldce;->g()V

    .line 107
    .line 108
    .line 109
    :cond_2
    return-void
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

.method public final c(Z)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Ldce;->i:Z

    .line 2
    .line 3
    const-string v1, "setIsCaptionsVisible"

    .line 4
    .line 5
    const-string v2, "com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl"

    .line 6
    .line 7
    const-string v3, "CaptionsTeardownImpl.java"

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object p0, Ldce;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Llpe;

    .line 18
    .line 19
    const/16 p1, 0x62

    .line 20
    .line 21
    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const-string p1, "CaptionsTeardown::setIsCaptionsVisible(): Teardown module is not initialized!"

    .line 28
    .line 29
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iput-boolean p1, p0, Ldce;->j:Z

    .line 34
    .line 35
    sget-object v0, Ldce;->a:Llph;

    .line 36
    .line 37
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Llpe;

    .line 42
    .line 43
    const/16 v5, 0x69

    .line 44
    .line 45
    invoke-interface {v4, v2, v1, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Llpe;

    .line 50
    .line 51
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    const-string v6, "CaptionsTeardown::setIsCaptionsVisible(): New visibility: %s is reported"

    .line 56
    .line 57
    invoke-interface {v4, v6, v5}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Llpe;

    .line 67
    .line 68
    const/16 v0, 0x6e

    .line 69
    .line 70
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Llpe;

    .line 75
    .line 76
    const-string v0, "CaptionsTeardown::setIsCaptionsVisible(): Captions now visible"

    .line 77
    .line 78
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-direct {p0}, Ldce;->f()V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    iget-object p1, p0, Ldce;->c:Lchv;

    .line 86
    .line 87
    if-nez p1, :cond_2

    .line 88
    .line 89
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Llpe;

    .line 94
    .line 95
    const/16 v0, 0x71

    .line 96
    .line 97
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Llpe;

    .line 102
    .line 103
    const-string v0, "CaptionsTeardown::setIsCaptionsVisible(): Captions are not visible and there is no active audio stream; setting timeout"

    .line 104
    .line 105
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-direct {p0}, Ldce;->g()V

    .line 109
    .line 110
    .line 111
    :cond_2
    return-void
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

.method public final d(Lpac;)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Ldce;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    sget-object v0, Ldce;->a:Llph;

    .line 7
    .line 8
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Llpe;

    .line 13
    .line 14
    const-string v1, "initialize"

    .line 15
    .line 16
    const/16 v2, 0x56

    .line 17
    .line 18
    const-string v3, "com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl"

    .line 19
    .line 20
    const-string v4, "CaptionsTeardownImpl.java"

    .line 21
    .line 22
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llpe;

    .line 27
    .line 28
    const-string v1, "CaptionsTeardown::initialize(): CaptionsTeardown is initialized"

    .line 29
    .line 30
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Ldce;->m:Lpac;

    .line 34
    .line 35
    iget-object p1, p0, Ldce;->d:Landroid/content/Context;

    .line 36
    .line 37
    iget-object v0, p0, Ldce;->g:Landroid/content/BroadcastReceiver;

    .line 38
    .line 39
    new-instance v1, Landroid/content/IntentFilter;

    .line 40
    .line 41
    const-string v2, "android.intent.action.SCREEN_OFF"

    .line 42
    .line 43
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Ldce;->d:Landroid/content/Context;

    .line 50
    .line 51
    iget-object v0, p0, Ldce;->h:Landroid/content/BroadcastReceiver;

    .line 52
    .line 53
    new-instance v1, Landroid/content/IntentFilter;

    .line 54
    .line 55
    const-string v2, "android.intent.action.DOCK_EVENT"

    .line 56
    .line 57
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x1

    .line 64
    iput-boolean p1, p0, Ldce;->i:Z

    .line 65
    .line 66
    return-void
    .line 67
    .line 68
    .line 69
.end method

.method public final e()V
    .locals 5

    .line 1
    sget-object v0, Ldce;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "closeCaptions"

    .line 10
    .line 11
    const/16 v2, 0xd7

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl"

    .line 14
    .line 15
    const-string v4, "CaptionsTeardownImpl.java"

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
    const-string v1, "CaptionsTeardown::done(): CaptionsTeardown is closing Captions process..."

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Ldce;->m:Lpac;

    .line 29
    .line 30
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->d()V

    .line 35
    .line 36
    .line 37
    return-void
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
.end method
