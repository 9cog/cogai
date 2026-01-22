.class final Lnqc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lntt;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Lnkl;

.field public c:Ljava/lang/Runnable;

.field public d:Ljava/lang/Runnable;

.field public e:Ljava/lang/Runnable;

.field public f:Lnts;

.field public g:Ljava/util/Collection;

.field public volatile h:Lpar;

.field private final i:Lnho;

.field private final j:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lnkl;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lnqc;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Lnho;->a(Ljava/lang/Class;Ljava/lang/String;)Lnho;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lnqc;->i:Lnho;

    .line 12
    .line 13
    new-instance v0, Ljava/lang/Object;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lnqc;->a:Ljava/lang/Object;

    .line 19
    .line 20
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lnqc;->g:Ljava/util/Collection;

    .line 26
    .line 27
    new-instance v0, Lpar;

    .line 28
    .line 29
    invoke-direct {v0, v1, v1}, Lpar;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lnqc;->h:Lpar;

    .line 33
    .line 34
    iput-object p1, p0, Lnqc;->j:Ljava/util/concurrent/Executor;

    .line 35
    .line 36
    iput-object p2, p0, Lnqc;->b:Lnkl;

    .line 37
    .line 38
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


# virtual methods
.method final a(Lnig;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lnqc;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lnqc;->h:Lpar;

    .line 5
    .line 6
    new-instance v2, Lpar;

    .line 7
    .line 8
    iget-object v1, v1, Lpar;->b:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v2, p1, v1}, Lpar;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v2, p0, Lnqc;->h:Lpar;

    .line 14
    .line 15
    if-eqz p1, :cond_8

    .line 16
    .line 17
    invoke-virtual {p0}, Lnqc;->e()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    goto/16 :goto_2

    .line 24
    .line 25
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    .line 27
    iget-object v2, p0, Lnqc;->g:Ljava/util/Collection;

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 30
    .line 31
    .line 32
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 33
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    const/4 v3, 0x0

    .line 43
    :goto_0
    if-ge v3, v2, :cond_4

    .line 44
    .line 45
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Lnqb;

    .line 50
    .line 51
    iget-object v5, v4, Lnqb;->a:Lnid;

    .line 52
    .line 53
    invoke-virtual {p1, v5}, Lnig;->a(Lnid;)Lnic;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    iget-object v6, v4, Lnqb;->a:Lnid;

    .line 58
    .line 59
    iget-object v6, v6, Lnid;->a:Lnfw;

    .line 60
    .line 61
    invoke-virtual {v6}, Lnfw;->f()Z

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    invoke-static {v5, v7}, Lnrh;->c(Lnic;Z)Lnpe;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    if-eqz v5, :cond_3

    .line 70
    .line 71
    iget-object v7, p0, Lnqc;->j:Ljava/util/concurrent/Executor;

    .line 72
    .line 73
    iget-object v6, v6, Lnfw;->c:Ljava/util/concurrent/Executor;

    .line 74
    .line 75
    if-nez v6, :cond_1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    move-object v7, v6

    .line 79
    :goto_1
    invoke-virtual {v4, v5}, Lnqb;->p(Lnpe;)Ljava/lang/Runnable;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    if-eqz v5, :cond_2

    .line 84
    .line 85
    invoke-interface {v7, v5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 86
    .line 87
    .line 88
    :cond_2
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    iget-object p1, p0, Lnqc;->a:Ljava/lang/Object;

    .line 95
    .line 96
    monitor-enter p1

    .line 97
    :try_start_1
    invoke-virtual {p0}, Lnqc;->e()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-nez v1, :cond_5

    .line 102
    .line 103
    monitor-exit p1

    .line 104
    return-void

    .line 105
    :cond_5
    iget-object v1, p0, Lnqc;->g:Ljava/util/Collection;

    .line 106
    .line 107
    invoke-interface {v1, v0}, Ljava/util/Collection;->removeAll(Ljava/util/Collection;)Z

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lnqc;->g:Ljava/util/Collection;

    .line 111
    .line 112
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_6

    .line 117
    .line 118
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 119
    .line 120
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 121
    .line 122
    .line 123
    iput-object v0, p0, Lnqc;->g:Ljava/util/Collection;

    .line 124
    .line 125
    :cond_6
    invoke-virtual {p0}, Lnqc;->e()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-nez v0, :cond_7

    .line 130
    .line 131
    iget-object v0, p0, Lnqc;->b:Lnkl;

    .line 132
    .line 133
    iget-object v1, p0, Lnqc;->d:Ljava/lang/Runnable;

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 136
    .line 137
    .line 138
    iget-object v0, p0, Lnqc;->h:Lpar;

    .line 139
    .line 140
    iget-object v0, v0, Lpar;->b:Ljava/lang/Object;

    .line 141
    .line 142
    if-eqz v0, :cond_7

    .line 143
    .line 144
    iget-object v0, p0, Lnqc;->e:Ljava/lang/Runnable;

    .line 145
    .line 146
    if-eqz v0, :cond_7

    .line 147
    .line 148
    iget-object v1, p0, Lnqc;->b:Lnkl;

    .line 149
    .line 150
    invoke-virtual {v1, v0}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 151
    .line 152
    .line 153
    const/4 v0, 0x0

    .line 154
    iput-object v0, p0, Lnqc;->e:Ljava/lang/Runnable;

    .line 155
    .line 156
    :cond_7
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 157
    iget-object p0, p0, Lnqc;->b:Lnkl;

    .line 158
    .line 159
    invoke-virtual {p0}, Lnkl;->a()V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :catchall_0
    move-exception p0

    .line 164
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 165
    throw p0

    .line 166
    :cond_8
    :goto_2
    :try_start_3
    monitor-exit v0

    .line 167
    return-void

    .line 168
    :catchall_1
    move-exception p0

    .line 169
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 170
    throw p0
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final b(Lnjc;Lniy;Lnfw;[Lngc;)Lnpb;
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lnid;

    .line 2
    .line 3
    new-instance v1, Lnue;

    .line 4
    .line 5
    invoke-direct {v1}, Lnue;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, p1, p2, p3, v1}, Lnid;-><init>(Lnjc;Lniy;Lnfw;Lnib;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lnqc;->h:Lpar;

    .line 12
    .line 13
    :goto_0
    iget-object p2, p1, Lpar;->b:Ljava/lang/Object;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    new-instance p1, Lnqs;

    .line 18
    .line 19
    check-cast p2, Lnkf;

    .line 20
    .line 21
    invoke-direct {p1, p2, p4}, Lnqs;-><init>(Lnkf;[Lngc;)V

    .line 22
    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_0
    iget-object p2, p1, Lpar;->a:Ljava/lang/Object;

    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    check-cast p2, Lnig;

    .line 30
    .line 31
    invoke-virtual {p2, v0}, Lnig;->a(Lnid;)Lnic;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-object p3, v0, Lnid;->a:Lnfw;

    .line 36
    .line 37
    invoke-virtual {p3}, Lnfw;->f()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-static {p2, v1}, Lnrh;->c(Lnic;Z)Lnpe;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    if-eqz p2, :cond_1

    .line 46
    .line 47
    iget-object p1, v0, Lnid;->c:Lnjc;

    .line 48
    .line 49
    iget-object v0, v0, Lnid;->b:Lniy;

    .line 50
    .line 51
    invoke-interface {p2, p1, v0, p3, p4}, Lnpe;->b(Lnjc;Lniy;Lnfw;[Lngc;)Lnpb;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    goto :goto_2

    .line 56
    :cond_1
    iget-object p2, p0, Lnqc;->a:Ljava/lang/Object;

    .line 57
    .line 58
    monitor-enter p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 59
    :try_start_1
    iget-object p3, p0, Lnqc;->h:Lpar;

    .line 60
    .line 61
    if-ne p1, p3, :cond_4

    .line 62
    .line 63
    new-instance p1, Lnqb;

    .line 64
    .line 65
    invoke-direct {p1, p0, v0, p4}, Lnqb;-><init>(Lnqc;Lnid;[Lngc;)V

    .line 66
    .line 67
    .line 68
    iget-object p3, p0, Lnqc;->g:Ljava/util/Collection;

    .line 69
    .line 70
    invoke-interface {p3, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    iget-object p3, p0, Lnqc;->a:Ljava/lang/Object;

    .line 74
    .line 75
    monitor-enter p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 76
    :try_start_2
    iget-object v0, p0, Lnqc;->g:Ljava/util/Collection;

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    monitor-exit p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 83
    const/4 p3, 0x1

    .line 84
    if-ne v0, p3, :cond_2

    .line 85
    .line 86
    :try_start_3
    iget-object p3, p0, Lnqc;->b:Lnkl;

    .line 87
    .line 88
    iget-object v0, p0, Lnqc;->c:Ljava/lang/Runnable;

    .line 89
    .line 90
    invoke-virtual {p3, v0}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    array-length p3, p4

    .line 94
    const/4 v0, 0x0

    .line 95
    :goto_1
    if-ge v0, p3, :cond_3

    .line 96
    .line 97
    aget-object v1, p4, v0

    .line 98
    .line 99
    add-int/lit8 v0, v0, 0x1

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    monitor-exit p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 103
    :goto_2
    iget-object p0, p0, Lnqc;->b:Lnkl;

    .line 104
    .line 105
    invoke-virtual {p0}, Lnkl;->a()V

    .line 106
    .line 107
    .line 108
    return-object p1

    .line 109
    :catchall_0
    move-exception p1

    .line 110
    :try_start_4
    monitor-exit p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 111
    :try_start_5
    throw p1

    .line 112
    :cond_4
    monitor-exit p2

    .line 113
    move-object p1, p3

    .line 114
    goto :goto_0

    .line 115
    :catchall_1
    move-exception p1

    .line 116
    monitor-exit p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 117
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 118
    :catchall_2
    move-exception p1

    .line 119
    iget-object p0, p0, Lnqc;->b:Lnkl;

    .line 120
    .line 121
    invoke-virtual {p0}, Lnkl;->a()V

    .line 122
    .line 123
    .line 124
    throw p1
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

.method public final c()Lnho;
    .locals 0

    .line 1
    iget-object p0, p0, Lnqc;->i:Lnho;

    .line 2
    .line 3
    return-object p0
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

.method public final d(Lnts;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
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

.method public final e()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lnqc;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lnqc;->g:Ljava/util/Collection;

    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    xor-int/lit8 p0, p0, 0x1

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return p0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw p0
    .line 17
    .line 18
.end method

.method public final o(Lnkf;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lnqc;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lnqc;->h:Lpar;

    .line 5
    .line 6
    iget-object v1, v1, Lpar;->b:Ljava/lang/Object;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lnqc;->h:Lpar;

    .line 13
    .line 14
    new-instance v2, Lpar;

    .line 15
    .line 16
    iget-object v1, v1, Lpar;->a:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-direct {v2, v1, p1}, Lpar;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object v2, p0, Lnqc;->h:Lpar;

    .line 22
    .line 23
    iget-object p1, p0, Lnqc;->b:Lnkl;

    .line 24
    .line 25
    new-instance v1, Lnqa;

    .line 26
    .line 27
    const/4 v2, 0x3

    .line 28
    invoke-direct {v1, p0, v2}, Lnqa;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v1}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lnqc;->e()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    iget-object p1, p0, Lnqc;->e:Ljava/lang/Runnable;

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    iget-object v1, p0, Lnqc;->b:Lnkl;

    .line 45
    .line 46
    invoke-virtual {v1, p1}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    iput-object p1, p0, Lnqc;->e:Ljava/lang/Runnable;

    .line 51
    .line 52
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    iget-object p0, p0, Lnqc;->b:Lnkl;

    .line 54
    .line 55
    invoke-virtual {p0}, Lnkl;->a()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :catchall_0
    move-exception p0

    .line 60
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    throw p0
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final p(Lnkf;)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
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
