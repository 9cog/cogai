.class public final Lije;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Llgh;

.field public c:Ljava/lang/Object;

.field private d:Z

.field private e:B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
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
.end method


# virtual methods
.method public final a()Lijf;
    .locals 3

    .line 1
    iget-object v0, p0, Lije;->a:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast v0, Llgl;

    .line 6
    .line 7
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lije;->b:Llgh;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lije;->b:Llgh;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    sget v0, Llgq;->d:I

    .line 19
    .line 20
    sget-object v0, Llmc;->a:Llgq;

    .line 21
    .line 22
    iput-object v0, p0, Lije;->b:Llgh;

    .line 23
    .line 24
    :cond_1
    :goto_0
    iget-byte v0, p0, Lije;->e:B

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    if-ne v0, v1, :cond_2

    .line 28
    .line 29
    new-instance v0, Lihv;

    .line 30
    .line 31
    iget-object v1, p0, Lije;->b:Llgh;

    .line 32
    .line 33
    iget-boolean v2, p0, Lije;->d:Z

    .line 34
    .line 35
    iget-object p0, p0, Lije;->c:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, [B

    .line 38
    .line 39
    check-cast v1, Llgq;

    .line 40
    .line 41
    invoke-direct {v0, v1, v2, p0}, Lihv;-><init>(Llgq;Z[B)V

    .line 42
    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string v0, "Missing required properties: isLastBatch"

    .line 48
    .line 49
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final b(Liny;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lije;->a:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget v0, Llgq;->d:I

    .line 6
    .line 7
    new-instance v0, Llgl;

    .line 8
    .line 9
    invoke-direct {v0}, Llgl;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lije;->a:Ljava/lang/Object;

    .line 13
    .line 14
    :cond_0
    iget-object p0, p0, Lije;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Llgl;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Llgl;->h(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final c(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lije;->d:Z

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-byte p1, p0, Lije;->e:B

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

.method public final d()Lbpj;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lije;->e()Lbpj;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Lbpj;->b:Llgh;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Llmi;->a:Llmi;

    .line 10
    .line 11
    :cond_0
    iget-object v2, v0, Lbpj;->c:Llgh;

    .line 12
    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    sget-object v2, Llmi;->a:Llmi;

    .line 16
    .line 17
    :cond_1
    invoke-virtual {v1}, Llgh;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_3

    .line 22
    .line 23
    sget-object v3, Lnfp;->a:Llhz;

    .line 24
    .line 25
    invoke-static {v3}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    new-instance v4, Lbph;

    .line 30
    .line 31
    invoke-direct {v4}, Lbph;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-interface {v3, v4}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-static {v2}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    new-instance v4, Lbpi;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-direct {v4, v2, v5}, Lbpi;-><init>(Llgh;I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v3, v4}, Lj$/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    return-object v0

    .line 55
    :cond_3
    :goto_0
    new-instance v0, Llhx;

    .line 56
    .line 57
    invoke-direct {v0}, Llhx;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v3, "entity"

    .line 61
    .line 62
    invoke-virtual {v0, v3}, Llhx;->j(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Llhx;->i(Ljava/lang/Iterable;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v2}, Llhx;->i(Ljava/lang/Iterable;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Llhx;->g()Llhz;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, Lije;->c:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-virtual {p0}, Lije;->e()Lbpj;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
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

.method public final e()Lbpj;
    .locals 4

    .line 1
    iget-byte v0, p0, Lije;->e:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    new-instance v0, Lbpj;

    .line 7
    .line 8
    iget-object v1, p0, Lije;->b:Llgh;

    .line 9
    .line 10
    iget-object v2, p0, Lije;->c:Ljava/lang/Object;

    .line 11
    .line 12
    iget-object v3, p0, Lije;->a:Ljava/lang/Object;

    .line 13
    .line 14
    iget-boolean p0, p0, Lije;->d:Z

    .line 15
    .line 16
    check-cast v3, Llgh;

    .line 17
    .line 18
    check-cast v2, Llgh;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2, v3, p0}, Lbpj;-><init>(Llgh;Llgh;Llgh;Z)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "Missing required properties: useHints"

    .line 27
    .line 28
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0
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

.method public final f(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lije;->d:Z

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-byte p1, p0, Lije;->e:B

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
