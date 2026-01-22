.class final Lcvq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lclw;


# instance fields
.field final synthetic a:Lcvs;


# direct methods
.method public constructor <init>(Lcvs;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcvq;->a:Lcvs;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final synthetic a()V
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

.method public final aY(Llgy;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcvq;->a:Lcvs;

    .line 2
    .line 3
    iget-object v0, v0, Lcvs;->q:Lcuf;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_1

    .line 8
    .line 9
    :cond_0
    invoke-static {p1}, Lclu;->a(Llgy;)Llhz;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    move-object v2, v0

    .line 14
    check-cast v2, Lcux;

    .line 15
    .line 16
    iget-object v3, v2, Lcux;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    invoke-virtual {v3, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Lcuo;

    .line 22
    .line 23
    invoke-direct {v3}, Lcuo;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v4, v2, Lcux;->h:Lmaq;

    .line 27
    .line 28
    invoke-interface {v4, v3}, Lmaq;->execute(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    sget-object v3, Lcvs;->a:Llph;

    .line 32
    .line 33
    invoke-virtual {v3}, Llns;->f()Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Llpe;

    .line 38
    .line 39
    const-string v4, "onLanguageStatesChanged"

    .line 40
    .line 41
    const/16 v5, 0x48d

    .line 42
    .line 43
    const-string v6, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl$OnRemoteLanguageManagerChangeListener"

    .line 44
    .line 45
    const-string v7, "CaptionsSessionImpl.java"

    .line 46
    .line 47
    invoke-interface {v3, v6, v4, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Llpe;

    .line 52
    .line 53
    const-string v4, "onLanguageStatesChanged(): Update available languages in CaptionsEventFuser."

    .line 54
    .line 55
    invoke-interface {v3, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v3, p0, Lcvq;->a:Lcvs;

    .line 59
    .line 60
    invoke-virtual {v3}, Lcvs;->P()Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_3

    .line 65
    .line 66
    invoke-virtual {v3}, Lcvs;->B()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-nez v3, :cond_3

    .line 71
    .line 72
    iget-object v3, p0, Lcvq;->a:Lcvs;

    .line 73
    .line 74
    new-instance v4, Lcvh;

    .line 75
    .line 76
    const/4 v5, 0x7

    .line 77
    invoke-direct {v4, v5}, Lcvh;-><init>(I)V

    .line 78
    .line 79
    .line 80
    iget-object v3, v3, Lcvs;->j:Lj$/util/Optional;

    .line 81
    .line 82
    invoke-virtual {v3, v4}, Lj$/util/Optional;->flatMap(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v3}, Lj$/util/Optional;->isPresent()Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_1

    .line 91
    .line 92
    invoke-virtual {v3}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-virtual {p1, v4}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    sget-object v4, Lcll;->d:Lcll;

    .line 101
    .line 102
    if-ne p1, v4, :cond_1

    .line 103
    .line 104
    invoke-static {v0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    new-instance p1, Lcvk;

    .line 108
    .line 109
    const/4 v2, 0x2

    .line 110
    invoke-direct {p1, v0, v2}, Lcvk;-><init>(Ljava/lang/Object;I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_1
    iget-object p1, p0, Lcvq;->a:Lcvs;

    .line 118
    .line 119
    iget p1, p1, Lcvs;->u:I

    .line 120
    .line 121
    if-eqz p1, :cond_2

    .line 122
    .line 123
    invoke-virtual {v1}, Llhz;->size()I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    iget-object v0, p0, Lcvq;->a:Lcvs;

    .line 128
    .line 129
    iget v0, v0, Lcvs;->u:I

    .line 130
    .line 131
    if-eq p1, v0, :cond_2

    .line 132
    .line 133
    iget-object p1, v2, Lcux;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 134
    .line 135
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    check-cast p1, Ljava/util/Locale;

    .line 140
    .line 141
    invoke-virtual {v2, p1}, Lcux;->i(Ljava/util/Locale;)V

    .line 142
    .line 143
    .line 144
    :cond_2
    :goto_0
    iget-object p0, p0, Lcvq;->a:Lcvs;

    .line 145
    .line 146
    invoke-virtual {v1}, Llhz;->size()I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    iput p1, p0, Lcvs;->u:I

    .line 151
    .line 152
    :cond_3
    :goto_1
    return-void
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

.method public final synthetic c(Z)V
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final d(Ljava/util/Locale;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcvq;->a:Lcvs;

    .line 2
    .line 3
    iget-object p0, p0, Lcvs;->c:Lcji;

    .line 4
    .line 5
    invoke-static {p0}, Lcvs;->Q(Lcji;)V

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
.end method

.method public final f()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcvq;->a:Lcvs;

    .line 2
    .line 3
    iget-object p0, p0, Lcvs;->c:Lcji;

    .line 4
    .line 5
    invoke-static {p0}, Lcvs;->Q(Lcji;)V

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
.end method

.method public final g()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcvq;->a:Lcvs;

    .line 2
    .line 3
    iget-object p0, p0, Lcvs;->c:Lcji;

    .line 4
    .line 5
    invoke-static {p0}, Lcvs;->Q(Lcji;)V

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
.end method

.method public final synthetic i()V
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

.method public final j(Ljava/util/Locale;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcvq;->a:Lcvs;

    .line 2
    .line 3
    iget-object v0, v0, Lcvs;->c:Lcji;

    .line 4
    .line 5
    invoke-interface {v0}, Lcji;->T()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcvq;->a:Lcvs;

    .line 12
    .line 13
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0, p1}, Lcuf;->i(Ljava/util/Locale;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lcvs;->a:Llph;

    .line 21
    .line 22
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Llpe;

    .line 27
    .line 28
    const-string p1, "onUserSelectedAudioLanguageChanged"

    .line 29
    .line 30
    const/16 v0, 0x47f

    .line 31
    .line 32
    const-string v1, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl$OnRemoteLanguageManagerChangeListener"

    .line 33
    .line 34
    const-string v2, "CaptionsSessionImpl.java"

    .line 35
    .line 36
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Llpe;

    .line 41
    .line 42
    const-string p1, "onUserSelectedAudioLanguageChanged(): Update locale in CaptionsEventFuser."

    .line 43
    .line 44
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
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

.method public final k(Lj$/util/Optional;Ldzi;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcvq;->a:Lcvs;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcvs;->O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lj$/util/Optional;->isPresent()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Ldzi;->b:Ldzi;

    .line 16
    .line 17
    if-ne p2, v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Ljava/util/Locale;

    .line 24
    .line 25
    iget-object p0, p0, Lcvq;->a:Lcvs;

    .line 26
    .line 27
    iput-object p1, p0, Lcvs;->s:Ljava/util/Locale;

    .line 28
    .line 29
    sget-object p2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-virtual {p0, p1}, Lcvs;->N(Z)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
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
