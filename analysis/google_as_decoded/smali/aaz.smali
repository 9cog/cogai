.class public final Laaz;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Laay;

.field private b:Lox;

.field private final c:Ljava/lang/ref/WeakReference;

.field private d:I

.field private e:Z

.field private f:Z

.field private final g:Ljava/util/ArrayList;

.field private final h:Lope;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p0, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Labc;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Laaz;-><init>()V

    new-instance v0, Lox;

    .line 3
    invoke-direct {v0}, Lox;-><init>()V

    iput-object v0, p0, Laaz;->b:Lox;

    sget-object v0, Laay;->b:Laay;

    iput-object v0, p0, Laaz;->a:Laay;

    new-instance v0, Ljava/util/ArrayList;

    .line 4
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Laaz;->g:Ljava/util/ArrayList;

    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Laaz;->c:Ljava/lang/ref/WeakReference;

    sget-object p1, Laay;->b:Laay;

    .line 6
    invoke-static {p1}, Lopf;->a(Ljava/lang/Object;)Lope;

    move-result-object p1

    iput-object p1, p0, Laaz;->h:Lope;

    return-void
.end method

.method private final f(Labb;)Laay;
    .locals 3

    .line 1
    iget-object v0, p0, Laaz;->b:Lox;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lox;->c(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v0, v0, Lox;->a:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lpa;

    .line 17
    .line 18
    iget-object p1, p1, Lpa;->d:Lpa;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p1, v2

    .line 22
    :goto_0
    if-eqz p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p1, Lpa;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Lbpd;

    .line 27
    .line 28
    iget-object p1, p1, Lbpd;->b:Ljava/lang/Object;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object p1, v2

    .line 32
    :goto_1
    iget-object v0, p0, Laaz;->g:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    iget-object v0, p0, Laaz;->g:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    add-int/lit8 v1, v1, -0x1

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    move-object v2, v0

    .line 53
    check-cast v2, Laay;

    .line 54
    .line 55
    :cond_2
    iget-object p0, p0, Laaz;->a:Laay;

    .line 56
    .line 57
    check-cast p1, Laay;

    .line 58
    .line 59
    invoke-static {p0, p1}, Lwn;->u(Laay;Laay;)Laay;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0, v2}, Lwn;->u(Laay;Laay;)Laay;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0
    .line 68
    .line 69
.end method

