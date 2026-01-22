.class public final Lagc;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Lagp;

.field public final b:Laht;

.field public final c:Ljava/util/Map;

.field public final d:Ljava/util/concurrent/locks/ReentrantLock;

.field public final e:Lofi;

.field public final f:Lofi;

.field public final g:Ljava/lang/Object;

.field public h:Lws;

.field private final i:Ljava/util/Map;

.field private final j:Ljava/util/Map;

.field private final k:[Ljava/lang/String;


# direct methods
.method public varargs constructor <init>(Lagp;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lagc;->a:Lagp;

    .line 5
    .line 6
    iput-object p2, p0, Lagc;->i:Ljava/util/Map;

    .line 7
    .line 8
    iput-object p3, p0, Lagc;->j:Ljava/util/Map;

    .line 9
    .line 10
    iput-object p4, p0, Lagc;->k:[Ljava/lang/String;

    .line 11
    .line 12
    new-instance v6, Laht;

    .line 13
    .line 14
    new-instance v5, Lafz;

    .line 15
    .line 16
    invoke-direct {v5, p0}, Lafz;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    move-object v0, v6

    .line 20
    move-object v1, p1

    .line 21
    move-object v2, p2

    .line 22
    move-object v3, p3

    .line 23
    move-object v4, p4

    .line 24
    invoke-direct/range {v0 .. v5}, Laht;-><init>(Lagp;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Loft;)V

    .line 25
    .line 26
    .line 27
    iput-object v6, p0, Lagc;->b:Laht;

    .line 28
    .line 29
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lagc;->c:Ljava/util/Map;

    .line 35
    .line 36
    new-instance p1, Ljava/util/concurrent/locks/ReentrantLock;

    .line 37
    .line 38
    invoke-direct {p1}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lagc;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 42
    .line 43
    new-instance p1, Laga;

    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    invoke-direct {p1, p2}, Laga;-><init>(I)V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lagc;->e:Lofi;

    .line 50
    .line 51
    new-instance p1, Laga;

    .line 52
    .line 53
    const/4 p2, 0x1

    .line 54
    invoke-direct {p1, p2}, Laga;-><init>(I)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lagc;->f:Lofi;

    .line 58
    .line 59
    new-instance p1, Ljava/util/IdentityHashMap;

    .line 60
    .line 61
    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-static {p1}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const-string p2, "newSetFromMap(IdentityHashMap())"

    .line 69
    .line 70
    invoke-static {p1, p2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    new-instance p1, Ljava/lang/Object;

    .line 74
    .line 75
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Lagc;->g:Ljava/lang/Object;

    .line 79
    .line 80
    new-instance p1, Lafy;

    .line 81
    .line 82
    invoke-direct {p1, p0}, Lafy;-><init>(Lagc;)V

    .line 83
    .line 84
    .line 85
    iput-object p1, v6, Laht;->e:Lofi;

    .line 86
    .line 87
    return-void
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
.method public final a(Loei;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lagc;->a:Lagp;

    .line 2
    .line 3
    invoke-virtual {v0}, Lagp;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lagc;->a:Lagp;

    .line 10
    .line 11
    invoke-virtual {v0}, Lagp;->v()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, Lagc;->b:Laht;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Laht;->e(Loei;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p1, Loeq;->a:Loeq;

    .line 24
    .line 25
    if-ne p0, p1, :cond_1

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    sget-object p0, Locn;->a:Locn;

    .line 29
    .line 30
    return-object p0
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
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lagc;->b:Laht;

    .line 2
    .line 3
    iget-object v1, p0, Lagc;->e:Lofi;

    .line 4
    .line 5
    iget-object p0, p0, Lagc;->f:Lofi;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p0}, Laht;->f(Lofi;Lofi;)V

    .line 8
    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
