.class final Liti;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Litk;


# instance fields
.field private final a:Lmpe;

.field private final b:Lnzn;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lilm;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lmpe;

    .line 5
    .line 6
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, p1}, Lmpe;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Liti;->a:Lmpe;

    .line 13
    .line 14
    new-instance p1, Lnzn;

    .line 15
    .line 16
    invoke-direct {p1, p2}, Lnzn;-><init>(Ljava/util/concurrent/Executor;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Liti;->b:Lnzn;

    .line 20
    .line 21
    new-instance p0, Lpac;

    .line 22
    .line 23
    invoke-direct {p0, p3}, Lpac;-><init>(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p1, Lnzn;->a:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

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


# virtual methods
.method public final a(Lmer;)V
    .locals 5

    .line 1
    iget-object p0, p0, Liti;->b:Lnzn;

    .line 2
    .line 3
    invoke-static {p1}, Lnzn;->e(Lmer;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lnzn;->c:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lnzn;->b:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v0

    .line 18
    :try_start_0
    invoke-virtual {p0}, Lnzn;->d()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p1}, Lmer;->d()Lmpe;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v2, v2, Lmpe;->d:Ljava/lang/Object;

    .line 27
    .line 28
    iget-object v3, p0, Lnzn;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v3, Ljava/util/IdentityHashMap;

    .line 31
    .line 32
    invoke-virtual {v3, v2}, Ljava/util/IdentityHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    iget-object v3, p0, Lnzn;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v3, Ljava/util/IdentityHashMap;

    .line 41
    .line 42
    invoke-virtual {v3, v2}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Lmem;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    new-instance v3, Lmem;

    .line 50
    .line 51
    move-object v4, v2

    .line 52
    check-cast v4, Lmpe;

    .line 53
    .line 54
    invoke-direct {v3, p0, v4}, Lmem;-><init>(Lnzn;Lmpe;)V

    .line 55
    .line 56
    .line 57
    iget-object v4, p0, Lnzn;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v4, Ljava/util/IdentityHashMap;

    .line 60
    .line 61
    invoke-virtual {v4, v2, v3}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-object v2, v3

    .line 65
    :goto_0
    iget-object v3, v2, Lmem;->c:Lnzn;

    .line 66
    .line 67
    iget-object v3, v3, Lnzn;->b:Ljava/lang/Object;

    .line 68
    .line 69
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 70
    :try_start_1
    iget-object v2, v2, Lmem;->a:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    if-nez v1, :cond_2

    .line 77
    .line 78
    :try_start_2
    iget-object p0, p0, Lnzn;->a:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_2

    .line 89
    .line 90
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Lpac;

    .line 95
    .line 96
    invoke-virtual {p1}, Lpac;->l()V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 101
    return-void

    .line 102
    :catchall_0
    move-exception p0

    .line 103
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 104
    :try_start_4
    throw p0

    .line 105
    :catchall_1
    move-exception p0

    .line 106
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 107
    throw p0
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
.end method

.method public final b(Lmeq;Z)V
    .locals 1

    .line 1
    new-instance v0, Lmdi;

    .line 2
    .line 3
    invoke-direct {v0}, Lmdi;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Liti;->a:Lmpe;

    .line 7
    .line 8
    iput-object p0, v0, Lmdi;->d:Lmpe;

    .line 9
    .line 10
    const/16 p0, 0xd

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lmdi;->a(I)V

    .line 13
    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    const/16 p0, 0xb

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Lmdi;->a(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    new-instance p0, Lmpe;

    .line 23
    .line 24
    invoke-direct {p0, v0}, Lmpe;-><init>(Lmdi;)V

    .line 25
    .line 26
    .line 27
    iput-object p0, p1, Lmeq;->j:Lmpe;

    .line 28
    .line 29
    return-void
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

.method public final c()Z
    .locals 0

    .line 1
    iget-object p0, p0, Liti;->b:Lnzn;

    .line 2
    .line 3
    invoke-virtual {p0}, Lnzn;->d()Z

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
