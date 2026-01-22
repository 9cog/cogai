.class public final Lddt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcfc;
.implements Lddp;


# static fields
.field public static final b:Llph;

.field public static final c:Lchv;


# instance fields
.field public final d:Landroid/telecom/TelecomManager;

.field public e:Lcfa;

.field public volatile f:I

.field private final g:Lmaq;

.field private final h:Landroid/media/AudioManager;

.field private volatile i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lddt;->b:Llph;

    .line 4
    .line 5
    sget-object v0, Lchv;->b:Lchv;

    .line 6
    .line 7
    sput-object v0, Lddt;->c:Lchv;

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
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lddt;->i:Z

    .line 6
    .line 7
    const/4 v0, 0x7

    .line 8
    iput v0, p0, Lddt;->f:I

    .line 9
    .line 10
    iput-object p2, p0, Lddt;->g:Lmaq;

    .line 11
    .line 12
    const-class p2, Landroid/media/AudioManager;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Landroid/media/AudioManager;

    .line 19
    .line 20
    iput-object p2, p0, Lddt;->h:Landroid/media/AudioManager;

    .line 21
    .line 22
    const-class p2, Landroid/telecom/TelecomManager;

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Landroid/telecom/TelecomManager;

    .line 29
    .line 30
    iput-object p1, p0, Lddt;->d:Landroid/telecom/TelecomManager;

    .line 31
    .line 32
    return-void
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
.method public final a(I)V
    .locals 6

    .line 1
    sget-object v0, Lddt;->a:Llgq;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Llgq;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 12
    .line 13
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v3, "The state [%d] is not supported!"

    .line 18
    .line 19
    invoke-static {v2, v3, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget v0, p0, Lddt;->f:I

    .line 27
    .line 28
    const-string v1, "onNewCallState"

    .line 29
    .line 30
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/LocalInCallServiceSourceObserver"

    .line 31
    .line 32
    const-string v3, "LocalInCallServiceSourceObserver.java"

    .line 33
    .line 34
    if-ne p1, v0, :cond_0

    .line 35
    .line 36
    sget-object p1, Lddt;->b:Llph;

    .line 37
    .line 38
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Llpe;

    .line 43
    .line 44
    const/16 v0, 0x67

    .line 45
    .line 46
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Llpe;

    .line 51
    .line 52
    iget p0, p0, Lddt;->f:I

    .line 53
    .line 54
    const-string v0, "LocalInCallServiceSourceObserver.onNewCallState(): The state [%d] hasn\'t changed - skipping the event."

    .line 55
    .line 56
    invoke-interface {p1, v0, p0}, Llpe;->t(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_0
    iget v0, p0, Lddt;->f:I

    .line 61
    .line 62
    sget-object v4, Lddt;->b:Llph;

    .line 63
    .line 64
    invoke-virtual {v4}, Llns;->e()Lloq;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    check-cast v4, Llpe;

    .line 69
    .line 70
    const/16 v5, 0x6f

    .line 71
    .line 72
    invoke-interface {v4, v2, v1, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Llpe;

    .line 77
    .line 78
    iget-boolean v2, p0, Lddt;->i:Z

    .line 79
    .line 80
    const-string v3, "LocalInCallServiceSourceObserver.setCurrentCallState(): New call state is set to: %d. Started: %s"

    .line 81
    .line 82
    invoke-interface {v1, v3, p1, v2}, Llpe;->A(Ljava/lang/String;IZ)V

    .line 83
    .line 84
    .line 85
    iput p1, p0, Lddt;->f:I

    .line 86
    .line 87
    iget-boolean p1, p0, Lddt;->i:Z

    .line 88
    .line 89
    if-eqz p1, :cond_1

    .line 90
    .line 91
    iget-object p1, p0, Lddt;->g:Lmaq;

    .line 92
    .line 93
    new-instance v1, Ldds;

    .line 94
    .line 95
    invoke-direct {v1, p0, v0}, Ldds;-><init>(Lddt;I)V

    .line 96
    .line 97
    .line 98
    invoke-interface {p1, v1}, Lmaq;->execute(Ljava/lang/Runnable;)V

    .line 99
    .line 100
    .line 101
    :cond_1
    return-void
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

.method public final synthetic b()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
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

.method public final synthetic c()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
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

.method public final d()I
    .locals 1

    .line 1
    iget-object p0, p0, Lddt;->h:Landroid/media/AudioManager;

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

.method public final f()V
    .locals 5

    .line 1
    sget-object v0, Lddt;->b:Llph;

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
    const/16 v2, 0x4b

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/LocalInCallServiceSourceObserver"

    .line 14
    .line 15
    const-string v4, "LocalInCallServiceSourceObserver.java"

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
    iget-boolean v1, p0, Lddt;->i:Z

    .line 24
    .line 25
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "LocalInCallServiceSourceObserver.destroy(): Stop listening to call events. Started: %s"

    .line 30
    .line 31
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-boolean v0, p0, Lddt;->i:Z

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

.method public final g(Lcfa;)V
    .locals 5

    .line 1
    sget-object v0, Lddt;->b:Llph;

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
    const/16 v2, 0x34

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/LocalInCallServiceSourceObserver"

    .line 14
    .line 15
    const-string v4, "LocalInCallServiceSourceObserver.java"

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
    const-string v1, "LocalInCallServiceSourceObserver.start(): Start listening to call events"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lddt;->e:Lcfa;

    .line 29
    .line 30
    invoke-virtual {p0}, Lddt;->h()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0}, Lddt;->d()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    sget-object v2, Lddt;->c:Lchv;

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-interface {p1, v0, v1, v2, v3}, Lcfa;->b(Lj$/util/Optional;ILchv;I)V

    .line 48
    .line 49
    .line 50
    :cond_0
    const/4 p1, 0x1

    .line 51
    iput-boolean p1, p0, Lddt;->i:Z

    .line 52
    .line 53
    return-void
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

.method public final h()Z
    .locals 1

    .line 1
    iget p0, p0, Lddt;->f:I

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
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
