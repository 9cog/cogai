.class final Lnqb;
.super Lnqi;
.source "PG"


# instance fields
.field public final a:Lnid;

.field final synthetic b:Lnqc;

.field private final g:Lngt;

.field private final h:[Lngc;


# direct methods
.method public constructor <init>(Lnqc;Lnid;[Lngc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnqb;->b:Lnqc;

    .line 2
    .line 3
    invoke-direct {p0}, Lnqi;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lngt;->k()Lngt;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lnqb;->g:Lngt;

    .line 11
    .line 12
    iput-object p2, p0, Lnqb;->a:Lnid;

    .line 13
    .line 14
    iput-object p3, p0, Lnqb;->h:[Lngc;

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
.end method


# virtual methods
.method public final b(Lnrp;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lnqb;->a:Lnid;

    .line 2
    .line 3
    iget-object v0, v0, Lnid;->a:Lnfw;

    .line 4
    .line 5
    invoke-virtual {v0}, Lnfw;->f()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v0, "wait_for_ready"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lnrp;->a(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-super {p0, p1}, Lnqi;->b(Lnrp;)V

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

.method public final c(Lnkf;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lnqi;->c(Lnkf;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lnqb;->b:Lnqc;

    .line 5
    .line 6
    iget-object p1, p1, Lnqc;->a:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter p1

    .line 9
    :try_start_0
    iget-object v0, p0, Lnqb;->b:Lnqc;

    .line 10
    .line 11
    iget-object v1, v0, Lnqc;->e:Ljava/lang/Runnable;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lnqc;->g:Ljava/util/Collection;

    .line 16
    .line 17
    invoke-interface {v0, p0}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Lnqb;->b:Lnqc;

    .line 22
    .line 23
    invoke-virtual {v1}, Lnqc;->e()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lnqb;->b:Lnqc;

    .line 32
    .line 33
    iget-object v1, v0, Lnqc;->b:Lnkl;

    .line 34
    .line 35
    iget-object v0, v0, Lnqc;->d:Ljava/lang/Runnable;

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lnqb;->b:Lnqc;

    .line 41
    .line 42
    iget-object v0, v0, Lnqc;->h:Lpar;

    .line 43
    .line 44
    iget-object v0, v0, Lpar;->b:Ljava/lang/Object;

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    iget-object v0, p0, Lnqb;->b:Lnqc;

    .line 49
    .line 50
    iget-object v1, v0, Lnqc;->b:Lnkl;

    .line 51
    .line 52
    iget-object v0, v0, Lnqc;->e:Ljava/lang/Runnable;

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Lnkl;->b(Ljava/lang/Runnable;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lnqb;->b:Lnqc;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    iput-object v1, v0, Lnqc;->e:Ljava/lang/Runnable;

    .line 61
    .line 62
    :cond_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    iget-object p0, p0, Lnqb;->b:Lnqc;

    .line 64
    .line 65
    iget-object p0, p0, Lnqc;->b:Lnkl;

    .line 66
    .line 67
    invoke-virtual {p0}, Lnkl;->a()V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :catchall_0
    move-exception p0

    .line 72
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    throw p0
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

.method public final p(Lnpe;)Ljava/lang/Runnable;
    .locals 5

    .line 1
    iget-object v0, p0, Lnqb;->g:Lngt;

    .line 2
    .line 3
    invoke-virtual {v0}, Lngt;->a()Lngt;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lnqb;->a:Lnid;

    .line 8
    .line 9
    iget-object v2, v1, Lnid;->c:Lnjc;

    .line 10
    .line 11
    iget-object v3, v1, Lnid;->b:Lniy;

    .line 12
    .line 13
    iget-object v1, v1, Lnid;->a:Lnfw;

    .line 14
    .line 15
    iget-object v4, p0, Lnqb;->h:[Lngc;

    .line 16
    .line 17
    invoke-interface {p1, v2, v3, v1, v4}, Lnpe;->b(Lnjc;Lniy;Lnfw;[Lngc;)Lnpb;

    .line 18
    .line 19
    .line 20
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 21
    iget-object v1, p0, Lnqb;->g:Lngt;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lngt;->f(Lngt;)V

    .line 24
    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-object v0, p0, Lnqi;->e:Lnpb;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-string v0, "stream"

    .line 35
    .line 36
    invoke-static {p1, v0}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-super {p0, p1}, Lnqi;->t(Lnpb;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lnqi;->d:Lnpd;

    .line 43
    .line 44
    if-nez p1, :cond_1

    .line 45
    .line 46
    iput-object v1, p0, Lnqi;->f:Ljava/util/List;

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    iput-boolean v0, p0, Lnqi;->c:Z

    .line 50
    .line 51
    :cond_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    invoke-super {p0, p1}, Lnqi;->s(Lnpd;)V

    .line 55
    .line 56
    .line 57
    new-instance p1, Lnqf;

    .line 58
    .line 59
    const/4 v0, 0x0

    .line 60
    invoke-direct {p1, p0, v0}, Lnqf;-><init>(Ljava/lang/Object;I)V

    .line 61
    .line 62
    .line 63
    return-object p1

    .line 64
    :cond_2
    :goto_0
    return-object v1

    .line 65
    :catchall_0
    move-exception p1

    .line 66
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 67
    throw p1

    .line 68
    :catchall_1
    move-exception p1

    .line 69
    iget-object p0, p0, Lnqb;->g:Lngt;

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Lngt;->f(Lngt;)V

    .line 72
    .line 73
    .line 74
    throw p1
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

.method protected final q()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lnqb;->h:[Lngc;

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_0

    .line 6
    .line 7
    aget-object v1, v1, v0

    .line 8
    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
