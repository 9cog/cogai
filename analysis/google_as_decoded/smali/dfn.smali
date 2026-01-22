.class final Ldfn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lclw;


# instance fields
.field final synthetic a:Ldfr;


# direct methods
.method public constructor <init>(Ldfr;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldfn;->a:Ldfr;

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

.method public final synthetic aY(Llgy;)V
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
    .locals 3

    .line 1
    iget-object p0, p0, Ldfn;->a:Ldfr;

    .line 2
    .line 3
    iget-object p0, p0, Ldfr;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Ldfr;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Llpe;

    .line 15
    .line 16
    const-string p1, "onDestinationLanguageChanged"

    .line 17
    .line 18
    const/16 v0, 0x1de

    .line 19
    .line 20
    const-string v1, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$3"

    .line 21
    .line 22
    const-string v2, "CallSessionImpl.java"

    .line 23
    .line 24
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Llpe;

    .line 29
    .line 30
    const-string p1, "onDestinationLanguageChanged(): updated destination language."

    .line 31
    .line 32
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void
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
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-object p0, p0, Ldfn;->a:Ldfr;

    .line 2
    .line 3
    iget-object p0, p0, Ldfr;->r:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Ldfr;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Llpe;

    .line 16
    .line 17
    const-string v0, "onTranslateActivated"

    .line 18
    .line 19
    const/16 v1, 0x1e4

    .line 20
    .line 21
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$3"

    .line 22
    .line 23
    const-string v3, "CallSessionImpl.java"

    .line 24
    .line 25
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llpe;

    .line 30
    .line 31
    const-string v0, "onTranslateActivated(): translate was enabled."

    .line 32
    .line 33
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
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

.method public final g()V
    .locals 4

    .line 1
    iget-object p0, p0, Ldfn;->a:Ldfr;

    .line 2
    .line 3
    iget-object p0, p0, Ldfr;->r:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Ldfr;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Llpe;

    .line 16
    .line 17
    const-string v0, "onTranslateDeactivated"

    .line 18
    .line 19
    const/16 v1, 0x1ea

    .line 20
    .line 21
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$3"

    .line 22
    .line 23
    const-string v3, "CallSessionImpl.java"

    .line 24
    .line 25
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llpe;

    .line 30
    .line 31
    const-string v0, "onTranslateDeactivated(): translate was disabled."

    .line 32
    .line 33
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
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
    iget-object v0, p0, Ldfn;->a:Ldfr;

    .line 2
    .line 3
    iget-boolean v1, v0, Ldfr;->h:Z

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v0, v0, Ldfr;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/Locale;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p0, p0, Ldfn;->a:Ldfr;

    .line 23
    .line 24
    iget-object p0, p0, Ldfr;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Ldfr;->a:Llph;

    .line 30
    .line 31
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Llpe;

    .line 36
    .line 37
    const-string p1, "onUserSelectedAudioLanguageChanged"

    .line 38
    .line 39
    const/16 v0, 0x1c6

    .line 40
    .line 41
    const-string v1, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$3"

    .line 42
    .line 43
    const-string v2, "CallSessionImpl.java"

    .line 44
    .line 45
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Llpe;

    .line 50
    .line 51
    const-string p1, "onUserSelectedAudioLanguageChanged(): active language changed."

    .line 52
    .line 53
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_0
    return-void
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
    .locals 5

    .line 1
    invoke-virtual {p1}, Lj$/util/Optional;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Ldfn;->a:Ldfr;

    .line 8
    .line 9
    iget-object v0, v0, Ldfr;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/Locale;

    .line 16
    .line 17
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget-object v0, Ldfr;->a:Llph;

    .line 29
    .line 30
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Llpe;

    .line 35
    .line 36
    const-string v1, "onDetectedAudioLanguageChanged"

    .line 37
    .line 38
    const/16 v2, 0x1d2

    .line 39
    .line 40
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$3"

    .line 41
    .line 42
    const-string v4, "CallSessionImpl.java"

    .line 43
    .line 44
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Llpe;

    .line 49
    .line 50
    const-string v1, "CallSessionImpl::onDetectedAudioLanguageChanged(): Detected: %s, switch %s"

    .line 51
    .line 52
    invoke-interface {v0, v1, p1, p2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object v0, Ldzi;->b:Ldzi;

    .line 56
    .line 57
    if-eq p2, v0, :cond_1

    .line 58
    .line 59
    sget-object v0, Ldzi;->f:Ldzi;

    .line 60
    .line 61
    if-ne p2, v0, :cond_2

    .line 62
    .line 63
    :cond_1
    iget-object p0, p0, Ldfn;->a:Ldfr;

    .line 64
    .line 65
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Ljava/util/Locale;

    .line 70
    .line 71
    iget-object p0, p0, Ldfr;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    :goto_0
    return-void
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
