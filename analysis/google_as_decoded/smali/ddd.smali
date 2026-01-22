.class final Lddd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lcfd;

.field final synthetic b:Lddf;


# direct methods
.method public constructor <init>(Lddf;Lcfd;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lddd;->a:Lcfd;

    .line 2
    .line 3
    iput-object p1, p0, Lddd;->b:Lddf;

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
    sget-object p0, Lddf;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v3, "onFailure"

    .line 8
    .line 9
    const/16 v4, 0x18a

    .line 10
    .line 11
    const-string v1, "maybeStartCaptionsService(): components could not be updated."

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl$3"

    .line 14
    .line 15
    const-string v5, "CaptionsTriggerImpl.java"

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Lddd;->b:Lddf;

    .line 4
    .line 5
    iget-object p1, p1, Lddf;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {p1}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    iget-object p1, p0, Lddd;->b:Lddf;

    .line 14
    .line 15
    iget-object v0, p0, Lddd;->a:Lcfd;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lddf;->h(Lcfd;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v0, 0x0

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lddd;->b:Lddf;

    .line 25
    .line 26
    iget-object v1, p0, Lddd;->a:Lcfd;

    .line 27
    .line 28
    iget-object v1, v1, Lcfd;->b:Lchv;

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    invoke-virtual {p1, v1, v2}, Lddf;->i(Lchv;Z)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    iget-object p1, p0, Lddd;->b:Lddf;

    .line 38
    .line 39
    invoke-virtual {p1}, Lddf;->f()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move v2, v0

    .line 47
    :goto_0
    iget-object p1, p0, Lddd;->b:Lddf;

    .line 48
    .line 49
    iget-object v1, p0, Lddd;->a:Lcfd;

    .line 50
    .line 51
    iget-boolean v3, p1, Lddf;->m:Z

    .line 52
    .line 53
    invoke-virtual {p1, v2, v3, v1}, Lddf;->d(ZZLcfd;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object p0, p0, Lddd;->b:Lddf;

    .line 57
    .line 58
    new-instance p1, Ldda;

    .line 59
    .line 60
    invoke-direct {p1, p0, v0}, Ldda;-><init>(Lddf;I)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1}, Ldwy;->e(Ljava/lang/Runnable;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    sget-object p1, Lddf;->a:Llph;

    .line 68
    .line 69
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Llpe;

    .line 74
    .line 75
    const-string v0, "onSuccess"

    .line 76
    .line 77
    const/16 v1, 0x17e

    .line 78
    .line 79
    const-string v2, "com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl$3"

    .line 80
    .line 81
    const-string v3, "CaptionsTriggerImpl.java"

    .line 82
    .line 83
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Llpe;

    .line 88
    .line 89
    const-string v0, "maybeStartCaptionsService(): Missing draw overlays permission - updating components and stopping captions"

    .line 90
    .line 91
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lddd;->b:Lddf;

    .line 95
    .line 96
    iget-object p1, p1, Lddf;->k:Lcnt;

    .line 97
    .line 98
    invoke-interface {p1}, Lcnt;->A()V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lddd;->b:Lddf;

    .line 102
    .line 103
    iget-object p1, p1, Lddf;->j:Lcot;

    .line 104
    .line 105
    const-string v0, "Draw overlays permission was revoked."

    .line 106
    .line 107
    invoke-interface {p1, v0}, Lcot;->h(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iget-object p0, p0, Lddd;->b:Lddf;

    .line 111
    .line 112
    iget-object p0, p0, Lddf;->i:Lcic;

    .line 113
    .line 114
    invoke-interface {p0}, Lcic;->h()V

    .line 115
    .line 116
    .line 117
    return-void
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
