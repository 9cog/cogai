.class public final Lhks;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhjs;
.implements Lhjt;


# instance fields
.field public final a:Ljava/util/Queue;

.field public final b:Lhjo;

.field public final c:Lhki;

.field public final d:Ljava/util/Map;

.field public final e:I

.field public f:Z

.field public final g:Ljava/util/List;

.field public final synthetic h:Lhkw;

.field public final i:Licq;

.field private final j:Ljava/util/Set;

.field private final k:Lhle;

.field private l:Lhis;


# direct methods
.method public constructor <init>(Lhkw;Lhjr;)V
    .locals 9

    .line 1
    iput-object p1, p0, Lhks;->h:Lhkw;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lhks;->a:Ljava/util/Queue;

    .line 12
    .line 13
    new-instance v0, Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lhks;->j:Ljava/util/Set;

    .line 19
    .line 20
    new-instance v0, Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lhks;->d:Ljava/util/Map;

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lhks;->g:Ljava/util/List;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, Lhks;->l:Lhis;

    .line 36
    .line 37
    iget-object v1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {p2}, Lhjr;->a()Lhlp;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1}, Lhlp;->a()Lhlq;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    iget-object v1, p2, Lhjr;->h:Licq;

    .line 52
    .line 53
    iget-object v1, v1, Licq;->b:Ljava/lang/Object;

    .line 54
    .line 55
    iget-object v3, p2, Lhjr;->a:Landroid/content/Context;

    .line 56
    .line 57
    iget-object v6, p2, Lhjr;->c:Lhjn;

    .line 58
    .line 59
    move-object v2, v1

    .line 60
    check-cast v2, Lhie;

    .line 61
    .line 62
    move-object v7, p0

    .line 63
    move-object v8, p0

    .line 64
    invoke-virtual/range {v2 .. v8}, Lhie;->b(Landroid/content/Context;Landroid/os/Looper;Lhlq;Ljava/lang/Object;Lhjs;Lhjt;)Lhjo;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iget-object v2, p2, Lhjr;->g:Lico;

    .line 69
    .line 70
    if-eqz v2, :cond_0

    .line 71
    .line 72
    move-object v3, v1

    .line 73
    check-cast v3, Lhlo;

    .line 74
    .line 75
    iput-object v2, v3, Lhlo;->o:Lico;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    iget-object v2, p2, Lhjr;->b:Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v2, :cond_1

    .line 81
    .line 82
    move-object v3, v1

    .line 83
    check-cast v3, Lhlo;

    .line 84
    .line 85
    iput-object v2, v3, Lhlo;->i:Ljava/lang/String;

    .line 86
    .line 87
    :cond_1
    :goto_0
    iput-object v1, p0, Lhks;->b:Lhjo;

    .line 88
    .line 89
    iget-object v2, p2, Lhjr;->d:Lhki;

    .line 90
    .line 91
    iput-object v2, p0, Lhks;->c:Lhki;

    .line 92
    .line 93
    new-instance v2, Licq;

    .line 94
    .line 95
    invoke-direct {v2, v0}, Licq;-><init>([C)V

    .line 96
    .line 97
    .line 98
    iput-object v2, p0, Lhks;->i:Licq;

    .line 99
    .line 100
    iget v2, p2, Lhjr;->e:I

    .line 101
    .line 102
    iput v2, p0, Lhks;->e:I

    .line 103
    .line 104
    invoke-interface {v1}, Lhjo;->h()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-eqz v1, :cond_2

    .line 109
    .line 110
    iget-object v0, p1, Lhkw;->e:Landroid/content/Context;

    .line 111
    .line 112
    iget-object p1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 113
    .line 114
    new-instance v1, Lhle;

    .line 115
    .line 116
    invoke-virtual {p2}, Lhjr;->a()Lhlp;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p2}, Lhlp;->a()Lhlq;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    invoke-direct {v1, v0, p1, p2}, Lhle;-><init>(Landroid/content/Context;Landroid/os/Handler;Lhlq;)V

    .line 125
    .line 126
    .line 127
    iput-object v1, p0, Lhks;->k:Lhle;

    .line 128
    .line 129
    return-void

    .line 130
    :cond_2
    iput-object v0, p0, Lhks;->k:Lhle;

    .line 131
    .line 132
    return-void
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

