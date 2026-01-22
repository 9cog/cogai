.class public Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;
.super Lcrb;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public b:Landroid/content/Context;

.field public c:Lcrk;

.field public d:Lcot;

.field public e:Lcnt;

.field public f:Lcly;

.field private final g:Lcos;

.field private final h:Lcrj;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->a:Llph;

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
    .locals 1

    .line 1
    invoke-direct {p0}, Lcrb;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcqy;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcqy;-><init>(Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->g:Lcos;

    .line 10
    .line 11
    new-instance v0, Lcqz;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcqz;-><init>(Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->h:Lcrj;

    .line 17
    .line 18
    return-void
.end method

.method private final g()Lman;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->f:Lcly;

    .line 2
    .line 3
    invoke-interface {v0}, Lcly;->a()Lman;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcqx;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcqx;-><init>(Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Llzj;->a:Llzj;

    .line 17
    .line 18
    invoke-static {v0, v1, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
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


# virtual methods
.method public final a(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->b:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p1}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->b:Landroid/content/Context;

    .line 12
    .line 13
    const-string v0, "android.permission.RECORD_AUDIO"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->getQsTile()Landroid/service/quicksettings/Tile;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->a:Llph;

    .line 28
    .line 29
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    const-string p1, "updateTileFromManager"

    .line 36
    .line 37
    const/16 v0, 0xf6

    .line 38
    .line 39
    const-string v1, "com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService"

    .line 40
    .line 41
    const-string v2, "CaptionsTileService.java"

    .line 42
    .line 43
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Llpe;

    .line 48
    .line 49
    const-string p1, "updateTileFromManager(): service has no tile"

    .line 50
    .line 51
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->d:Lcot;

    .line 56
    .line 57
    invoke-interface {p0}, Lcot;->e()Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_1

    .line 62
    .line 63
    const/4 p0, 0x2

    .line 64
    invoke-virtual {p1, p0}, Landroid/service/quicksettings/Tile;->setState(I)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/4 p0, 0x1

    .line 69
    invoke-virtual {p1, p0}, Landroid/service/quicksettings/Tile;->setState(I)V

    .line 70
    .line 71
    .line 72
    :goto_0
    invoke-virtual {p1}, Landroid/service/quicksettings/Tile;->updateTile()V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->d()V

    .line 77
    .line 78
    .line 79
    return-void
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

.method public final d()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->getQsTile()Landroid/service/quicksettings/Tile;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Llpe;

    .line 14
    .line 15
    const-string v0, "setTileUnavailable"

    .line 16
    .line 17
    const/16 v1, 0xc3

    .line 18
    .line 19
    const-string v2, "com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService"

    .line 20
    .line 21
    const-string v3, "CaptionsTileService.java"

    .line 22
    .line 23
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Llpe;

    .line 28
    .line 29
    const-string v0, "setTileUnavailable(): service has no tile"

    .line 30
    .line 31
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, Landroid/service/quicksettings/Tile;->setState(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/service/quicksettings/Tile;->updateTile()V

    .line 40
    .line 41
    .line 42
    return-void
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

.method public final e()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->g()Lman;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcra;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcra;-><init>(Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;I)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Llzj;->a:Llzj;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 14
    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method

.method public final onClick()V
    .locals 5

    .line 1
    invoke-super {p0}, Lcrb;->onClick()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->a:Llph;

    .line 5
    .line 6
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Llpe;

    .line 11
    .line 12
    const-string v1, "onClick"

    .line 13
    .line 14
    const/16 v2, 0x93

    .line 15
    .line 16
    const-string v3, "com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService"

    .line 17
    .line 18
    const-string v4, "CaptionsTileService.java"

    .line 19
    .line 20
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Llpe;

    .line 25
    .line 26
    const-string v1, "QST::onClick(): User clicked Captions tile"

    .line 27
    .line 28
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->g()Lman;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lcra;

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-direct {v1, p0, v2}, Lcra;-><init>(Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;I)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Llzj;->a:Llzj;

    .line 42
    .line 43
    invoke-static {v0, v1, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 44
    .line 45
    .line 46
    return-void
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

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcrb;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->getQsTile()Landroid/service/quicksettings/Tile;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->a:Llph;

    .line 11
    .line 12
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Llpe;

    .line 17
    .line 18
    const-string p1, "refreshTileLabel"

    .line 19
    .line 20
    const/16 v0, 0xce

    .line 21
    .line 22
    const-string v1, "com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService"

    .line 23
    .line 24
    const-string v2, "CaptionsTileService.java"

    .line 25
    .line 26
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Llpe;

    .line 31
    .line 32
    const-string p1, "refreshTileLabel(): service has no tile"

    .line 33
    .line 34
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    const v0, 0x7f1300a1

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p1, p0}, Landroid/service/quicksettings/Tile;->setLabel(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/service/quicksettings/Tile;->updateTile()V

    .line 49
    .line 50
    .line 51
    return-void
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

.method public final onStartListening()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcrb;->onStartListening()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->e()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->d:Lcot;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->g:Lcos;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcot;->a(Lcos;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->c:Lcrk;

    .line 15
    .line 16
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->h:Lcrj;

    .line 17
    .line 18
    invoke-interface {v0, p0}, Lcrk;->f(Lcrj;)V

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

.method public final onStopListening()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcrb;->onStopListening()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->d:Lcot;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->g:Lcos;

    .line 7
    .line 8
    invoke-interface {v0, v1}, Lcot;->c(Lcos;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->c:Lcrk;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->h:Lcrj;

    .line 14
    .line 15
    invoke-interface {v0, p0}, Lcrk;->h(Lcrj;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onTileAdded()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcrb;->onTileAdded()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->e()V

    .line 5
    .line 6
    .line 7
    return-void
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
