.class public Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;
.super Lccp;
.source "PG"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# static fields
.field public static final a:Llph;


# instance fields
.field private A:Lj$/util/Optional;

.field public b:Landroid/content/Context;

.field public c:Ldhw;

.field public d:Lcrk;

.field public e:Lcfb;

.field public f:Ldca;

.field public g:Lcic;

.field public h:Lcot;

.field public i:Lcha;

.field public j:Lj$/util/Optional;

.field public k:Lcji;

.field public l:Lj$/util/Optional;

.field public m:Lcpc;

.field public n:Lmar;

.field public o:Leqg;

.field public p:Lcxn;

.field public q:Lcxm;

.field public r:Landroid/view/accessibility/CaptioningManager;

.field public s:Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;

.field public t:Landroid/content/BroadcastReceiver;

.field public final u:Lchv;

.field public final v:Lj$/util/Optional;

.field public w:Licw;

.field public x:Lfhq;

.field public final y:Lpac;

.field public z:Lpac;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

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

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lccp;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lpac;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->y:Lpac;

    .line 11
    .line 12
    sget-object v0, Lchv;->a:Lchv;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->u:Lchv;

    .line 15
    .line 16
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->v:Lj$/util/Optional;

    .line 21
    .line 22
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->A:Lj$/util/Optional;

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
.method public final declared-synchronized a()Lj$/util/Optional;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->A:Lj$/util/Optional;

    .line 3
    .line 4
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->j:Lj$/util/Optional;

    .line 11
    .line 12
    new-instance v1, Lcbx;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcbx;-><init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->A:Lj$/util/Optional;

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->A:Lj$/util/Optional;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw v0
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

