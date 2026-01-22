.class final Lnse;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnhn;


# instance fields
.field public final a:Lnsa;

.field public final b:Ljava/util/concurrent/ScheduledExecutorService;

.field public final c:Lnhl;

.field public final d:Lnfy;

.field public final e:Z

.field public final f:Ljava/util/List;

.field public final g:Lnkl;

.field public final h:Lnsb;

.field public volatile i:Ljava/util/List;

.field public final j:Lkzz;

.field public k:Lntt;

.field public final l:Ljava/util/Collection;

.field public final m:Lnro;

.field public n:Lnpn;

.field public volatile o:Lntt;

.field public volatile p:Lngj;

.field public q:Lnkf;

.field public volatile r:Lnfs;

.field public s:Lnqr;

.field public t:Lpar;

.field public u:Lpar;

.field private final v:Lnho;

.field private final w:Ljava/lang/String;

.field private final x:Lnpg;

.field private final y:Lnoq;


# direct methods
.method public constructor <init>(Lnhx;Ljava/lang/String;Lnpg;Ljava/util/concurrent/ScheduledExecutorService;Lnkl;Lnsa;Lnhl;Lnoq;Lnho;Lnfy;Ljava/util/List;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lnse;->l:Ljava/util/Collection;

    .line 10
    .line 11
    new-instance v0, Lnrt;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lnrt;-><init>(Lnse;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lnse;->m:Lnro;

    .line 17
    .line 18
    sget-object v0, Lngi;->d:Lngi;

    .line 19
    .line 20
    invoke-static {v0}, Lngj;->a(Lngi;)Lngj;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lnse;->p:Lngj;

    .line 25
    .line 26
    iget-object v0, p1, Lnhx;->a:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v2, 0x1

    .line 33
    xor-int/2addr v1, v2

    .line 34
    const-string v3, "addressGroups is empty"

    .line 35
    .line 36
    invoke-static {v1, v3}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const-string v1, "addressGroups contains null entry"

    .line 40
    .line 41
    invoke-static {v0, v1}, Lnse;->b(Ljava/util/List;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance v1, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v1}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lnse;->i:Ljava/util/List;

    .line 54
    .line 55
    new-instance v1, Lnsb;

    .line 56
    .line 57
    invoke-direct {v1, v0}, Lnsb;-><init>(Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lnse;->h:Lnsb;

    .line 61
    .line 62
    iput-object p2, p0, Lnse;->w:Ljava/lang/String;

    .line 63
    .line 64
    iput-object p3, p0, Lnse;->x:Lnpg;

    .line 65
    .line 66
    iput-object p4, p0, Lnse;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 67
    .line 68
    new-instance p2, Lkzz;

    .line 69
    .line 70
    invoke-direct {p2}, Lkzz;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p2, p0, Lnse;->j:Lkzz;

    .line 74
    .line 75
    iput-object p5, p0, Lnse;->g:Lnkl;

    .line 76
    .line 77
    iput-object p6, p0, Lnse;->a:Lnsa;

    .line 78
    .line 79
    iput-object p7, p0, Lnse;->c:Lnhl;

    .line 80
    .line 81
    iput-object p8, p0, Lnse;->y:Lnoq;

    .line 82
    .line 83
    iput-object p9, p0, Lnse;->v:Lnho;

    .line 84
    .line 85
    iput-object p10, p0, Lnse;->d:Lnfy;

    .line 86
    .line 87
    iput-object p11, p0, Lnse;->f:Ljava/util/List;

    .line 88
    .line 89
    sget-object p2, Lnii;->c:Lnhw;

    .line 90
    .line 91
    const/4 p3, 0x0

    .line 92
    move p4, p3

    .line 93
    :goto_0
    iget-object p5, p1, Lnhx;->c:[[Ljava/lang/Object;

    .line 94
    .line 95
    array-length p6, p5

    .line 96
    if-ge p4, p6, :cond_1

    .line 97
    .line 98
    aget-object p5, p5, p4

    .line 99
    .line 100
    aget-object p5, p5, p3

    .line 101
    .line 102
    invoke-virtual {p2, p5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p5

    .line 106
    if-eqz p5, :cond_0

    .line 107
    .line 108
    iget-object p1, p1, Lnhx;->c:[[Ljava/lang/Object;

    .line 109
    .line 110
    aget-object p1, p1, p4

    .line 111
    .line 112
    aget-object p1, p1, v2

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_0
    add-int/lit8 p4, p4, 0x1

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_1
    iget-object p1, p2, Lnhw;->a:Ljava/lang/Object;

    .line 119
    .line 120
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 121
    .line 122
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iput-boolean p1, p0, Lnse;->e:Z

    .line 127
    .line 128
    return-void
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
.end method

.method public static b(Ljava/util/List;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, p1}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-void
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

.method static bridge synthetic j(Lnse;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lnse;->n:Lnpn;

    .line 3
    .line 4
    return-void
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

.method public static final k(Lnkf;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lnkf;->n:Lnkc;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lnkf;->o:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const-string v1, "("

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lnkf;->o:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, ")"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v1, p0, Lnkf;->p:Ljava/lang/Throwable;

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const-string v1, "["

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lnkf;->p:Ljava/lang/Throwable;

    .line 40
    .line 41
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p0, "]"

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0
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


# virtual methods
.method public final a()Lnpe;
    .locals 3

    .line 1
    iget-object v0, p0, Lnse;->o:Lntt;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lnse;->g:Lnkl;

    .line 7
    .line 8
    new-instance v1, Lnru;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, p0, v2}, Lnru;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lnkl;->execute(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final c()Lnho;
    .locals 0

    .line 1
    iget-object p0, p0, Lnse;->v:Lnho;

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

.method public final d(Lngi;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lnse;->g:Lnkl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lnkl;->c()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lngj;->a(Lngi;)Lngj;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lnse;->e(Lngj;)V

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

.method public final e(Lngj;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lnse;->g:Lnkl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lnkl;->c()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lnse;->p:Lngj;

    .line 7
    .line 8
    iget-object v0, v0, Lngj;->a:Lngi;

    .line 9
    .line 10
    iget-object v1, p1, Lngj;->a:Lngi;

    .line 11
    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, Lnse;->p:Lngj;

    .line 15
    .line 16
    iget-object v0, v0, Lngj;->a:Lngi;

    .line 17
    .line 18
    sget-object v1, Lngi;->e:Lngi;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    move v0, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v3, "Cannot transition out of SHUTDOWN to "

    .line 31
    .line 32
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {v0, v1}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-boolean v0, p0, Lnse;->e:Z

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-object v0, p1, Lngj;->a:Lngi;

    .line 44
    .line 45
    sget-object v1, Lngi;->c:Lngi;

    .line 46
    .line 47
    if-ne v0, v1, :cond_1

    .line 48
    .line 49
    sget-object v0, Lngi;->d:Lngi;

    .line 50
    .line 51
    invoke-static {v0}, Lngj;->a(Lngi;)Lngj;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lnse;->p:Lngj;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    iput-object p1, p0, Lnse;->p:Lngj;

    .line 59
    .line 60
    :goto_1
    iget-object p0, p0, Lnse;->a:Lnsa;

    .line 61
    .line 62
    const-string v0, "listener is null"

    .line 63
    .line 64
    invoke-static {v2, v0}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, p0, Lnsa;->a:Ljava/lang/Object;

    .line 68
    .line 69
    invoke-interface {p0, p1}, Lnih;->a(Lngj;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    return-void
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
.end method

.method public final f()V
    .locals 2

    .line 1
    new-instance v0, Lnru;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, p0, v1}, Lnru;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lnse;->g:Lnkl;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lnkl;->execute(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final g(Lnpn;Z)V
    .locals 1

    .line 1
    new-instance v0, Lnrw;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lnrw;-><init>(Lnse;Lnpn;Z)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lnse;->g:Lnkl;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lnkl;->execute(Ljava/lang/Runnable;)V

    .line 9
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

.method public final h(Lnkf;)V
    .locals 2

    .line 1
    new-instance v0, Lnrv;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lnrv;-><init>(Ljava/lang/Object;Lnkf;I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lnse;->g:Lnkl;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lnkl;->execute(Ljava/lang/Runnable;)V

    .line 10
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
.end method

.method public final i()V
    .locals 8

    .line 1
    iget-object v0, p0, Lnse;->g:Lnkl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lnkl;->c()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lnse;->t:Lpar;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    const-string v1, "Should have no reconnectTask scheduled"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lnse;->h:Lnsb;

    .line 19
    .line 20
    iget v1, v0, Lnsb;->b:I

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    iget v0, v0, Lnsb;->c:I

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lnse;->j:Lkzz;

    .line 29
    .line 30
    invoke-virtual {v0}, Lkzz;->c()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lkzz;->d()V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, Lnse;->h:Lnsb;

    .line 37
    .line 38
    invoke-virtual {v0}, Lnsb;->b()Ljava/net/SocketAddress;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    instance-of v1, v0, Lnhg;

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    check-cast v0, Lnhg;

    .line 48
    .line 49
    iget-object v1, v0, Lnhg;->b:Ljava/net/InetSocketAddress;

    .line 50
    .line 51
    move-object v7, v1

    .line 52
    move-object v1, v0

    .line 53
    move-object v0, v7

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move-object v1, v2

    .line 56
    :goto_1
    iget-object v3, p0, Lnse;->h:Lnsb;

    .line 57
    .line 58
    invoke-virtual {v3}, Lnsb;->a()Lnfs;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    sget-object v4, Lngy;->a:Lnfr;

    .line 63
    .line 64
    invoke-virtual {v3, v4}, Lnfs;->a(Lnfr;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    check-cast v4, Ljava/lang/String;

    .line 69
    .line 70
    new-instance v5, Lnpf;

    .line 71
    .line 72
    invoke-direct {v5}, Lnpf;-><init>()V

    .line 73
    .line 74
    .line 75
    if-nez v4, :cond_3

    .line 76
    .line 77
    iget-object v4, p0, Lnse;->w:Ljava/lang/String;

    .line 78
    .line 79
    :cond_3
    const-string v6, "authority"

    .line 80
    .line 81
    invoke-static {v4, v6}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iput-object v4, v5, Lnpf;->a:Ljava/lang/String;

    .line 85
    .line 86
    iput-object v3, v5, Lnpf;->b:Lnfs;

    .line 87
    .line 88
    iput-object v2, v5, Lnpf;->c:Ljava/lang/String;

    .line 89
    .line 90
    iput-object v1, v5, Lnpf;->d:Lnhg;

    .line 91
    .line 92
    new-instance v1, Lnsd;

    .line 93
    .line 94
    invoke-direct {v1}, Lnsd;-><init>()V

    .line 95
    .line 96
    .line 97
    iget-object v2, p0, Lnse;->v:Lnho;

    .line 98
    .line 99
    iput-object v2, v1, Lnsd;->a:Lnho;

    .line 100
    .line 101
    iget-object v2, p0, Lnse;->x:Lnpg;

    .line 102
    .line 103
    new-instance v3, Lnrz;

    .line 104
    .line 105
    invoke-interface {v2, v0, v5, v1}, Lnpg;->a(Ljava/net/SocketAddress;Lnpf;Lnfy;)Lnpn;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iget-object v2, p0, Lnse;->y:Lnoq;

    .line 110
    .line 111
    invoke-direct {v3, v0, v2}, Lnrz;-><init>(Lnpn;Lnoq;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v3}, Lnpn;->c()Lnho;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    iput-object v0, v1, Lnsd;->a:Lnho;

    .line 119
    .line 120
    iget-object v0, p0, Lnse;->c:Lnhl;

    .line 121
    .line 122
    iget-object v0, v0, Lnhl;->f:Ljava/util/concurrent/ConcurrentMap;

    .line 123
    .line 124
    invoke-static {v0, v3}, Lnhl;->b(Ljava/util/Map;Lnhn;)V

    .line 125
    .line 126
    .line 127
    iput-object v3, p0, Lnse;->n:Lnpn;

    .line 128
    .line 129
    iget-object v0, p0, Lnse;->l:Ljava/util/Collection;

    .line 130
    .line 131
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    new-instance v0, Lnsc;

    .line 135
    .line 136
    invoke-direct {v0, p0, v3}, Lnsc;-><init>(Lnse;Lnpn;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v3, v0}, Lnpn;->d(Lnts;)Ljava/lang/Runnable;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-eqz v0, :cond_4

    .line 144
    .line 145
    iget-object v2, p0, Lnse;->g:Lnkl;

    .line 146
    .line 147
    invoke-virtual {v2, v0}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 148
    .line 149
    .line 150
    :cond_4
    iget-object p0, p0, Lnse;->d:Lnfy;

    .line 151
    .line 152
    iget-object v0, v1, Lnsd;->a:Lnho;

    .line 153
    .line 154
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const/4 v1, 0x2

    .line 159
    const-string v2, "Started transport {0}"

    .line 160
    .line 161
    invoke-virtual {p0, v1, v2, v0}, Lnfy;->b(ILjava/lang/String;[Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {p0}, Lhgz;->aA(Ljava/lang/Object;)Lkzh;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lnse;->v:Lnho;

    .line 6
    .line 7
    const-string v2, "logId"

    .line 8
    .line 9
    iget-wide v3, v1, Lnho;->a:J

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, v4}, Lkzh;->f(Ljava/lang/String;J)V

    .line 12
    .line 13
    .line 14
    const-string v1, "addressGroups"

    .line 15
    .line 16
    iget-object p0, p0, Lnse;->i:Ljava/util/List;

    .line 17
    .line 18
    invoke-virtual {v0, v1, p0}, Lkzh;->b(Ljava/lang/String;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lkzh;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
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
