.class final Lnoc;
.super Lnif;
.source "PG"


# instance fields
.field final a:Lnhx;

.field final b:Lnho;

.field final c:Lnor;

.field final d:Lnos;

.field e:Ljava/util/List;

.field f:Lnse;

.field g:Z

.field h:Z

.field final synthetic i:Lntg;

.field j:Lpar;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lntg;Lnhx;)V
    .locals 5

    .line 2
    iput-object p1, p0, Lnoc;->i:Lntg;

    invoke-direct {p0}, Lnif;-><init>()V

    iget-object v0, p2, Lnhx;->a:Ljava/util/List;

    iput-object v0, p0, Lnoc;->e:Ljava/util/List;

    iput-object p2, p0, Lnoc;->a:Lnhx;

    const-string v0, "Subchannel"

    invoke-virtual {p1}, Lntg;->b()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lnho;->b(Ljava/lang/String;Ljava/lang/String;)Lnho;

    move-result-object v0

    iput-object v0, p0, Lnoc;->b:Lnho;

    .line 3
    new-instance v1, Lnos;

    iget-object v2, p1, Lntg;->l:Lnxv;

    .line 4
    invoke-interface {v2}, Lnxv;->a()J

    move-result-wide v2

    iget-object p2, p2, Lnhx;->a:Ljava/util/List;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v4, "Subchannel for "

    invoke-virtual {v4, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {v1, v0, v2, v3, p2}, Lnos;-><init>(Lnho;JLjava/lang/String;)V

    iput-object v1, p0, Lnoc;->d:Lnos;

    new-instance p2, Lnor;

    iget-object p1, p1, Lntg;->l:Lnxv;

    .line 6
    invoke-direct {p2, v1, p1}, Lnor;-><init>(Lnos;Lnxv;)V

    iput-object p2, p0, Lnoc;->c:Lnor;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lnoc;->i:Lntg;

    .line 2
    .line 3
    iget-object v0, v0, Lntg;->m:Lnkl;

    .line 4
    .line 5
    invoke-virtual {v0}, Lnkl;->c()V

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, Lnoc;->g:Z

    .line 9
    .line 10
    const-string v1, "not started"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lnoc;->f:Lnse;

    .line 16
    .line 17
    invoke-virtual {p0}, Lnse;->a()Lnpe;

    .line 18
    .line 19
    .line 20
    return-void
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
.end method

.method public final b()V
    .locals 8

    .line 1
    iget-object v0, p0, Lnoc;->i:Lntg;

    .line 2
    .line 3
    iget-object v0, v0, Lntg;->m:Lnkl;

    .line 4
    .line 5
    invoke-virtual {v0}, Lnkl;->c()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lnoc;->f:Lnse;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iput-boolean v1, p0, Lnoc;->h:Z

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-boolean v0, p0, Lnoc;->h:Z

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, Lnoc;->i:Lntg;

    .line 21
    .line 22
    iget-boolean v0, v0, Lntg;->A:Z

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lnoc;->j:Lpar;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Lpar;->h()V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Lnoc;->j:Lpar;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-void

    .line 38
    :cond_2
    iput-boolean v1, p0, Lnoc;->h:Z

    .line 39
    .line 40
    :goto_0
    iget-object v0, p0, Lnoc;->i:Lntg;

    .line 41
    .line 42
    iget-boolean v1, v0, Lntg;->A:Z

    .line 43
    .line 44
    if-nez v1, :cond_3

    .line 45
    .line 46
    iget-object v2, v0, Lntg;->m:Lnkl;

    .line 47
    .line 48
    new-instance v3, Lnsj;

    .line 49
    .line 50
    new-instance v0, Lnsn;

    .line 51
    .line 52
    const/4 v1, 0x7

    .line 53
    invoke-direct {v0, p0, v1}, Lnsn;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    invoke-direct {v3, v0}, Lnsj;-><init>(Ljava/lang/Runnable;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lnoc;->i:Lntg;

    .line 60
    .line 61
    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 62
    .line 63
    iget-object v0, v0, Lntg;->i:Lnpg;

    .line 64
    .line 65
    invoke-interface {v0}, Lnpg;->c()Ljava/util/concurrent/ScheduledExecutorService;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    const-wide/16 v4, 0x5

    .line 70
    .line 71
    invoke-virtual/range {v2 .. v7}, Lnkl;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lpar;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, Lnoc;->j:Lpar;

    .line 76
    .line 77
    return-void

    .line 78
    :cond_3
    iget-object p0, p0, Lnoc;->f:Lnse;

    .line 79
    .line 80
    sget-object v0, Lntg;->b:Lnkf;

    .line 81
    .line 82
    invoke-virtual {p0, v0}, Lnse;->h(Lnkf;)V

    .line 83
    .line 84
    .line 85
    return-void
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

.method public final c(Lnih;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lnoc;->i:Lntg;

    .line 4
    .line 5
    iget-object v1, v1, Lntg;->m:Lnkl;

    .line 6
    .line 7
    invoke-virtual {v1}, Lnkl;->c()V

    .line 8
    .line 9
    .line 10
    iget-boolean v1, v0, Lnoc;->g:Z

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    xor-int/2addr v1, v2

    .line 14
    const-string v3, "already started"

    .line 15
    .line 16
    invoke-static {v1, v3}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-boolean v1, v0, Lnoc;->h:Z

    .line 20
    .line 21
    xor-int/2addr v1, v2

    .line 22
    const-string v3, "already shutdown"

    .line 23
    .line 24
    invoke-static {v1, v3}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, v0, Lnoc;->i:Lntg;

    .line 28
    .line 29
    iget-boolean v1, v1, Lntg;->A:Z

    .line 30
    .line 31
    xor-int/2addr v1, v2

    .line 32
    const-string v3, "Channel is being terminated"

    .line 33
    .line 34
    invoke-static {v1, v3}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iput-boolean v2, v0, Lnoc;->g:Z

    .line 38
    .line 39
    new-instance v1, Lnse;

    .line 40
    .line 41
    iget-object v2, v0, Lnoc;->i:Lntg;

    .line 42
    .line 43
    invoke-virtual {v2}, Lntg;->b()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    iget-object v7, v2, Lntg;->i:Lnpg;

    .line 48
    .line 49
    invoke-interface {v7}, Lnpg;->c()Ljava/util/concurrent/ScheduledExecutorService;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    new-instance v10, Lnsa;

    .line 54
    .line 55
    move-object/from16 v2, p1

    .line 56
    .line 57
    invoke-direct {v10, v0, v2}, Lnsa;-><init>(Lnoc;Lnih;)V

    .line 58
    .line 59
    .line 60
    iget-object v2, v0, Lnoc;->i:Lntg;

    .line 61
    .line 62
    iget-object v11, v2, Lntg;->G:Lnhl;

    .line 63
    .line 64
    iget-object v3, v2, Lntg;->C:Lnop;

    .line 65
    .line 66
    invoke-interface {v3}, Lnop;->a()Lnoq;

    .line 67
    .line 68
    .line 69
    move-result-object v12

    .line 70
    iget-object v13, v0, Lnoc;->b:Lnho;

    .line 71
    .line 72
    iget-object v14, v0, Lnoc;->c:Lnor;

    .line 73
    .line 74
    iget-object v5, v0, Lnoc;->a:Lnhx;

    .line 75
    .line 76
    iget-object v9, v2, Lntg;->m:Lnkl;

    .line 77
    .line 78
    iget-object v15, v2, Lntg;->p:Ljava/util/List;

    .line 79
    .line 80
    move-object v4, v1

    .line 81
    invoke-direct/range {v4 .. v15}, Lnse;-><init>(Lnhx;Ljava/lang/String;Lnpg;Ljava/util/concurrent/ScheduledExecutorService;Lnkl;Lnsa;Lnhl;Lnoq;Lnho;Lnfy;Ljava/util/List;)V

    .line 82
    .line 83
    .line 84
    new-instance v2, Lnhh;

    .line 85
    .line 86
    invoke-direct {v2}, Lnhh;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v3, "Child Subchannel started"

    .line 90
    .line 91
    iput-object v3, v2, Lnhh;->a:Ljava/lang/Object;

    .line 92
    .line 93
    sget-object v3, Lnhi;->b:Lnhi;

    .line 94
    .line 95
    iput-object v3, v2, Lnhh;->b:Ljava/lang/Object;

    .line 96
    .line 97
    iget-object v3, v0, Lnoc;->i:Lntg;

    .line 98
    .line 99
    iget-object v3, v3, Lntg;->l:Lnxv;

    .line 100
    .line 101
    invoke-interface {v3}, Lnxv;->a()J

    .line 102
    .line 103
    .line 104
    move-result-wide v3

    .line 105
    invoke-virtual {v2, v3, v4}, Lnhh;->b(J)V

    .line 106
    .line 107
    .line 108
    iput-object v1, v2, Lnhh;->c:Ljava/lang/Object;

    .line 109
    .line 110
    invoke-virtual {v2}, Lnhh;->a()Lnhj;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    iget-object v3, v0, Lnoc;->i:Lntg;

    .line 115
    .line 116
    iget-object v3, v3, Lntg;->E:Lnos;

    .line 117
    .line 118
    invoke-virtual {v3, v2}, Lnos;->b(Lnhj;)V

    .line 119
    .line 120
    .line 121
    iput-object v1, v0, Lnoc;->f:Lnse;

    .line 122
    .line 123
    iget-object v2, v0, Lnoc;->i:Lntg;

    .line 124
    .line 125
    iget-object v2, v2, Lntg;->G:Lnhl;

    .line 126
    .line 127
    iget-object v2, v2, Lnhl;->e:Ljava/util/concurrent/ConcurrentMap;

    .line 128
    .line 129
    invoke-static {v2, v1}, Lnhl;->b(Ljava/util/Map;Lnhn;)V

    .line 130
    .line 131
    .line 132
    iget-object v0, v0, Lnoc;->i:Lntg;

    .line 133
    .line 134
    iget-object v0, v0, Lntg;->u:Ljava/util/Set;

    .line 135
    .line 136
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    return-void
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

.method public final d(Ljava/util/List;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lnoc;->i:Lntg;

    .line 2
    .line 3
    iget-object v0, v0, Lntg;->m:Lnkl;

    .line 4
    .line 5
    invoke-virtual {v0}, Lnkl;->c()V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lnoc;->e:Ljava/util/List;

    .line 9
    .line 10
    iget-object p0, p0, Lnoc;->f:Lnse;

    .line 11
    .line 12
    const-string v0, "newAddressGroups"

    .line 13
    .line 14
    invoke-static {p1, v0}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "newAddressGroups contains null entry"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lnse;->b(Ljava/util/List;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x1

    .line 27
    xor-int/2addr v0, v1

    .line 28
    const-string v2, "newAddressGroups is empty"

    .line 29
    .line 30
    invoke-static {v0, v2}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object v0, p0, Lnse;->g:Lnkl;

    .line 43
    .line 44
    new-instance v2, Lnrv;

    .line 45
    .line 46
    invoke-direct {v2, p0, p1, v1}, Lnrv;-><init>(Lnse;Ljava/util/List;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v2}, Lnkl;->execute(Ljava/lang/Runnable;)V

    .line 50
    .line 51
    .line 52
    return-void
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

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lnoc;->b:Lnho;

    .line 2
    .line 3
    invoke-virtual {p0}, Lnho;->toString()Ljava/lang/String;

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
.end method
