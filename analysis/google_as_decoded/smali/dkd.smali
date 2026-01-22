.class public final Ldkd;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lcrk;

.field public final c:Ljava/util/concurrent/ScheduledExecutorService;

.field public final d:Labl;

.field public final e:Labl;

.field public final f:Labl;

.field public final g:Labl;

.field public final h:Labl;

.field public final i:Labl;

.field public final j:Labl;

.field public final k:Labl;

.field public final l:Labl;

.field public final m:Labl;

.field public final n:Labl;

.field public final o:Labl;

.field public final p:Labl;

.field public final q:Labl;

.field public final r:Lcpf;

.field private final s:Lcnt;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldkd;->a:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Lcpc;Lcnt;Lcrk;Ljava/util/concurrent/ScheduledExecutorService;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Labl;

    .line 5
    .line 6
    sget-object v1, Ldkc;->a:Ldkc;

    .line 7
    .line 8
    invoke-direct {v0, v1}, Labl;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Ldkd;->d:Labl;

    .line 12
    .line 13
    new-instance v0, Labl;

    .line 14
    .line 15
    sget-object v1, Ldkc;->a:Ldkc;

    .line 16
    .line 17
    invoke-direct {v0, v1}, Labl;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Ldkd;->e:Labl;

    .line 21
    .line 22
    new-instance v0, Labl;

    .line 23
    .line 24
    sget-object v1, Ldkb;->a:Ldkb;

    .line 25
    .line 26
    invoke-direct {v0, v1}, Labl;-><init>(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Ldkd;->f:Labl;

    .line 30
    .line 31
    new-instance v0, Labl;

    .line 32
    .line 33
    invoke-direct {v0}, Labl;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Ldkd;->g:Labl;

    .line 37
    .line 38
    new-instance v0, Labl;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-direct {v0, v1}, Labl;-><init>(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Ldkd;->h:Labl;

    .line 49
    .line 50
    new-instance v0, Labl;

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-direct {v0, v2}, Labl;-><init>(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, Ldkd;->i:Labl;

    .line 57
    .line 58
    new-instance v0, Labl;

    .line 59
    .line 60
    invoke-direct {v0, v2}, Labl;-><init>(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Ldkd;->j:Labl;

    .line 64
    .line 65
    new-instance v0, Labl;

    .line 66
    .line 67
    invoke-direct {v0}, Labl;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, Ldkd;->k:Labl;

    .line 71
    .line 72
    new-instance v2, Labl;

    .line 73
    .line 74
    invoke-direct {v2}, Labl;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object v2, p0, Ldkd;->l:Labl;

    .line 78
    .line 79
    new-instance v3, Labl;

    .line 80
    .line 81
    invoke-direct {v3}, Labl;-><init>()V

    .line 82
    .line 83
    .line 84
    iput-object v3, p0, Ldkd;->m:Labl;

    .line 85
    .line 86
    new-instance v4, Labl;

    .line 87
    .line 88
    invoke-direct {v4}, Labl;-><init>()V

    .line 89
    .line 90
    .line 91
    iput-object v4, p0, Ldkd;->n:Labl;

    .line 92
    .line 93
    new-instance v5, Labl;

    .line 94
    .line 95
    invoke-direct {v5}, Labl;-><init>()V

    .line 96
    .line 97
    .line 98
    iput-object v5, p0, Ldkd;->o:Labl;

    .line 99
    .line 100
    new-instance v6, Labl;

    .line 101
    .line 102
    invoke-direct {v6}, Labl;-><init>()V

    .line 103
    .line 104
    .line 105
    iput-object v6, p0, Ldkd;->p:Labl;

    .line 106
    .line 107
    new-instance v7, Labl;

    .line 108
    .line 109
    invoke-direct {v7, v1}, Labl;-><init>(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    iput-object v7, p0, Ldkd;->q:Labl;

    .line 113
    .line 114
    invoke-interface {p1}, Lcpc;->K()Lcpf;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    iput-object v1, p0, Ldkd;->r:Lcpf;

    .line 119
    .line 120
    iput-object p2, p0, Ldkd;->s:Lcnt;

    .line 121
    .line 122
    iput-object p3, p0, Ldkd;->b:Lcrk;

    .line 123
    .line 124
    iput-object p4, p0, Ldkd;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 125
    .line 126
    invoke-interface {p1}, Lcpc;->f()I

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    if-ltz p0, :cond_0

    .line 138
    .line 139
    invoke-virtual {v0, p2}, Labl;->h(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_0
    invoke-interface {p1}, Lcpc;->e()I

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    if-ltz p0, :cond_1

    .line 154
    .line 155
    invoke-virtual {v2, p2}, Labl;->h(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    :cond_1
    invoke-interface {p1}, Lcpc;->h()I

    .line 159
    .line 160
    .line 161
    move-result p0

    .line 162
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    if-ltz p0, :cond_2

    .line 170
    .line 171
    invoke-virtual {v3, p2}, Labl;->h(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    :cond_2
    invoke-interface {p1}, Lcpc;->g()I

    .line 175
    .line 176
    .line 177
    move-result p0

    .line 178
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    if-ltz p0, :cond_3

    .line 186
    .line 187
    invoke-virtual {v4, p2}, Labl;->h(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    :cond_3
    invoke-interface {p1}, Lcpc;->c()I

    .line 191
    .line 192
    .line 193
    move-result p0

    .line 194
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 199
    .line 200
    .line 201
    if-ltz p0, :cond_4

    .line 202
    .line 203
    invoke-virtual {v6, p2}, Labl;->h(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    :cond_4
    invoke-interface {p1}, Lcpc;->d()I

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    if-ltz p0, :cond_5

    .line 218
    .line 219
    invoke-virtual {v5, p1}, Labl;->h(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    :cond_5
    return-void
    .line 223
    .line 224
    .line 225
    .line 226
.end method


# virtual methods
.method final a()V
    .locals 1

    .line 1
    iget-object p0, p0, Ldkd;->f:Labl;

    .line 2
    .line 3
    sget-object v0, Ldkb;->a:Ldkb;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Labl;->h(Ljava/lang/Object;)V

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

.method public final b(Landroid/view/accessibility/CaptioningManager$CaptionStyle;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ldkd;->j:Labl;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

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

.method final c(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Ldkd;->h:Labl;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final d(Ldkb;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ldkd;->f:Labl;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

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

.method public final e(Ldkc;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ldkd;->e:Labl;

    .line 2
    .line 3
    invoke-virtual {v0}, Labk;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ldkc;

    .line 8
    .line 9
    iget-object v1, p0, Ldkd;->d:Labl;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Labl;->i(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Ldkd;->e:Labl;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method final f(Ldkb;ZLnzn;)V
    .locals 5

    .line 1
    sget-object v0, Ldkb;->a:Ldkb;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ldkb;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ldkd;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Llpe;

    .line 16
    .line 17
    const-string v1, "toggleSize"

    .line 18
    .line 19
    const/16 v2, 0x126

    .line 20
    .line 21
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionViewModel"

    .line 22
    .line 23
    const-string v4, "CaptionViewModel.java"

    .line 24
    .line 25
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Llpe;

    .line 30
    .line 31
    const-string v1, "toggleSize(): found init size:%s"

    .line 32
    .line 33
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3}, Lnzn;->O()Ldkb;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_0
    invoke-virtual {p3, p1}, Lnzn;->P(Ldkb;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget-object v1, p3, Lnzn;->b:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Llgq;

    .line 47
    .line 48
    invoke-virtual {v1, p1}, Llgq;->indexOf(Ljava/lang/Object;)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    iget-object p3, p3, Lnzn;->b:Ljava/lang/Object;

    .line 53
    .line 54
    add-int/lit8 p1, p1, 0x1

    .line 55
    .line 56
    check-cast p3, Llgq;

    .line 57
    .line 58
    invoke-virtual {p3}, Llgq;->size()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    rem-int/2addr p1, v1

    .line 63
    invoke-virtual {p3, p1}, Llgq;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Ldkb;

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Ldkd;->d(Ldkb;)V

    .line 70
    .line 71
    .line 72
    if-eqz p2, :cond_1

    .line 73
    .line 74
    if-nez v0, :cond_1

    .line 75
    .line 76
    iget-object p0, p0, Ldkd;->s:Lcnt;

    .line 77
    .line 78
    invoke-interface {p0}, Lcnt;->d()V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void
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
.end method