.method private final g(Laay;)V
    .locals 3

    .line 1
    iget-object v0, p0, Laaz;->a:Laay;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Laaz;->c:Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Labc;

    .line 14
    .line 15
    iget-object v1, p0, Laaz;->a:Laay;

    .line 16
    .line 17
    const-string v2, "current"

    .line 18
    .line 19
    invoke-static {v1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v2, "next"

    .line 23
    .line 24
    invoke-static {p1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object v2, Laay;->b:Laay;

    .line 28
    .line 29
    if-ne v1, v2, :cond_2

    .line 30
    .line 31
    sget-object v2, Laay;->a:Laay;

    .line 32
    .line 33
    if-eq p1, v2, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v2, "State must be at least \'"

    .line 41
    .line 42
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget-object v2, Laay;->c:Laay;

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v2, "\' to be moved to \'"

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string p1, "\' in component "

    .line 59
    .line 60
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p0

    .line 74
    :cond_2
    :goto_0
    sget-object v2, Laay;->a:Laay;

    .line 75
    .line 76
    if-ne v1, v2, :cond_4

    .line 77
    .line 78
    if-ne v1, p1, :cond_3

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 82
    .line 83
    new-instance v1, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    const-string v2, "State is \'"

    .line 86
    .line 87
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    sget-object v2, Laay;->a:Laay;

    .line 91
    .line 92
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v2, "\' and cannot be moved to `"

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string p1, "` in component "

    .line 104
    .line 105
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw p0

    .line 119
    :cond_4
    :goto_1
    iput-object p1, p0, Laaz;->a:Laay;

    .line 120
    .line 121
    iget-boolean p1, p0, Laaz;->e:Z

    .line 122
    .line 123
    const/4 v0, 0x1

    .line 124
    if-nez p1, :cond_7

    .line 125
    .line 126
    iget p1, p0, Laaz;->d:I

    .line 127
    .line 128
    if-eqz p1, :cond_5

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_5
    iput-boolean v0, p0, Laaz;->e:Z

    .line 132
    .line 133
    invoke-direct {p0}, Laaz;->j()V

    .line 134
    .line 135
    .line 136
    const/4 p1, 0x0

    .line 137
    iput-boolean p1, p0, Laaz;->e:Z

    .line 138
    .line 139
    iget-object p1, p0, Laaz;->a:Laay;

    .line 140
    .line 141
    sget-object v0, Laay;->a:Laay;

    .line 142
    .line 143
    if-ne p1, v0, :cond_6

    .line 144
    .line 145
    new-instance p1, Lox;

    .line 146
    .line 147
    invoke-direct {p1}, Lox;-><init>()V

    .line 148
    .line 149
    .line 150
    iput-object p1, p0, Laaz;->b:Lox;

    .line 151
    .line 152
    :cond_6
    :goto_2
    return-void

    .line 153
    :cond_7
    :goto_3
    iput-boolean v0, p0, Laaz;->f:Z

    .line 154
    .line 155
    return-void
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

.method private final h()V
    .locals 1

    .line 1
    iget-object p0, p0, Laaz;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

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

.method private final i(Laay;)V
    .locals 0

    .line 1
    iget-object p0, p0, Laaz;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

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

.method private final j()V
    .locals 6

    .line 1
    iget-object v0, p0, Laaz;->c:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Labc;

    .line 8
    .line 9
    if-eqz v0, :cond_c

    .line 10
    .line 11
    :cond_0
    iget-object v1, p0, Laaz;->b:Lox;

    .line 12
    .line 13
    iget v2, v1, Lpe;->e:I

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget-object v1, v1, Lpe;->b:Lpa;

    .line 20
    .line 21
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, v1, Lpa;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Lbpd;

    .line 27
    .line 28
    iget-object v1, v1, Lbpd;->b:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v2, p0, Laaz;->b:Lox;

    .line 31
    .line 32
    iget-object v2, v2, Lpe;->c:Lpa;

    .line 33
    .line 34
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, v2, Lpa;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v2, Lbpd;

    .line 40
    .line 41
    iget-object v2, v2, Lbpd;->b:Ljava/lang/Object;

    .line 42
    .line 43
    if-ne v1, v2, :cond_3

    .line 44
    .line 45
    iget-object v1, p0, Laaz;->a:Laay;

    .line 46
    .line 47
    if-eq v1, v2, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    :goto_0
    iput-boolean v3, p0, Laaz;->f:Z

    .line 51
    .line 52
    iget-object v0, p0, Laaz;->h:Lope;

    .line 53
    .line 54
    iget-object p0, p0, Laaz;->a:Laay;

    .line 55
    .line 56
    invoke-virtual {v0, p0}, Lope;->d(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    :goto_1
    iput-boolean v3, p0, Laaz;->f:Z

    .line 61
    .line 62
    iget-object v1, p0, Laaz;->a:Laay;

    .line 63
    .line 64
    iget-object v2, p0, Laaz;->b:Lox;

    .line 65
    .line 66
    iget-object v2, v2, Lpe;->b:Lpa;

    .line 67
    .line 68
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v2, v2, Lpa;->b:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v2, Lbpd;

    .line 74
    .line 75
    iget-object v2, v2, Lbpd;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, Ljava/lang/Enum;

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Laay;->compareTo(Ljava/lang/Enum;)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-gez v1, :cond_9

    .line 84
    .line 85
    iget-object v1, p0, Laaz;->b:Lox;

    .line 86
    .line 87
    new-instance v2, Loz;

    .line 88
    .line 89
    iget-object v4, v1, Lpe;->c:Lpa;

    .line 90
    .line 91
    iget-object v5, v1, Lpe;->b:Lpa;

    .line 92
    .line 93
    invoke-direct {v2, v4, v5}, Loz;-><init>(Lpa;Lpa;)V

    .line 94
    .line 95
    .line 96
    iget-object v1, v1, Lpe;->d:Ljava/util/WeakHashMap;

    .line 97
    .line 98
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v1, v2, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    :cond_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-eqz v1, :cond_9

    .line 110
    .line 111
    iget-boolean v1, p0, Laaz;->f:Z

    .line 112
    .line 113
    if-nez v1, :cond_9

    .line 114
    .line 115
    invoke-virtual {v2}, Lpc;->c()Ljava/util/Map$Entry;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    const-string v3, "next()"

    .line 120
    .line 121
    invoke-static {v1, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    check-cast v1, Lpa;

    .line 125
    .line 126
    iget-object v3, v1, Lpa;->a:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v3, Labb;

    .line 129
    .line 130
    iget-object v1, v1, Lpa;->b:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v1, Lbpd;

    .line 133
    .line 134
    :goto_2
    iget-object v4, v1, Lbpd;->b:Ljava/lang/Object;

    .line 135
    .line 136
    iget-object v5, p0, Laaz;->a:Laay;

    .line 137
    .line 138
    check-cast v4, Laay;

    .line 139
    .line 140
    invoke-virtual {v4, v5}, Laay;->compareTo(Ljava/lang/Enum;)I

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    if-lez v4, :cond_4

    .line 145
    .line 146
    iget-boolean v4, p0, Laaz;->f:Z

    .line 147
    .line 148
    if-nez v4, :cond_4

    .line 149
    .line 150
    iget-object v4, p0, Laaz;->b:Lox;

    .line 151
    .line 152
    invoke-virtual {v4, v3}, Lox;->c(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    if-eqz v4, :cond_4

    .line 157
    .line 158
    iget-object v4, v1, Lbpd;->b:Ljava/lang/Object;

    .line 159
    .line 160
    const-string v5, "state"

    .line 161
    .line 162
    invoke-static {v4, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    check-cast v4, Laay;

    .line 166
    .line 167
    invoke-virtual {v4}, Laay;->ordinal()I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    const/4 v5, 0x2

    .line 172
    if-eq v4, v5, :cond_7

    .line 173
    .line 174
    const/4 v5, 0x3

    .line 175
    if-eq v4, v5, :cond_6

    .line 176
    .line 177
    const/4 v5, 0x4

    .line 178
    if-eq v4, v5, :cond_5

    .line 179
    .line 180
    const/4 v4, 0x0

    .line 181
    goto :goto_3

    .line 182
    :cond_5
    sget-object v4, Laax;->ON_PAUSE:Laax;

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_6
    sget-object v4, Laax;->ON_STOP:Laax;

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_7
    sget-object v4, Laax;->ON_DESTROY:Laax;

    .line 189
    .line 190
    :goto_3
    if-eqz v4, :cond_8

    .line 191
    .line 192
    invoke-virtual {v4}, Laax;->a()Laay;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    invoke-direct {p0, v5}, Laaz;->i(Laay;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1, v0, v4}, Lbpd;->d(Labc;Laax;)V

    .line 200
    .line 201
    .line 202
    invoke-direct {p0}, Laaz;->h()V

    .line 203
    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 207
    .line 208
    iget-object v0, v1, Lbpd;->b:Ljava/lang/Object;

    .line 209
    .line 210
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    const-string v1, "no event down from "

    .line 218
    .line 219
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw p0

    .line 227
    :cond_9
    iget-object v1, p0, Laaz;->b:Lox;

    .line 228
    .line 229
    iget-object v1, v1, Lpe;->c:Lpa;

    .line 230
    .line 231
    iget-boolean v2, p0, Laaz;->f:Z

    .line 232
    .line 233
    if-nez v2, :cond_0

    .line 234
    .line 235
    if-eqz v1, :cond_0

    .line 236
    .line 237
    iget-object v2, p0, Laaz;->a:Laay;

    .line 238
    .line 239
    iget-object v1, v1, Lpa;->b:Ljava/lang/Object;

    .line 240
    .line 241
    check-cast v1, Lbpd;

    .line 242
    .line 243
    iget-object v1, v1, Lbpd;->b:Ljava/lang/Object;

    .line 244
    .line 245
    check-cast v1, Ljava/lang/Enum;

    .line 246
    .line 247
    invoke-virtual {v2, v1}, Laay;->compareTo(Ljava/lang/Enum;)I

    .line 248
    .line 249
    .line 250
    move-result v1

    .line 251
    if-lez v1, :cond_0

    .line 252
    .line 253
    iget-object v1, p0, Laaz;->b:Lox;

    .line 254
    .line 255
    invoke-virtual {v1}, Lpe;->e()Lpb;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    :cond_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    if-eqz v2, :cond_0

    .line 264
    .line 265
    iget-boolean v2, p0, Laaz;->f:Z

    .line 266
    .line 267
    if-nez v2, :cond_0

    .line 268
    .line 269
    invoke-virtual {v1}, Lpb;->a()Ljava/util/Map$Entry;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    check-cast v2, Lpa;

    .line 274
    .line 275
    iget-object v3, v2, Lpa;->a:Ljava/lang/Object;

    .line 276
    .line 277
    check-cast v3, Labb;

    .line 278
    .line 279
    iget-object v2, v2, Lpa;->b:Ljava/lang/Object;

    .line 280
    .line 281
    check-cast v2, Lbpd;

    .line 282
    .line 283
    :goto_4
    iget-object v4, v2, Lbpd;->b:Ljava/lang/Object;

    .line 284
    .line 285
    iget-object v5, p0, Laaz;->a:Laay;

    .line 286
    .line 287
    check-cast v4, Laay;

    .line 288
    .line 289
    invoke-virtual {v4, v5}, Laay;->compareTo(Ljava/lang/Enum;)I

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    if-gez v4, :cond_a

    .line 294
    .line 295
    iget-boolean v4, p0, Laaz;->f:Z

    .line 296
    .line 297
    if-nez v4, :cond_a

    .line 298
    .line 299
    iget-object v4, p0, Laaz;->b:Lox;

    .line 300
    .line 301
    invoke-virtual {v4, v3}, Lox;->c(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    if-eqz v4, :cond_a

    .line 306
    .line 307
    iget-object v4, v2, Lbpd;->b:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v4, Laay;

    .line 310
    .line 311
    invoke-direct {p0, v4}, Laaz;->i(Laay;)V

    .line 312
    .line 313
    .line 314
    iget-object v4, v2, Lbpd;->b:Ljava/lang/Object;

    .line 315
    .line 316
    check-cast v4, Laay;

    .line 317
    .line 318
    invoke-static {v4}, Laaw;->a(Laay;)Laax;

    .line 319
    .line 320
    .line 321
    move-result-object v4

    .line 322
    if-eqz v4, :cond_b

    .line 323
    .line 324
    invoke-virtual {v2, v0, v4}, Lbpd;->d(Labc;Laax;)V

    .line 325
    .line 326
    .line 327
    invoke-direct {p0}, Laaz;->h()V

    .line 328
    .line 329
    .line 330
    goto :goto_4

    .line 331
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 332
    .line 333
    iget-object v0, v2, Lbpd;->b:Ljava/lang/Object;

    .line 334
    .line 335
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    const-string v1, "no event up from "

    .line 343
    .line 344
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    throw p0

    .line 352
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 353
    .line 354
    const-string v0, "LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state."

    .line 355
    .line 356
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    throw p0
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

.method private static k(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lou;->au()Lou;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lou;->av()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const-string v0, "Method "

    .line 13
    .line 14
    const-string v1, " must be called on the main thread"

    .line 15
    .line 16
    invoke-static {p0, v0, v1}, La;->am(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method


# virtual methods
.method public final a(Labb;)V
    .locals 6

    .line 1
    const-string v0, "observer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "addObserver"

    .line 7
    .line 8
    invoke-static {v0}, Laaz;->k(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Laaz;->a:Laay;

    .line 12
    .line 13
    sget-object v1, Laay;->a:Laay;

    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    sget-object v1, Laay;->b:Laay;

    .line 18
    .line 19
    :cond_0
    new-instance v0, Lbpd;

    .line 20
    .line 21
    invoke-direct {v0, p1, v1}, Lbpd;-><init>(Labb;Laay;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Laaz;->b:Lox;

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Lox;->a(Ljava/lang/Object;)Lpa;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    iget-object v1, v2, Lpa;->b:Ljava/lang/Object;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v2, v1, Lox;->a:Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-virtual {v1, p1, v0}, Lpe;->d(Ljava/lang/Object;Ljava/lang/Object;)Lpa;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v2, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    :goto_0
    check-cast v1, Lbpd;

    .line 46
    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    goto/16 :goto_4

    .line 50
    .line 51
    :cond_2
    iget-object v1, p0, Laaz;->c:Ljava/lang/ref/WeakReference;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Labc;

    .line 58
    .line 59
    if-eqz v1, :cond_8

    .line 60
    .line 61
    iget v2, p0, Laaz;->d:I

    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    if-nez v2, :cond_4

    .line 65
    .line 66
    iget-boolean v2, p0, Laaz;->e:Z

    .line 67
    .line 68
    if-eqz v2, :cond_3

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    const/4 v2, 0x0

    .line 72
    goto :goto_2

    .line 73
    :cond_4
    :goto_1
    move v2, v3

    .line 74
    :goto_2
    invoke-direct {p0, p1}, Laaz;->f(Labb;)Laay;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    iget v5, p0, Laaz;->d:I

    .line 79
    .line 80
    add-int/2addr v5, v3

    .line 81
    iput v5, p0, Laaz;->d:I

    .line 82
    .line 83
    :goto_3
    iget-object v3, v0, Lbpd;->b:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v3, Laay;

    .line 86
    .line 87
    invoke-virtual {v3, v4}, Laay;->compareTo(Ljava/lang/Enum;)I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-gez v3, :cond_6

    .line 92
    .line 93
    iget-object v3, p0, Laaz;->b:Lox;

    .line 94
    .line 95
    invoke-virtual {v3, p1}, Lox;->c(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_6

    .line 100
    .line 101
    iget-object v3, v0, Lbpd;->b:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v3, Laay;

    .line 104
    .line 105
    invoke-direct {p0, v3}, Laaz;->i(Laay;)V

    .line 106
    .line 107
    .line 108
    iget-object v3, v0, Lbpd;->b:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v3, Laay;

    .line 111
    .line 112
    invoke-static {v3}, Laaw;->a(Laay;)Laax;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    if-eqz v3, :cond_5

    .line 117
    .line 118
    invoke-virtual {v0, v1, v3}, Lbpd;->d(Labc;Laax;)V

    .line 119
    .line 120
    .line 121
    invoke-direct {p0}, Laaz;->h()V

    .line 122
    .line 123
    .line 124
    invoke-direct {p0, p1}, Laaz;->f(Labb;)Laay;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    goto :goto_3

    .line 129
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 130
    .line 131
    iget-object p1, v0, Lbpd;->b:Ljava/lang/Object;

    .line 132
    .line 133
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    const-string v0, "no event up from "

    .line 141
    .line 142
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw p0

    .line 150
    :cond_6
    if-nez v2, :cond_7

    .line 151
    .line 152
    invoke-direct {p0}, Laaz;->j()V

    .line 153
    .line 154
    .line 155
    :cond_7
    iget p1, p0, Laaz;->d:I

    .line 156
    .line 157
    add-int/lit8 p1, p1, -0x1

    .line 158
    .line 159
    iput p1, p0, Laaz;->d:I

    .line 160
    .line 161
    :cond_8
    :goto_4
    return-void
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

.method public final b(Laax;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "handleLifecycleEvent"

    .line 7
    .line 8
    invoke-static {v0}, Laaz;->k(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Laax;->a()Laay;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, p1}, Laaz;->g(Laay;)V

    .line 16
    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final c(Laay;)V
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "markState"

    .line 7
    .line 8
    invoke-static {v0}, Laaz;->k(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Laaz;->e(Laay;)V

    .line 12
    .line 13
    .line 14
    return-void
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

.method public final d(Labb;)V
    .locals 1

    .line 1
    const-string v0, "observer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "removeObserver"

    .line 7
    .line 8
    invoke-static {v0}, Laaz;->k(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Laaz;->b:Lox;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lpe;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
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

.method public final e(Laay;)V
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "setCurrentState"

    .line 7
    .line 8
    invoke-static {v0}, Laaz;->k(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Laaz;->g(Laay;)V

    .line 12
    .line 13
    .line 14
    return-void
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
