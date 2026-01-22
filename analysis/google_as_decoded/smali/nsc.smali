.class final Lnsc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnts;


# instance fields
.field final a:Lnpn;

.field b:Z

.field final synthetic c:Lnse;


# direct methods
.method public constructor <init>(Lnse;Lnpn;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnsc;->c:Lnse;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lnsc;->b:Z

    .line 8
    .line 9
    iput-object p2, p0, Lnsc;->a:Lnpn;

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


# virtual methods
.method public final a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lnsc;->c:Lnse;

    .line 2
    .line 3
    iget-object p0, p0, Lnsc;->a:Lnpn;

    .line 4
    .line 5
    invoke-virtual {v0, p0, p1}, Lnse;->g(Lnpn;Z)V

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lnsc;->c:Lnse;

    .line 2
    .line 3
    iget-object v0, v0, Lnse;->d:Lnfy;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    const-string v2, "READY"

    .line 7
    .line 8
    invoke-virtual {v0, v1, v2}, Lnfy;->a(ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lnru;

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    invoke-direct {v0, p0, v1}, Lnru;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lnsc;->c:Lnse;

    .line 18
    .line 19
    iget-object p0, p0, Lnse;->g:Lnkl;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lnkl;->execute(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void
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

.method public final c(Lnkf;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lnsc;->a:Lnpn;

    .line 2
    .line 3
    invoke-interface {v0}, Lnpn;->c()Lnho;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1}, Lnse;->k(Lnkf;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lnsc;->c:Lnse;

    .line 16
    .line 17
    iget-object v1, v1, Lnse;->d:Lnfy;

    .line 18
    .line 19
    const-string v2, "{0} SHUTDOWN with {1}"

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    invoke-virtual {v1, v3, v2, v0}, Lnfy;->b(ILjava/lang/String;[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lnsc;->b:Z

    .line 27
    .line 28
    new-instance v0, Lnrv;

    .line 29
    .line 30
    invoke-direct {v0, p0, p1, v3}, Lnrv;-><init>(Ljava/lang/Object;Lnkf;I)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lnsc;->c:Lnse;

    .line 34
    .line 35
    iget-object p0, p0, Lnse;->g:Lnkl;

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lnkl;->execute(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final d()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lnsc;->b:Z

    .line 2
    .line 3
    const-string v1, "transportShutdown() must be called before transportTerminated()."

    .line 4
    .line 5
    invoke-static {v0, v1}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lnsc;->a:Lnpn;

    .line 9
    .line 10
    invoke-interface {v0}, Lnpn;->c()Lnho;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lnsc;->c:Lnse;

    .line 19
    .line 20
    iget-object v1, v1, Lnse;->d:Lnfy;

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    const-string v3, "{0} Terminated"

    .line 24
    .line 25
    invoke-virtual {v1, v2, v3, v0}, Lnfy;->b(ILjava/lang/String;[Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lnsc;->c:Lnse;

    .line 29
    .line 30
    iget-object v0, v0, Lnse;->c:Lnhl;

    .line 31
    .line 32
    iget-object v0, v0, Lnhl;->f:Ljava/util/concurrent/ConcurrentMap;

    .line 33
    .line 34
    iget-object v1, p0, Lnsc;->a:Lnpn;

    .line 35
    .line 36
    invoke-static {v0, v1}, Lnhl;->c(Ljava/util/Map;Lnhn;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lnsc;->c:Lnse;

    .line 40
    .line 41
    iget-object v1, p0, Lnsc;->a:Lnpn;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v0, v1, v2}, Lnse;->g(Lnpn;Z)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lnsc;->c:Lnse;

    .line 48
    .line 49
    iget-object v0, v0, Lnse;->f:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_0

    .line 60
    .line 61
    iget-object v0, p0, Lnsc;->c:Lnse;

    .line 62
    .line 63
    new-instance v1, Lnru;

    .line 64
    .line 65
    const/4 v2, 0x5

    .line 66
    invoke-direct {v1, p0, v2}, Lnru;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    iget-object p0, v0, Lnse;->g:Lnkl;

    .line 70
    .line 71
    invoke-virtual {p0, v1}, Lnkl;->execute(Ljava/lang/Runnable;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Logl;

    .line 80
    .line 81
    const/4 p0, 0x0

    .line 82
    throw p0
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
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-object p0, p0, Lnsc;->c:Lnse;

    .line 2
    .line 3
    iget-object p0, p0, Lnse;->f:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Logl;

    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    throw p0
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
