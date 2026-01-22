.class final Lcwx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lcuf;

.field final synthetic b:Lcxb;


# direct methods
.method public constructor <init>(Lcxb;Lcuf;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcwx;->a:Lcuf;

    .line 2
    .line 3
    iput-object p1, p0, Lcwx;->b:Lcxb;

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
    .locals 2

    .line 1
    new-instance v0, Lcug;

    .line 2
    .line 3
    const-string v1, "Failed to check if asr is running built in punctuations"

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcwx;->b:Lcxb;

    .line 9
    .line 10
    iget-object p0, p0, Lcxb;->g:Lcuh;

    .line 11
    .line 12
    invoke-interface {p0, v0}, Lcuh;->b(Lcug;)V

    .line 13
    .line 14
    .line 15
    return-void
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_2

    .line 8
    .line 9
    iget-object p1, p0, Lcwx;->a:Lcuf;

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Lcwe;

    .line 13
    .line 14
    iget-object v1, v0, Lcwe;->b:Lcji;

    .line 15
    .line 16
    invoke-interface {v1}, Lcji;->X()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget-object v1, v0, Lcwe;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v2, v1}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-object v0, v0, Lcwe;->s:Lj$/util/Optional;

    .line 37
    .line 38
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    :try_start_0
    move-object v0, p1

    .line 46
    check-cast v0, Lcwe;

    .line 47
    .line 48
    iget-object v0, v0, Lcwe;->e:Lcqm;

    .line 49
    .line 50
    invoke-interface {v0}, Lcqm;->a()Lcqn;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    move-object v1, p1

    .line 59
    check-cast v1, Lcwe;

    .line 60
    .line 61
    iput-object v0, v1, Lcwe;->s:Lj$/util/Optional;

    .line 62
    .line 63
    check-cast p1, Lcwe;

    .line 64
    .line 65
    iget-object p1, p1, Lcwe;->s:Lj$/util/Optional;

    .line 66
    .line 67
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p1}, Lcqn;->a()Lman;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance v0, Lcwd;

    .line 76
    .line 77
    invoke-direct {v0}, Lcwd;-><init>()V

    .line 78
    .line 79
    .line 80
    sget-object v1, Llzj;->a:Llzj;

    .line 81
    .line 82
    invoke-static {p1, v0, v1}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catch Lcql; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :catch_0
    move-exception p1

    .line 87
    move-object v6, p1

    .line 88
    sget-object p1, Lcwe;->a:Llph;

    .line 89
    .line 90
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-string v3, "activateExternalPunctuations"

    .line 95
    .line 96
    const/16 v4, 0x237

    .line 97
    .line 98
    const-string v1, "activateExternalPunctuations(): Failed to start punctuation session"

    .line 99
    .line 100
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl"

    .line 101
    .line 102
    const-string v5, "CaptionsEventFuserImpl.java"

    .line 103
    .line 104
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_1
    :goto_0
    sget-object p1, Lcwe;->a:Llph;

    .line 109
    .line 110
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Llpe;

    .line 115
    .line 116
    const-string v0, "activateExternalPunctuations"

    .line 117
    .line 118
    const/16 v1, 0x21f

    .line 119
    .line 120
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl"

    .line 121
    .line 122
    const-string v3, "CaptionsEventFuserImpl.java"

    .line 123
    .line 124
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Llpe;

    .line 129
    .line 130
    const-string v0, "activateExternalPunctuations(): conditions to start external punctuations are not met"

    .line 131
    .line 132
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :cond_2
    :goto_1
    iget-object p0, p0, Lcwx;->b:Lcxb;

    .line 136
    .line 137
    iget-object p0, p0, Lcxb;->l:Lcxa;

    .line 138
    .line 139
    invoke-virtual {p0}, Lcxa;->b()V

    .line 140
    .line 141
    .line 142
    return-void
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
