.class public final Lcra;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcra;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lcra;->a:Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    iget p0, p0, Lcra;->b:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->a:Llph;

    .line 6
    .line 7
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v3, "onFailure"

    .line 12
    .line 13
    const/16 v4, 0xa5

    .line 14
    .line 15
    const-string v1, "QST::onClick(): resource manager init failed"

    .line 16
    .line 17
    const-string v2, "com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService$3"

    .line 18
    .line 19
    const-string v5, "CaptionsTileService.java"

    .line 20
    .line 21
    move-object v6, p1

    .line 22
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->a:Llph;

    .line 27
    .line 28
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v3, "onFailure"

    .line 33
    .line 34
    const/16 v4, 0xe4

    .line 35
    .line 36
    const-string v1, "QST::refreshTileState(): resource manager init failed"

    .line 37
    .line 38
    const-string v2, "com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService$4"

    .line 39
    .line 40
    const-string v5, "CaptionsTileService.java"

    .line 41
    .line 42
    move-object v6, p1

    .line 43
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget v0, p0, Lcra;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const-string v0, "CaptionsTileService.java"

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lcra;->a:Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;

    .line 16
    .line 17
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->d:Lcot;

    .line 18
    .line 19
    invoke-interface {p1}, Lcot;->e()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    xor-int/lit8 v1, p1, 0x1

    .line 24
    .line 25
    sget-object v2, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->a:Llph;

    .line 26
    .line 27
    invoke-virtual {v2}, Llns;->c()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Llpe;

    .line 32
    .line 33
    const-string v3, "toggleState"

    .line 34
    .line 35
    const/16 v4, 0xb5

    .line 36
    .line 37
    const-string v5, "com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService"

    .line 38
    .line 39
    invoke-interface {v2, v5, v3, v4, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Llpe;

    .line 44
    .line 45
    const-string v2, "QST::toggleState(): Setting captions enabled to %s"

    .line 46
    .line 47
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v0, v2, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->d:Lcot;

    .line 55
    .line 56
    const-string v2, "Quick setting tile clicked"

    .line 57
    .line 58
    invoke-interface {v0, v1, v2}, Lcot;->g(ZLjava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->e()V

    .line 62
    .line 63
    .line 64
    const/4 v0, 0x2

    .line 65
    if-nez p1, :cond_0

    .line 66
    .line 67
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->e:Lcnt;

    .line 68
    .line 69
    invoke-interface {p0, v0}, Lcnt;->b(I)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_0
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->e:Lcnt;

    .line 74
    .line 75
    invoke-interface {p0, v0}, Lcnt;->h(I)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_1
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->a:Llph;

    .line 80
    .line 81
    invoke-virtual {p1}, Llns;->c()Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Llpe;

    .line 86
    .line 87
    const-string v1, "onSuccess"

    .line 88
    .line 89
    const/16 v2, 0x9f

    .line 90
    .line 91
    const-string v3, "com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService$3"

    .line 92
    .line 93
    invoke-interface {p1, v3, v1, v2, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Llpe;

    .line 98
    .line 99
    const-string v0, "QST::onClick(): model does not exist"

    .line 100
    .line 101
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, Lcra;->a:Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;

    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->d()V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_2
    check-cast p1, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    iget-object p0, p0, Lcra;->a:Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;

    .line 117
    .line 118
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;->a(Z)V

    .line 119
    .line 120
    .line 121
    return-void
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
