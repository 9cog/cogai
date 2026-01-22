.class public final synthetic Ldds;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lddt;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lddt;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldds;->a:Lddt;

    .line 5
    .line 6
    iput p2, p0, Ldds;->b:I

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
    .locals 7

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
    const/16 v1, 0x79

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/LocalInCallServiceSourceObserver"

    .line 12
    .line 13
    const-string v3, "onNewCallState"

    .line 14
    .line 15
    const-string v4, "LocalInCallServiceSourceObserver.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    iget-object v1, p0, Ldds;->a:Lddt;

    .line 24
    .line 25
    iget v5, v1, Lddt;->f:I

    .line 26
    .line 27
    iget p0, p0, Ldds;->b:I

    .line 28
    .line 29
    const-string v6, "LocalInCallServiceSourceObserver.onNewCallState(): New state: %d. Current state: %d."

    .line 30
    .line 31
    invoke-interface {v0, v6, v5, p0}, Llpe;->x(Ljava/lang/String;II)V

    .line 32
    .line 33
    .line 34
    iget v0, v1, Lddt;->f:I

    .line 35
    .line 36
    const/4 v5, 0x4

    .line 37
    if-eq v0, v5, :cond_2

    .line 38
    .line 39
    const/4 v6, 0x7

    .line 40
    if-eq v0, v6, :cond_0

    .line 41
    .line 42
    sget-object p0, Lddt;->b:Llph;

    .line 43
    .line 44
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Llpe;

    .line 49
    .line 50
    const/16 v0, 0x8c

    .line 51
    .line 52
    invoke-interface {p0, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Llpe;

    .line 57
    .line 58
    iget v0, v1, Lddt;->f:I

    .line 59
    .line 60
    const-string v1, "LocalInCallServiceSourceObserver.onNewCallState(): Call state: %d is not handled."

    .line 61
    .line 62
    invoke-interface {p0, v1, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_0
    if-ne p0, v5, :cond_1

    .line 67
    .line 68
    iget-object p0, v1, Lddt;->e:Lcfa;

    .line 69
    .line 70
    invoke-interface {p0}, Lcfa;->e()V

    .line 71
    .line 72
    .line 73
    :cond_1
    return-void

    .line 74
    :cond_2
    iget-object p0, v1, Lddt;->e:Lcfa;

    .line 75
    .line 76
    iget-object v0, v1, Lddt;->d:Landroid/telecom/TelecomManager;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/telecom/TelecomManager;->getDefaultDialerPackage()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v1}, Lddt;->d()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    sget-object v2, Lddt;->c:Lchv;

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    invoke-interface {p0, v0, v1, v2, v3}, Lcfa;->b(Lj$/util/Optional;ILchv;I)V

    .line 94
    .line 95
    .line 96
    return-void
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
