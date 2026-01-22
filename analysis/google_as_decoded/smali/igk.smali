.class public final synthetic Ligk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:Lhvj;


# direct methods
.method public synthetic constructor <init>(Lhvj;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ligk;->a:Lhvj;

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


# virtual methods
.method public final synthetic andThen(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object p0, p0, Ligk;->a:Lhvj;

    .line 2
    .line 3
    check-cast p1, Lhul;

    .line 4
    .line 5
    iget-object p0, p0, Lhvj;->o:Lmoo;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_5

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lhvh;

    .line 22
    .line 23
    iget-object v1, v0, Lhvh;->c:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v2, p1, Lhul;->c:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    sget-object p0, Lhus;->b:Lmnx;

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Lmnv;->c(Lmnx;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p1, Lmnv;->i:Lmnn;

    .line 39
    .line 40
    iget-object p0, p0, Lmnx;->d:Lmnw;

    .line 41
    .line 42
    invoke-virtual {v1, p0}, Lmnn;->n(Lmnw;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_4

    .line 47
    .line 48
    sget-object p0, Lhus;->b:Lmnx;

    .line 49
    .line 50
    invoke-virtual {p1, p0}, Lmnv;->c(Lmnx;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p1, Lmnv;->i:Lmnn;

    .line 54
    .line 55
    iget-object v1, p0, Lmnx;->d:Lmnw;

    .line 56
    .line 57
    invoke-virtual {p1, v1}, Lmnn;->k(Lmnw;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-nez p1, :cond_1

    .line 62
    .line 63
    iget-object p0, p0, Lmnx;->b:Ljava/lang/Object;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-virtual {p0, p1}, Lmnx;->ae(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    :goto_0
    check-cast p0, Lhus;

    .line 71
    .line 72
    invoke-virtual {v0}, Lmnz;->toBuilder()Lmns;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-wide v0, p0, Lhus;->c:J

    .line 77
    .line 78
    iget-object v2, p1, Lmns;->b:Lmnz;

    .line 79
    .line 80
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-nez v2, :cond_2

    .line 85
    .line 86
    invoke-virtual {p1}, Lmns;->o()V

    .line 87
    .line 88
    .line 89
    :cond_2
    iget-object v2, p1, Lmns;->b:Lmnz;

    .line 90
    .line 91
    move-object v3, v2

    .line 92
    check-cast v3, Lhvh;

    .line 93
    .line 94
    iget v4, v3, Lhvh;->b:I

    .line 95
    .line 96
    or-int/lit8 v4, v4, 0x4

    .line 97
    .line 98
    iput v4, v3, Lhvh;->b:I

    .line 99
    .line 100
    iput-wide v0, v3, Lhvh;->e:J

    .line 101
    .line 102
    iget-wide v0, p0, Lhus;->d:J

    .line 103
    .line 104
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    if-nez p0, :cond_3

    .line 109
    .line 110
    invoke-virtual {p1}, Lmns;->o()V

    .line 111
    .line 112
    .line 113
    :cond_3
    iget-object p0, p1, Lmns;->b:Lmnz;

    .line 114
    .line 115
    check-cast p0, Lhvh;

    .line 116
    .line 117
    iget v2, p0, Lhvh;->b:I

    .line 118
    .line 119
    or-int/lit16 v2, v2, 0x80

    .line 120
    .line 121
    iput v2, p0, Lhvh;->b:I

    .line 122
    .line 123
    iput-wide v0, p0, Lhvh;->j:J

    .line 124
    .line 125
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    move-object v0, p0

    .line 130
    check-cast v0, Lhvh;

    .line 131
    .line 132
    :cond_4
    return-object v0

    .line 133
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 134
    .line 135
    iget-object p1, p1, Lhul;->c:Ljava/lang/String;

    .line 136
    .line 137
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    const-string v0, "DataFileGroupInternal does not contain DataFile with fileId: "

    .line 142
    .line 143
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw p0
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

.method public final synthetic compose(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
