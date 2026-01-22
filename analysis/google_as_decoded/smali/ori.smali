.class public Lori;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final e:Lojc;

.field public final f:Lojc;

.field public final g:Lojc;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lojd;->a:Lojd;

    .line 5
    .line 6
    new-instance v1, Lojc;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0}, Lojc;-><init>(Ljava/lang/Object;Logl;)V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, Lori;->e:Lojc;

    .line 12
    .line 13
    sget-object v0, Lojd;->a:Lojd;

    .line 14
    .line 15
    new-instance v1, Lojc;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0}, Lojc;-><init>(Ljava/lang/Object;Logl;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lori;->f:Lojc;

    .line 21
    .line 22
    new-instance v1, Lojc;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v1, v2, v0}, Lojc;-><init>(Ljava/lang/Object;Logl;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lori;->g:Lojc;

    .line 29
    .line 30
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


# virtual methods
.method public bF()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lori;->f()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of p0, p0, Lorm;

    .line 6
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

.method public final f()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lori;->e:Lojc;

    .line 2
    .line 3
    iget-object p0, p0, Lojc;->a:Ljava/lang/Object;

    .line 4
    .line 5
    return-object p0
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

.method public final g()Lori;
    .locals 7

    .line 1
    :cond_0
    iget-object v0, p0, Lori;->f:Lojc;

    .line 2
    .line 3
    iget-object v0, v0, Lojc;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lori;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    move-object v2, v0

    .line 9
    :goto_0
    move-object v3, v1

    .line 10
    :goto_1
    iget-object v4, v2, Lori;->e:Lojc;

    .line 11
    .line 12
    iget-object v4, v4, Lojc;->a:Ljava/lang/Object;

    .line 13
    .line 14
    if-ne v4, p0, :cond_2

    .line 15
    .line 16
    if-ne v0, v2, :cond_1

    .line 17
    .line 18
    return-object v2

    .line 19
    :cond_1
    iget-object v1, p0, Lori;->f:Lojc;

    .line 20
    .line 21
    invoke-virtual {v1, v0, v2}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    return-object v2

    .line 28
    :cond_2
    invoke-virtual {p0}, Lori;->bF()Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_3

    .line 33
    .line 34
    return-object v1

    .line 35
    :cond_3
    instance-of v5, v4, Lorm;

    .line 36
    .line 37
    if-eqz v5, :cond_5

    .line 38
    .line 39
    if-eqz v3, :cond_4

    .line 40
    .line 41
    check-cast v4, Lorm;

    .line 42
    .line 43
    iget-object v4, v4, Lorm;->a:Lori;

    .line 44
    .line 45
    iget-object v5, v3, Lori;->e:Lojc;

    .line 46
    .line 47
    invoke-virtual {v5, v2, v4}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    move-object v2, v3

    .line 54
    goto :goto_0

    .line 55
    :cond_4
    iget-object v2, v2, Lori;->f:Lojc;

    .line 56
    .line 57
    iget-object v2, v2, Lojc;->a:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v2, Lori;

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_5
    const-string v3, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"

    .line 63
    .line 64
    invoke-static {v4, v3}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    move-object v3, v4

    .line 68
    check-cast v3, Lori;

    .line 69
    .line 70
    move-object v6, v3

    .line 71
    move-object v3, v2

    .line 72
    move-object v2, v6

    .line 73
    goto :goto_1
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
.end method

.method public final h()Lori;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lori;->f()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lorm;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    check-cast v0, Lorm;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object p0, v0, Lorm;->a:Lori;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"

    .line 20
    .line 21
    invoke-static {p0, v0}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p0, Lori;

    .line 25
    .line 26
    return-object p0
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

.method public final i()Lori;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lori;->g()Lori;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lori;->f:Lojc;

    .line 8
    .line 9
    iget-object p0, p0, Lojc;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lori;

    .line 12
    .line 13
    :goto_0
    invoke-virtual {p0}, Lori;->bF()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    iget-object p0, p0, Lori;->f:Lojc;

    .line 21
    .line 22
    iget-object p0, p0, Lojc;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lori;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-object v0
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

.method public final j(I)V
    .locals 1

    .line 1
    new-instance v0, Lorf;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lorf;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Lori;->l(Lori;I)Z

    .line 7
    .line 8
    .line 9
    return-void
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

.method public final k(Lori;)V
    .locals 2

    .line 1
    :cond_0
    iget-object v0, p1, Lori;->f:Lojc;

    .line 2
    .line 3
    iget-object v0, v0, Lojc;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lori;

    .line 6
    .line 7
    invoke-virtual {p0}, Lori;->f()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eq v1, p1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    iget-object v1, p1, Lori;->f:Lojc;

    .line 15
    .line 16
    invoke-virtual {v1, v0, p0}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lori;->bF()Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, Lori;->g()Lori;

    .line 29
    .line 30
    .line 31
    :cond_2
    :goto_0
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

.method public final l(Lori;I)Z
    .locals 3

    .line 1
    :cond_0
    invoke-virtual {p0}, Lori;->i()Lori;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lorf;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    move-object p0, v0

    .line 11
    check-cast p0, Lorf;

    .line 12
    .line 13
    iget p0, p0, Lorf;->a:I

    .line 14
    .line 15
    and-int/2addr p0, p2

    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez p0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2}, Lori;->l(Lori;I)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return v2

    .line 27
    :cond_2
    :goto_0
    move v2, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_3
    iget-object v1, p1, Lori;->f:Lojc;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lojc;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p1, Lori;->e:Lojc;

    .line 35
    .line 36
    invoke-virtual {v1, p0}, Lojc;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, v0, Lori;->e:Lojc;

    .line 40
    .line 41
    invoke-virtual {v0, p0, p1}, Lojc;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Lori;->k(Lori;)V

    .line 48
    .line 49
    .line 50
    :goto_1
    return v2
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Lorh;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lorh;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lokl;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, "@"

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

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
.end method