.method public final d()V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->p:Lcxn;

    .line 2
    .line 3
    sget-object v0, Lcxv;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Llpe;

    .line 10
    .line 11
    const-string v1, "unbindSelf"

    .line 12
    .line 13
    const/16 v2, 0x40

    .line 14
    .line 15
    const-string v3, "com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl"

    .line 16
    .line 17
    const-string v4, "SessionServiceBinderImpl.java"

    .line 18
    .line 19
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Llpe;

    .line 24
    .line 25
    const-string v1, "SessionServiceBinder::unbindSelf(). Unbinding..."

    .line 26
    .line 27
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    check-cast p0, Lcxv;

    .line 31
    .line 32
    iget-object v0, p0, Lcxv;->c:Ljava/util/concurrent/Executor;

    .line 33
    .line 34
    new-instance v1, Lcxr;

    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    invoke-direct {v1, p0, v2}, Lcxr;-><init>(Lcxv;I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 41
    .line 42
    .line 43
    return-void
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

.method protected final dump(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p1, "CAPTIONS SERVICE (dumpsys service com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService)"

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "  Active Audio Source: "

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->u:Lchv;

    .line 12
    .line 13
    invoke-virtual {p0}, Lchv;->name()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p2, p0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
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

.method public final e(Landroid/view/accessibility/CaptioningManager;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/accessibility/CaptioningManager;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "updateInitialCaptioningSettings"

    .line 6
    .line 7
    const-string v2, "com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService"

    .line 8
    .line 9
    const-string v3, "CaptionsForegroundService.java"

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget p1, Lus;->a:I

    .line 14
    .line 15
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Llpe;

    .line 22
    .line 23
    const/16 v0, 0x180

    .line 24
    .line 25
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Llpe;

    .line 30
    .line 31
    const-string v0, "setupCaptioningManager(): User disabled captions in Settings -> Accessibility -> Captions preference, unsetting custom style"

    .line 32
    .line 33
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->c:Ldhw;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-interface {p1, v0}, Ldhw;->b(Landroid/view/accessibility/CaptioningManager$CaptionStyle;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->c:Ldhw;

    .line 43
    .line 44
    invoke-interface {p0, v0}, Ldhw;->e(Ljava/lang/Float;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 49
    .line 50
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Llpe;

    .line 55
    .line 56
    const/16 v4, 0x17a

    .line 57
    .line 58
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Llpe;

    .line 63
    .line 64
    const-string v1, "setupCaptioningManager(): Captioning manager enabled, or running in backward-compatible mode. Setting custom caption style"

    .line 65
    .line 66
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->c:Ldhw;

    .line 70
    .line 71
    invoke-virtual {p1}, Landroid/view/accessibility/CaptioningManager;->getUserStyle()Landroid/view/accessibility/CaptioningManager$CaptionStyle;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {v0, v1}, Ldhw;->b(Landroid/view/accessibility/CaptioningManager$CaptionStyle;)V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->c:Ldhw;

    .line 79
    .line 80
    invoke-virtual {p1}, Landroid/view/accessibility/CaptioningManager;->getFontScale()F

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-interface {p0, p1}, Ldhw;->e(Ljava/lang/Float;)V

    .line 89
    .line 90
    .line 91
    return-void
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

.method public final f(ZZLjava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a()Lj$/util/Optional;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcby;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, Lcby;-><init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;ZZ)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "Trying to update call captions state in preferences but updater optional was unexpectedly empty"

    .line 17
    .line 18
    invoke-direct {p2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p2}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1, p2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lman;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->i:Lcha;

    .line 32
    .line 33
    new-instance p2, Lcbz;

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    invoke-direct {p2, p3, v0}, Lcbz;-><init>(Ljava/lang/Runnable;I)V

    .line 37
    .line 38
    .line 39
    new-instance v0, Lcbz;

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-direct {v0, p3, v1}, Lcbz;-><init>(Ljava/lang/Runnable;I)V

    .line 43
    .line 44
    .line 45
    const-string p3, "CaptionsForegroundService::updateMultiprocessPrefsForDialogChoice()"

    .line 46
    .line 47
    invoke-virtual {p0, p1, p3, p2, v0}, Lcha;->a(Lman;Ljava/lang/String;Ljava/util/function/Consumer;Ljava/util/function/Consumer;)V

    .line 48
    .line 49
    .line 50
    return-void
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

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 6

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    const/16 v2, 0xfd

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService"

    .line 12
    .line 13
    const-string v4, "onBind"

    .line 14
    .line 15
    const-string v5, "CaptionsForegroundService.java"

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    const-string v2, "CaptionsForegroundService::onBind(). Service is being bound."

    .line 24
    .line 25
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-super {p0, p1}, Lccp;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->k:Lcji;

    .line 32
    .line 33
    invoke-interface {p1}, Lcji;->ah()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    sget-object p1, Lchw;->d:Llgy;

    .line 40
    .line 41
    new-instance v1, Lcce;

    .line 42
    .line 43
    invoke-direct {v1, p0}, Lcce;-><init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1, v1}, Lj$/util/Map$-EL;->forEach(Ljava/util/Map;Ljava/util/function/BiConsumer;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->p:Lcxn;

    .line 50
    .line 51
    check-cast p1, Lcxv;

    .line 52
    .line 53
    iget-object p1, p1, Lcxv;->f:Landroid/content/pm/PackageManager;

    .line 54
    .line 55
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-virtual {p1, v1}, Landroid/content/pm/PackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    invoke-static {p1}, Lj$/util/DesugarArrays;->stream([Ljava/lang/Object;)Lj$/util/stream/Stream;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    new-instance v1, Lcxu;

    .line 70
    .line 71
    invoke-direct {v1}, Lcxu;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1, v1}, Lj$/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_1

    .line 79
    .line 80
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->p:Lcxn;

    .line 81
    .line 82
    return-object p0

    .line 83
    :cond_1
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    check-cast p0, Llpe;

    .line 88
    .line 89
    const/16 p1, 0x105

    .line 90
    .line 91
    invoke-interface {p0, v3, v4, p1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    check-cast p0, Llpe;

    .line 96
    .line 97
    const-string p1, "CaptionsForegroundService::onBind(). The client is not allowed to bind!"

    .line 98
    .line 99
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const/4 p0, 0x0

    .line 103
    return-object p0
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

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->o:Leqg;

    .line 2
    .line 3
    const-string v1, "CaptionsForegroundService"

    .line 4
    .line 5
    const-string v2, "onConfigurationChanged"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lccd;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, Lccd;-><init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;Landroid/content/res/Configuration;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Lccp;->onCreate()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->o:Leqg;

    .line 5
    .line 6
    const-string v1, "CaptionsForegroundService"

    .line 7
    .line 8
    const-string v2, "onCreate"

    .line 9
    .line 10
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    new-instance v1, Lccg;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lccg;-><init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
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

.method public final onDestroy()V
    .locals 3

    .line 1
    invoke-super {p0}, Lccp;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->o:Leqg;

    .line 5
    .line 6
    const-string v1, "CaptionsForegroundService"

    .line 7
    .line 8
    const-string v2, "onDestroy"

    .line 9
    .line 10
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    new-instance v1, Lcck;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v1, p0, v2}, Lcck;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    return-void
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

.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Lchw;->d:Llgy;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Llgy;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lchw;->d:Llgy;

    .line 10
    .line 11
    invoke-virtual {v0, p2}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-interface {p1, p2, v0}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a()Lj$/util/Optional;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lccb;

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-direct {v1, p2, p1, v2}, Lccb;-><init>(Ljava/lang/String;ZI)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string v0, "Trying to set the user settings in preferences but updater optional was unexpectedly empty"

    .line 42
    .line 43
    invoke-direct {p2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p2}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p1, p2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lman;

    .line 55
    .line 56
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->i:Lcha;

    .line 57
    .line 58
    new-instance p2, Lccc;

    .line 59
    .line 60
    invoke-direct {p2, v2}, Lccc;-><init>(I)V

    .line 61
    .line 62
    .line 63
    new-instance v0, Lccc;

    .line 64
    .line 65
    const/4 v1, 0x2

    .line 66
    invoke-direct {v0, v1}, Lccc;-><init>(I)V

    .line 67
    .line 68
    .line 69
    const-string v1, "CaptionsForegroundService::internalSetBooleanFuture()"

    .line 70
    .line 71
    invoke-virtual {p0, p1, v1, p2, v0}, Lcha;->a(Lman;Ljava/lang/String;Ljava/util/function/Consumer;Ljava/util/function/Consumer;)V

    .line 72
    .line 73
    .line 74
    :cond_0
    return-void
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
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method
