.class public final synthetic Ljqr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljqy;

.field public final synthetic b:Ljava/util/Locale;

.field public final synthetic c:Lmxu;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljqy;Ljava/util/Locale;Lmxu;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljqr;->a:Ljqy;

    .line 5
    .line 6
    iput-object p2, p0, Ljqr;->b:Ljava/util/Locale;

    .line 7
    .line 8
    iput-object p3, p0, Ljqr;->c:Lmxu;

    .line 9
    .line 10
    iput-object p4, p0, Ljqr;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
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
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 7

    .line 1
    check-cast p1, Llhz;

    .line 2
    .line 3
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Ljqo;

    .line 8
    .line 9
    iget-object v1, p0, Ljqr;->b:Ljava/util/Locale;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-direct {v0, v1, v2}, Ljqo;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget v0, Llgq;->d:I

    .line 20
    .line 21
    sget-object v0, Lled;->a:Lj$/util/stream/Collector;

    .line 22
    .line 23
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Llgq;

    .line 28
    .line 29
    invoke-virtual {p1}, Llgq;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const-string v3, "getMatchingPack"

    .line 34
    .line 35
    const-string v4, "com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl"

    .line 36
    .line 37
    const-string v5, "ModelManagerImpl.java"

    .line 38
    .line 39
    const-string v6, "ModelManagerImpl"

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-object p1, p0, Ljqr;->c:Lmxu;

    .line 44
    .line 45
    sget-object v0, Lmxu;->j:Lmxu;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lmxu;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_0

    .line 52
    .line 53
    iget-object p1, p0, Ljqr;->d:Ljava/lang/String;

    .line 54
    .line 55
    iget-object p0, p0, Ljqr;->a:Ljqy;

    .line 56
    .line 57
    sget-object v0, Ljqy;->a:Llob;

    .line 58
    .line 59
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sget-object v2, Llpi;->a:Llot;

    .line 64
    .line 65
    invoke-interface {v0, v2, v6}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Llnz;

    .line 70
    .line 71
    const/16 v2, 0x100

    .line 72
    .line 73
    invoke-interface {v0, v4, v3, v2, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Llnz;

    .line 78
    .line 79
    const-string v2, "Client requested application domain with no matching pack. Fallback to DEFAULT_CONTINUOUS."

    .line 80
    .line 81
    invoke-interface {v0, v2}, Llnz;->s(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    sget-object v0, Lmxu;->c:Lmxu;

    .line 85
    .line 86
    invoke-static {v0}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget-object v2, p0, Ljqy;->b:Ljqb;

    .line 91
    .line 92
    sget-object v3, Llmi;->a:Llmi;

    .line 93
    .line 94
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {v2, v0, v3, p1}, Ljqb;->a(Lkzi;Llhz;Lj$/util/Optional;)Lman;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance v0, Ljqn;

    .line 103
    .line 104
    invoke-direct {v0, v1}, Ljqn;-><init>(Ljava/util/Locale;)V

    .line 105
    .line 106
    .line 107
    iget-object p0, p0, Ljqy;->d:Lmar;

    .line 108
    .line 109
    invoke-static {p1, v0, p0}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    goto :goto_0

    .line 114
    :cond_0
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    goto :goto_0

    .line 123
    :cond_1
    invoke-virtual {p1}, Llgq;->size()I

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    if-le p0, v2, :cond_2

    .line 128
    .line 129
    sget-object p0, Ljqy;->a:Llob;

    .line 130
    .line 131
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    sget-object v0, Llpi;->a:Llot;

    .line 136
    .line 137
    invoke-interface {p0, v0, v6}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    check-cast p0, Llnz;

    .line 142
    .line 143
    const/16 v0, 0x122

    .line 144
    .line 145
    invoke-interface {p0, v4, v3, v0, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    check-cast p0, Llnz;

    .line 150
    .line 151
    const-string v0, "Client requested locale, applicationDomain and multiple matches were returned from LanguagePackChooser. This should be impossible, but proceeding with an arbitrarily-selected pack."

    .line 152
    .line 153
    invoke-interface {p0, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    :cond_2
    const/4 p0, 0x0

    .line 157
    invoke-virtual {p1, p0}, Llgq;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    check-cast p0, Ljkw;

    .line 162
    .line 163
    invoke-static {p0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    :goto_0
    return-object p0
    .line 172
    .line 173
    .line 174
.end method