.method private final q(Lhis;)Lcom/google/android/gms/common/api/Status;
    .locals 0

    .line 1
    iget-object p0, p0, Lhks;->c:Lhki;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lhkw;->a(Lhki;Lhis;)Lcom/google/android/gms/common/api/Status;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method private final r(Lhis;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lhks;->j:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lhie;

    .line 18
    .line 19
    sget-object v0, Lhis;->a:Lhis;

    .line 20
    .line 21
    invoke-static {p1, v0}, La;->m(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p0, p0, Lhks;->b:Lhjo;

    .line 28
    .line 29
    invoke-interface {p0}, Lhjo;->j()V

    .line 30
    .line 31
    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    throw p0

    .line 34
    :cond_1
    iget-object p0, p0, Lhks;->j:Ljava/util/Set;

    .line 35
    .line 36
    invoke-interface {p0}, Ljava/util/Set;->clear()V

    .line 37
    .line 38
    .line 39
    return-void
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

.method private final s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Exception;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 2
    .line 3
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-static {v0}, Lgrx;->k(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    move v2, v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v1

    .line 15
    :goto_0
    if-eqz p2, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move v0, v1

    .line 19
    :goto_1
    if-eq v2, v0, :cond_6

    .line 20
    .line 21
    iget-object p0, p0, Lhks;->a:Ljava/util/Queue;

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Queue;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :cond_2
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_5

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lhkh;

    .line 38
    .line 39
    if-eqz p3, :cond_3

    .line 40
    .line 41
    iget v1, v0, Lhkh;->c:I

    .line 42
    .line 43
    const/4 v2, 0x2

    .line 44
    if-ne v1, v2, :cond_2

    .line 45
    .line 46
    :cond_3
    if-eqz p1, :cond_4

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Lhkh;->d(Lcom/google/android/gms/common/api/Status;)V

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    invoke-virtual {v0, p2}, Lhkh;->e(Ljava/lang/Exception;)V

    .line 53
    .line 54
    .line 55
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_5
    return-void

    .line 60
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 61
    .line 62
    const-string p1, "Status XOR exception should be null"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0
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
.end method

.method private final t(Lhkh;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lhks;->i:Licq;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhks;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p1, v0, v1}, Lhkh;->g(Licq;Z)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    invoke-virtual {p1, p0}, Lhkh;->f(Lhks;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catch_0
    const/4 p1, 0x1

    .line 15
    invoke-virtual {p0, p1}, Lhks;->a(I)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lhks;->b:Lhjo;

    .line 19
    .line 20
    const-string p1, "DeadObjectException thrown while running ApiCallRunner."

    .line 21
    .line 22
    invoke-interface {p0, p1}, Lhjo;->e(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private final u(Lhkh;)Z
    .locals 12

    .line 1
    instance-of v0, p1, Lhkd;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-direct {p0, p1}, Lhks;->t(Lhkh;)V

    .line 7
    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    move-object v0, p1

    .line 11
    check-cast v0, Lhkd;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Lhkd;->b(Lhks;)[Lhiv;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    if-eqz v2, :cond_4

    .line 20
    .line 21
    iget-object v5, p0, Lhks;->b:Lhjo;

    .line 22
    .line 23
    invoke-interface {v5}, Lhjo;->i()[Lhiv;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    if-nez v5, :cond_1

    .line 28
    .line 29
    new-array v5, v4, [Lhiv;

    .line 30
    .line 31
    :cond_1
    new-instance v6, Lpt;

    .line 32
    .line 33
    array-length v7, v5

    .line 34
    invoke-direct {v6, v7}, Lpt;-><init>(I)V

    .line 35
    .line 36
    .line 37
    move v7, v4

    .line 38
    :goto_0
    array-length v8, v5

    .line 39
    if-ge v7, v8, :cond_2

    .line 40
    .line 41
    aget-object v8, v5, v7

    .line 42
    .line 43
    iget-object v9, v8, Lhiv;->a:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v8}, Lhiv;->a()J

    .line 46
    .line 47
    .line 48
    move-result-wide v10

    .line 49
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    invoke-interface {v6, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    add-int/lit8 v7, v7, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    move v5, v4

    .line 60
    :goto_1
    if-gtz v5, :cond_4

    .line 61
    .line 62
    aget-object v7, v2, v5

    .line 63
    .line 64
    iget-object v8, v7, Lhiv;->a:Ljava/lang/String;

    .line 65
    .line 66
    invoke-interface {v6, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    check-cast v8, Ljava/lang/Long;

    .line 71
    .line 72
    if-eqz v8, :cond_5

    .line 73
    .line 74
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 75
    .line 76
    .line 77
    move-result-wide v8

    .line 78
    invoke-virtual {v7}, Lhiv;->a()J

    .line 79
    .line 80
    .line 81
    move-result-wide v10

    .line 82
    cmp-long v8, v8, v10

    .line 83
    .line 84
    if-gez v8, :cond_3

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    move-object v7, v3

    .line 91
    :cond_5
    :goto_2
    if-nez v7, :cond_6

    .line 92
    .line 93
    invoke-direct {p0, p1}, Lhks;->t(Lhkh;)V

    .line 94
    .line 95
    .line 96
    return v1

    .line 97
    :cond_6
    iget-object p1, p0, Lhks;->b:Lhjo;

    .line 98
    .line 99
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {v7}, Lhiv;->a()J

    .line 108
    .line 109
    .line 110
    move-result-wide v5

    .line 111
    new-instance v2, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string p1, " could not execute call because it requires feature ("

    .line 120
    .line 121
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    iget-object p1, v7, Lhiv;->a:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string p1, ", "

    .line 130
    .line 131
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string p1, ")."

    .line 138
    .line 139
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    const-string v2, "GoogleApiManager"

    .line 147
    .line 148
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 149
    .line 150
    .line 151
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 152
    .line 153
    iget-boolean p1, p1, Lhkw;->l:Z

    .line 154
    .line 155
    if-eqz p1, :cond_8

    .line 156
    .line 157
    invoke-virtual {v0, p0}, Lhkd;->a(Lhks;)Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_8

    .line 162
    .line 163
    iget-object p1, p0, Lhks;->c:Lhki;

    .line 164
    .line 165
    new-instance v0, Lhkt;

    .line 166
    .line 167
    invoke-direct {v0, p1, v7}, Lhkt;-><init>(Lhki;Lhiv;)V

    .line 168
    .line 169
    .line 170
    iget-object p1, p0, Lhks;->g:Ljava/util/List;

    .line 171
    .line 172
    invoke-interface {p1, v0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    const-wide/16 v1, 0x1388

    .line 177
    .line 178
    const/16 v5, 0xf

    .line 179
    .line 180
    if-ltz p1, :cond_7

    .line 181
    .line 182
    iget-object v0, p0, Lhks;->g:Ljava/util/List;

    .line 183
    .line 184
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    check-cast p1, Lhkt;

    .line 189
    .line 190
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 191
    .line 192
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 193
    .line 194
    invoke-virtual {v0, v5, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    iget-object p0, p0, Lhks;->h:Lhkw;

    .line 198
    .line 199
    iget-object p0, p0, Lhkw;->k:Landroid/os/Handler;

    .line 200
    .line 201
    invoke-static {p0, v5, p1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p0, p1, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 206
    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_7
    iget-object p1, p0, Lhks;->g:Ljava/util/List;

    .line 210
    .line 211
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 215
    .line 216
    iget-object p1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 217
    .line 218
    invoke-static {p1, v5, v0}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    invoke-virtual {p1, v5, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 223
    .line 224
    .line 225
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 226
    .line 227
    iget-object p1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 228
    .line 229
    const/16 v1, 0x10

    .line 230
    .line 231
    invoke-static {p1, v1, v0}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    const-wide/32 v1, 0x1d4c0

    .line 236
    .line 237
    .line 238
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 239
    .line 240
    .line 241
    new-instance p1, Lhis;

    .line 242
    .line 243
    const/4 v0, 0x2

    .line 244
    invoke-direct {p1, v0, v3}, Lhis;-><init>(ILandroid/app/PendingIntent;)V

    .line 245
    .line 246
    .line 247
    invoke-static {}, Lhks;->v()V

    .line 248
    .line 249
    .line 250
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 251
    .line 252
    iget p0, p0, Lhks;->e:I

    .line 253
    .line 254
    invoke-virtual {v0, p1, p0}, Lhkw;->d(Lhis;I)Z

    .line 255
    .line 256
    .line 257
    :goto_3
    return v4

    .line 258
    :cond_8
    new-instance p0, Lhkc;

    .line 259
    .line 260
    invoke-direct {p0, v7}, Lhkc;-><init>(Lhiv;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0, p0}, Lhkd;->e(Ljava/lang/Exception;)V

    .line 264
    .line 265
    .line 266
    return v1
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method private static final v()V
    .locals 2

    .line 1
    sget-object v0, Lhkw;->c:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    monitor-exit v0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception v1

    .line 7
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw v1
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


# virtual methods
.method public final a(I)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lhks;->h:Lhkw;

    .line 6
    .line 7
    iget-object v1, v1, Lhkw;->k:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lhks;->k(I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 20
    .line 21
    new-instance v1, Lhkq;

    .line 22
    .line 23
    invoke-direct {v1, p0, p1}, Lhkq;-><init>(Lhks;I)V

    .line 24
    .line 25
    .line 26
    iget-object p0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    return-void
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
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lhks;->h:Lhkw;

    .line 6
    .line 7
    iget-object v1, v1, Lhkw;->k:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lhks;->h()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 20
    .line 21
    new-instance v1, Lhkr;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-direct {v1, p0, v2}, Lhkr;-><init>(Ljava/lang/Object;I)V

    .line 25
    .line 26
    .line 27
    iget-object p0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 30
    .line 31
    .line 32
    return-void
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
.end method

.method public final c()V
    .locals 1

    .line 1
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 2
    .line 3
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-static {v0}, Lgrx;->k(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lhks;->l:Lhis;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final d()V
    .locals 12

    .line 1
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 2
    .line 3
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-static {v0}, Lgrx;->k(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lhks;->b:Lhjo;

    .line 9
    .line 10
    invoke-interface {v0}, Lhjo;->f()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_a

    .line 15
    .line 16
    iget-object v0, p0, Lhks;->b:Lhjo;

    .line 17
    .line 18
    invoke-interface {v0}, Lhjo;->g()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    goto/16 :goto_5

    .line 25
    .line 26
    :cond_0
    const/16 v0, 0xa

    .line 27
    .line 28
    :try_start_0
    iget-object v1, p0, Lhks;->h:Lhkw;

    .line 29
    .line 30
    iget-object v2, v1, Lhkw;->g:Lhmg;

    .line 31
    .line 32
    iget-object v1, v1, Lhkw;->e:Landroid/content/Context;

    .line 33
    .line 34
    iget-object v3, p0, Lhks;->b:Lhjo;

    .line 35
    .line 36
    invoke-static {v1}, Lgrx;->n(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v3}, Lgrx;->n(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {v3}, Lhjo;->k()V

    .line 43
    .line 44
    .line 45
    invoke-interface {v3}, Lhjo;->a()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    iget-object v4, v2, Lhmg;->a:Ljava/lang/Object;

    .line 50
    .line 51
    monitor-enter v4
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1

    .line 52
    :try_start_1
    iget-object v5, v2, Lhmg;->a:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v5, Landroid/util/SparseIntArray;

    .line 55
    .line 56
    const/4 v6, -0x1

    .line 57
    invoke-virtual {v5, v3, v6}, Landroid/util/SparseIntArray;->get(II)I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 62
    if-eq v5, v6, :cond_1

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_1
    :try_start_2
    iget-object v4, v2, Lhmg;->a:Ljava/lang/Object;

    .line 66
    .line 67
    monitor-enter v4
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_1

    .line 68
    const/4 v5, 0x0

    .line 69
    move v7, v5

    .line 70
    :goto_0
    :try_start_3
    iget-object v8, v2, Lhmg;->a:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v8, Landroid/util/SparseIntArray;

    .line 73
    .line 74
    invoke-virtual {v8}, Landroid/util/SparseIntArray;->size()I

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-ge v7, v8, :cond_3

    .line 79
    .line 80
    iget-object v8, v2, Lhmg;->a:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v8, Landroid/util/SparseIntArray;

    .line 83
    .line 84
    invoke-virtual {v8, v7}, Landroid/util/SparseIntArray;->keyAt(I)I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    if-le v8, v3, :cond_2

    .line 89
    .line 90
    iget-object v9, v2, Lhmg;->a:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v9, Landroid/util/SparseIntArray;

    .line 93
    .line 94
    invoke-virtual {v9, v8}, Landroid/util/SparseIntArray;->get(I)I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    if-nez v8, :cond_2

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    add-int/lit8 v7, v7, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    move v5, v6

    .line 105
    :goto_1
    if-ne v5, v6, :cond_4

    .line 106
    .line 107
    iget-object v5, v2, Lhmg;->b:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v5, Lhiz;

    .line 110
    .line 111
    invoke-virtual {v5, v1, v3}, Lhiz;->c(Landroid/content/Context;I)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    move v5, v1

    .line 116
    :cond_4
    iget-object v1, v2, Lhmg;->a:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v1, Landroid/util/SparseIntArray;

    .line 119
    .line 120
    invoke-virtual {v1, v3, v5}, Landroid/util/SparseIntArray;->put(II)V

    .line 121
    .line 122
    .line 123
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 124
    :goto_2
    if-eqz v5, :cond_5

    .line 125
    .line 126
    :try_start_4
    new-instance v1, Lhis;

    .line 127
    .line 128
    const/4 v2, 0x0

    .line 129
    invoke-direct {v1, v5, v2}, Lhis;-><init>(ILandroid/app/PendingIntent;)V

    .line 130
    .line 131
    .line 132
    const-string v2, "GoogleApiManager"

    .line 133
    .line 134
    iget-object v3, p0, Lhks;->b:Lhjo;

    .line 135
    .line 136
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    new-instance v5, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 151
    .line 152
    .line 153
    const-string v6, "The service for "

    .line 154
    .line 155
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string v3, " is not available: "

    .line 162
    .line 163
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    invoke-static {v2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0, v1}, Lhks;->i(Lhis;)V
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_1

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_5
    iget-object v1, p0, Lhks;->h:Lhkw;

    .line 181
    .line 182
    iget-object v2, p0, Lhks;->b:Lhjo;

    .line 183
    .line 184
    iget-object v3, p0, Lhks;->c:Lhki;

    .line 185
    .line 186
    new-instance v4, Lhkv;

    .line 187
    .line 188
    invoke-direct {v4, v1, v2, v3}, Lhkv;-><init>(Lhkw;Lhjo;Lhki;)V

    .line 189
    .line 190
    .line 191
    invoke-interface {v2}, Lhjo;->h()Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_9

    .line 196
    .line 197
    iget-object v1, p0, Lhks;->k:Lhle;

    .line 198
    .line 199
    invoke-static {v1}, Lgrx;->n(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    iget-object v2, v1, Lhle;->e:Lhor;

    .line 203
    .line 204
    if-eqz v2, :cond_6

    .line 205
    .line 206
    invoke-virtual {v2}, Lhlo;->t()V

    .line 207
    .line 208
    .line 209
    :cond_6
    iget-object v2, v1, Lhle;->d:Lhlq;

    .line 210
    .line 211
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    iput-object v3, v2, Lhlq;->g:Ljava/lang/Integer;

    .line 220
    .line 221
    iget-object v5, v1, Lhle;->g:Lhie;

    .line 222
    .line 223
    iget-object v6, v1, Lhle;->a:Landroid/content/Context;

    .line 224
    .line 225
    iget-object v2, v1, Lhle;->b:Landroid/os/Handler;

    .line 226
    .line 227
    iget-object v8, v1, Lhle;->d:Lhlq;

    .line 228
    .line 229
    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    iget-object v9, v8, Lhlq;->f:Lhok;

    .line 234
    .line 235
    move-object v10, v1

    .line 236
    move-object v11, v1

    .line 237
    invoke-virtual/range {v5 .. v11}, Lhie;->b(Landroid/content/Context;Landroid/os/Looper;Lhlq;Ljava/lang/Object;Lhjs;Lhjt;)Lhjo;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    check-cast v2, Lhor;

    .line 242
    .line 243
    iput-object v2, v1, Lhle;->e:Lhor;

    .line 244
    .line 245
    iput-object v4, v1, Lhle;->f:Lhkv;

    .line 246
    .line 247
    iget-object v2, v1, Lhle;->c:Ljava/util/Set;

    .line 248
    .line 249
    if-eqz v2, :cond_8

    .line 250
    .line 251
    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    if-eqz v2, :cond_7

    .line 256
    .line 257
    goto :goto_3

    .line 258
    :cond_7
    iget-object v1, v1, Lhle;->e:Lhor;

    .line 259
    .line 260
    new-instance v2, Lhll;

    .line 261
    .line 262
    invoke-direct {v2, v1}, Lhll;-><init>(Lhlo;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1, v2}, Lhlo;->d(Lhlj;)V

    .line 266
    .line 267
    .line 268
    goto :goto_4

    .line 269
    :cond_8
    :goto_3
    iget-object v2, v1, Lhle;->b:Landroid/os/Handler;

    .line 270
    .line 271
    new-instance v3, Lhlc;

    .line 272
    .line 273
    invoke-direct {v3, v1}, Lhlc;-><init>(Lhle;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 277
    .line 278
    .line 279
    :cond_9
    :goto_4
    :try_start_5
    iget-object v1, p0, Lhks;->b:Lhjo;

    .line 280
    .line 281
    invoke-interface {v1, v4}, Lhjo;->d(Lhlj;)V
    :try_end_5
    .catch Ljava/lang/SecurityException; {:try_start_5 .. :try_end_5} :catch_0

    .line 282
    .line 283
    .line 284
    return-void

    .line 285
    :catch_0
    move-exception v1

    .line 286
    new-instance v2, Lhis;

    .line 287
    .line 288
    invoke-direct {v2, v0}, Lhis;-><init>(I)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {p0, v2, v1}, Lhks;->j(Lhis;Ljava/lang/Exception;)V

    .line 292
    .line 293
    .line 294
    return-void

    .line 295
    :catchall_0
    move-exception v1

    .line 296
    :try_start_6
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 297
    :try_start_7
    throw v1
    :try_end_7
    .catch Ljava/lang/IllegalStateException; {:try_start_7 .. :try_end_7} :catch_1

    .line 298
    :catchall_1
    move-exception v1

    .line 299
    :try_start_8
    monitor-exit v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 300
    :try_start_9
    throw v1
    :try_end_9
    .catch Ljava/lang/IllegalStateException; {:try_start_9 .. :try_end_9} :catch_1

    .line 301
    :catch_1
    move-exception v1

    .line 302
    new-instance v2, Lhis;

    .line 303
    .line 304
    invoke-direct {v2, v0}, Lhis;-><init>(I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {p0, v2, v1}, Lhks;->j(Lhis;Ljava/lang/Exception;)V

    .line 308
    .line 309
    .line 310
    :cond_a
    :goto_5
    return-void
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method

.method public final e(Lhkh;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 2
    .line 3
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-static {v0}, Lgrx;->k(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lhks;->b:Lhjo;

    .line 9
    .line 10
    invoke-interface {v0}, Lhjo;->f()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-direct {p0, p1}, Lhks;->u(Lhkh;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lhks;->m()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p0, p0, Lhks;->a:Ljava/util/Queue;

    .line 27
    .line 28
    invoke-interface {p0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v0, p0, Lhks;->a:Ljava/util/Queue;

    .line 33
    .line 34
    invoke-interface {v0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lhks;->l:Lhis;

    .line 38
    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Lhis;->a()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0, p1}, Lhks;->i(Lhis;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    invoke-virtual {p0}, Lhks;->d()V

    .line 52
    .line 53
    .line 54
    return-void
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

.method public final f(Lcom/google/android/gms/common/api/Status;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 2
    .line 3
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-static {v0}, Lgrx;->k(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {p0, p1, v0, v1}, Lhks;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Exception;Z)V

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final g()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lhks;->a:Ljava/util/Queue;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_2

    .line 14
    .line 15
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Lhkh;

    .line 20
    .line 21
    iget-object v4, p0, Lhks;->b:Lhjo;

    .line 22
    .line 23
    invoke-interface {v4}, Lhjo;->f()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    invoke-direct {p0, v3}, Lhks;->u(Lhkh;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    iget-object v4, p0, Lhks;->a:Ljava/util/Queue;

    .line 37
    .line 38
    invoke-interface {v4, v3}, Ljava/util/Queue;->remove(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    :goto_1
    return-void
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

.method public final h()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lhks;->c()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lhis;->a:Lhis;

    .line 5
    .line 6
    invoke-direct {p0, v0}, Lhks;->r(Lhis;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lhks;->o()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lhks;->d:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lhks;->g()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lhks;->m()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Licq;

    .line 40
    .line 41
    iget-object p0, p0, Licq;->b:Ljava/lang/Object;

    .line 42
    .line 43
    const/4 p0, 0x0

    .line 44
    throw p0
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

.method public final i(Lhis;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lhks;->j(Lhis;Ljava/lang/Exception;)V

    .line 3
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final j(Lhis;Ljava/lang/Exception;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 2
    .line 3
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-static {v0}, Lgrx;->k(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lhks;->k:Lhle;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, Lhle;->e:Lhor;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lhlo;->t()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Lhks;->c()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 23
    .line 24
    iget-object v0, v0, Lhkw;->g:Lhmg;

    .line 25
    .line 26
    invoke-virtual {v0}, Lhmg;->a()V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, p1}, Lhks;->r(Lhis;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lhks;->b:Lhjo;

    .line 33
    .line 34
    instance-of v0, v0, Lhmy;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget v0, p1, Lhis;->c:I

    .line 39
    .line 40
    const/16 v1, 0x18

    .line 41
    .line 42
    if-eq v0, v1, :cond_1

    .line 43
    .line 44
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 45
    .line 46
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 47
    .line 48
    const/16 v1, 0x13

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const-wide/32 v2, 0x493e0

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 58
    .line 59
    .line 60
    :cond_1
    iget v0, p1, Lhis;->c:I

    .line 61
    .line 62
    const/4 v1, 0x4

    .line 63
    if-eq v0, v1, :cond_a

    .line 64
    .line 65
    const/16 v1, 0x19

    .line 66
    .line 67
    if-ne v0, v1, :cond_2

    .line 68
    .line 69
    invoke-direct {p0, p1}, Lhks;->q(Lhis;)Lcom/google/android/gms/common/api/Status;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0, p1}, Lhks;->f(Lcom/google/android/gms/common/api/Status;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_2
    iget-object v0, p0, Lhks;->a:Ljava/util/Queue;

    .line 78
    .line 79
    invoke-interface {v0}, Ljava/util/Queue;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    iput-object p1, p0, Lhks;->l:Lhis;

    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    const/4 v0, 0x0

    .line 89
    if-eqz p2, :cond_4

    .line 90
    .line 91
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 92
    .line 93
    iget-object p1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 94
    .line 95
    invoke-static {p1}, Lgrx;->k(Landroid/os/Handler;)V

    .line 96
    .line 97
    .line 98
    const/4 p1, 0x0

    .line 99
    invoke-direct {p0, v0, p2, p1}, Lhks;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Exception;Z)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_4
    iget-object p2, p0, Lhks;->h:Lhkw;

    .line 104
    .line 105
    iget-boolean p2, p2, Lhkw;->l:Z

    .line 106
    .line 107
    if-nez p2, :cond_5

    .line 108
    .line 109
    invoke-direct {p0, p1}, Lhks;->q(Lhis;)Lcom/google/android/gms/common/api/Status;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p0, p1}, Lhks;->f(Lcom/google/android/gms/common/api/Status;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_5
    invoke-direct {p0, p1}, Lhks;->q(Lhis;)Lcom/google/android/gms/common/api/Status;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    const/4 v1, 0x1

    .line 122
    invoke-direct {p0, p2, v0, v1}, Lhks;->s(Lcom/google/android/gms/common/api/Status;Ljava/lang/Exception;Z)V

    .line 123
    .line 124
    .line 125
    iget-object p2, p0, Lhks;->a:Ljava/util/Queue;

    .line 126
    .line 127
    invoke-interface {p2}, Ljava/util/Queue;->isEmpty()Z

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    if-eqz p2, :cond_6

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_6
    invoke-static {}, Lhks;->v()V

    .line 135
    .line 136
    .line 137
    iget-object p2, p0, Lhks;->h:Lhkw;

    .line 138
    .line 139
    iget v0, p0, Lhks;->e:I

    .line 140
    .line 141
    invoke-virtual {p2, p1, v0}, Lhkw;->d(Lhis;I)Z

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    if-nez p2, :cond_9

    .line 146
    .line 147
    iget p2, p1, Lhis;->c:I

    .line 148
    .line 149
    const/16 v0, 0x12

    .line 150
    .line 151
    if-ne p2, v0, :cond_7

    .line 152
    .line 153
    iput-boolean v1, p0, Lhks;->f:Z

    .line 154
    .line 155
    :cond_7
    iget-boolean p2, p0, Lhks;->f:Z

    .line 156
    .line 157
    if-eqz p2, :cond_8

    .line 158
    .line 159
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 160
    .line 161
    iget-object p0, p0, Lhks;->c:Lhki;

    .line 162
    .line 163
    iget-object p1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 164
    .line 165
    const/16 p2, 0x9

    .line 166
    .line 167
    invoke-static {p1, p2, p0}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    const-wide/16 v0, 0x1388

    .line 172
    .line 173
    invoke-virtual {p1, p0, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_8
    invoke-direct {p0, p1}, Lhks;->q(Lhis;)Lcom/google/android/gms/common/api/Status;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p0, p1}, Lhks;->f(Lcom/google/android/gms/common/api/Status;)V

    .line 182
    .line 183
    .line 184
    :cond_9
    :goto_0
    return-void

    .line 185
    :cond_a
    sget-object p1, Lhkw;->b:Lcom/google/android/gms/common/api/Status;

    .line 186
    .line 187
    invoke-virtual {p0, p1}, Lhks;->f(Lcom/google/android/gms/common/api/Status;)V

    .line 188
    .line 189
    .line 190
    return-void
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

.method public final k(I)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lhks;->c()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lhks;->f:Z

    .line 6
    .line 7
    iget-object v1, p0, Lhks;->b:Lhjo;

    .line 8
    .line 9
    invoke-interface {v1}, Lhjo;->b()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v3, "The connection to Google Play services was lost"

    .line 16
    .line 17
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    if-ne p1, v0, :cond_0

    .line 21
    .line 22
    const-string p1, " due to service disconnection."

    .line 23
    .line 24
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x3

    .line 29
    if-ne p1, v3, :cond_1

    .line 30
    .line 31
    const-string p1, " due to dead object exception."

    .line 32
    .line 33
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    if-eqz v1, :cond_2

    .line 37
    .line 38
    const-string p1, " Last reason for disconnect: "

    .line 39
    .line 40
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object p1, p0, Lhks;->i:Licq;

    .line 47
    .line 48
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 49
    .line 50
    const/16 v3, 0x14

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-direct {v1, v3, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0, v1}, Licq;->e(ZLcom/google/android/gms/common/api/Status;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 63
    .line 64
    iget-object v0, p0, Lhks;->c:Lhki;

    .line 65
    .line 66
    iget-object p1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 67
    .line 68
    const/16 v1, 0x9

    .line 69
    .line 70
    invoke-static {p1, v1, v0}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-wide/16 v1, 0x1388

    .line 75
    .line 76
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 80
    .line 81
    iget-object v0, p0, Lhks;->c:Lhki;

    .line 82
    .line 83
    iget-object p1, p1, Lhkw;->k:Landroid/os/Handler;

    .line 84
    .line 85
    const/16 v1, 0xb

    .line 86
    .line 87
    invoke-static {p1, v1, v0}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    const-wide/32 v1, 0x1d4c0

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lhks;->h:Lhkw;

    .line 98
    .line 99
    iget-object p1, p1, Lhkw;->g:Lhmg;

    .line 100
    .line 101
    invoke-virtual {p1}, Lhmg;->a()V

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, Lhks;->d:Ljava/util/Map;

    .line 105
    .line 106
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-nez p1, :cond_3

    .line 119
    .line 120
    return-void

    .line 121
    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    check-cast p0, Licq;

    .line 126
    .line 127
    iget-object p0, p0, Licq;->a:Ljava/lang/Object;

    .line 128
    .line 129
    const/4 p0, 0x0

    .line 130
    throw p0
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

.method public final l(Lhis;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 2
    .line 3
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-static {v0}, Lgrx;->k(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lhks;->b:Lhjo;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v4, "onSignInFailed for "

    .line 25
    .line 26
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, " with "

    .line 33
    .line 34
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v0, v1}, Lhjo;->e(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p1}, Lhks;->i(Lhis;)V

    .line 48
    .line 49
    .line 50
    return-void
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

.method public final m()V
    .locals 4

    .line 1
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 2
    .line 3
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 4
    .line 5
    iget-object v1, p0, Lhks;->c:Lhki;

    .line 6
    .line 7
    const/16 v2, 0xc

    .line 8
    .line 9
    invoke-virtual {v0, v2, v1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 13
    .line 14
    iget-object v1, v0, Lhkw;->k:Landroid/os/Handler;

    .line 15
    .line 16
    iget-object p0, p0, Lhks;->c:Lhki;

    .line 17
    .line 18
    invoke-virtual {v1, v2, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    iget-wide v2, v0, Lhkw;->d:J

    .line 23
    .line 24
    invoke-virtual {v1, p0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 25
    .line 26
    .line 27
    return-void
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
.end method

.method public final n()V
    .locals 7

    .line 1
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 2
    .line 3
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-static {v0}, Lgrx;->k(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lhkw;->a:Lcom/google/android/gms/common/api/Status;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lhks;->f(Lcom/google/android/gms/common/api/Status;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lhks;->i:Licq;

    .line 14
    .line 15
    sget-object v1, Lhkw;->a:Lcom/google/android/gms/common/api/Status;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v2, v1}, Licq;->e(ZLcom/google/android/gms/common/api/Status;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lhks;->d:Ljava/util/Map;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-array v1, v2, [Lhkx;

    .line 28
    .line 29
    invoke-interface {v0, v1}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, [Lhkx;

    .line 34
    .line 35
    array-length v1, v0

    .line 36
    :goto_0
    const/4 v3, 0x0

    .line 37
    if-ge v2, v1, :cond_0

    .line 38
    .line 39
    aget-object v4, v0, v2

    .line 40
    .line 41
    new-instance v5, Lhkg;

    .line 42
    .line 43
    new-instance v6, Lico;

    .line 44
    .line 45
    invoke-direct {v6, v3}, Lico;-><init>([C)V

    .line 46
    .line 47
    .line 48
    invoke-direct {v5, v4, v6}, Lhkg;-><init>(Lhkx;Lico;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v5}, Lhks;->e(Lhkh;)V

    .line 52
    .line 53
    .line 54
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance v0, Lhis;

    .line 58
    .line 59
    const/4 v1, 0x4

    .line 60
    invoke-direct {v0, v1}, Lhis;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-direct {p0, v0}, Lhks;->r(Lhis;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lhks;->b:Lhjo;

    .line 67
    .line 68
    invoke-interface {v0}, Lhjo;->f()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    iget-object v0, p0, Lhks;->b:Lhjo;

    .line 75
    .line 76
    new-instance v1, Lpac;

    .line 77
    .line 78
    invoke-direct {v1, p0, v3}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v0, v1}, Lhjo;->m(Lpac;)V

    .line 82
    .line 83
    .line 84
    :cond_1
    return-void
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
.end method

.method public final o()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lhks;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 6
    .line 7
    iget-object v1, p0, Lhks;->c:Lhki;

    .line 8
    .line 9
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 10
    .line 11
    const/16 v2, 0xb

    .line 12
    .line 13
    invoke-virtual {v0, v2, v1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lhks;->h:Lhkw;

    .line 17
    .line 18
    iget-object v1, p0, Lhks;->c:Lhki;

    .line 19
    .line 20
    iget-object v0, v0, Lhkw;->k:Landroid/os/Handler;

    .line 21
    .line 22
    const/16 v2, 0x9

    .line 23
    .line 24
    invoke-virtual {v0, v2, v1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lhks;->f:Z

    .line 29
    .line 30
    :cond_0
    return-void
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
.end method

.method public final p()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lhks;->b:Lhjo;

    .line 2
    .line 3
    invoke-interface {p0}, Lhjo;->h()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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
