.class public final synthetic Lctq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lctx;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lctx;I)V
    .locals 0

    .line 1
    iput p2, p0, Lctq;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lctq;->a:Lctx;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 5

    .line 1
    iget v0, p0, Lctq;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Ljava/util/Set;

    .line 6
    .line 7
    sget-object v0, Lctx;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Llpe;

    .line 14
    .line 15
    const-string v1, "maybeFetchTtsLangModels"

    .line 16
    .line 17
    const/16 v2, 0x127

    .line 18
    .line 19
    const-string v3, "com/google/android/apps/miphone/aiai/captions/resources/trigger/impl/CaptionsDownloadTriggerImpl"

    .line 20
    .line 21
    const-string v4, "CaptionsDownloadTriggerImpl.java"

    .line 22
    .line 23
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Llpe;

    .line 28
    .line 29
    iget-object p0, p0, Lctq;->a:Lctx;

    .line 30
    .line 31
    iget-object v1, p0, Lctx;->h:Lj$/util/Optional;

    .line 32
    .line 33
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 34
    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const-string v2, "CaptionsDownloadTriggerImpl::maybeFetchTtsLangModels(): Fetcher provided: %s"

    .line 42
    .line 43
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lctx;->h:Lj$/util/Optional;

    .line 47
    .line 48
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    const/4 v1, 0x0

    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    iget-object v0, p0, Lctx;->h:Lj$/util/Optional;

    .line 65
    .line 66
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-interface {v0, p1}, Ldgf;->a(Ljava/util/Set;)Lman;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    :goto_0
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v2, Lctq;

    .line 79
    .line 80
    invoke-direct {v2, p0, v1}, Lctq;-><init>(Lctx;I)V

    .line 81
    .line 82
    .line 83
    iget-object v1, p0, Lctx;->d:Lmaq;

    .line 84
    .line 85
    invoke-static {v0, v2, v1}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v1, Lctr;

    .line 90
    .line 91
    invoke-direct {v1, p1}, Lctr;-><init>(Ljava/util/Set;)V

    .line 92
    .line 93
    .line 94
    iget-object p0, p0, Lctx;->d:Lmaq;

    .line 95
    .line 96
    invoke-static {v0, v1, p0}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :cond_1
    check-cast p1, Ljava/lang/Boolean;

    .line 102
    .line 103
    iget-object p0, p0, Lctq;->a:Lctx;

    .line 104
    .line 105
    iget-object p0, p0, Lctx;->e:Lcrf;

    .line 106
    .line 107
    invoke-interface {p0}, Lcrf;->g()Lman;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0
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
