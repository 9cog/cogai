.class public final synthetic Leja;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field private final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Leja;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget p0, p0, Leja;->a:I

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    check-cast p1, Legr;

    .line 6
    .line 7
    sget-object p0, Lbgp;->a:Lbgp;

    .line 8
    .line 9
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object v0, Lmrz;->w:Lmrz;

    .line 14
    .line 15
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 16
    .line 17
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lmns;->o()V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 27
    .line 28
    check-cast v1, Lbgp;

    .line 29
    .line 30
    iget v0, v0, Lmrz;->bu:I

    .line 31
    .line 32
    iput v0, v1, Lbgp;->c:I

    .line 33
    .line 34
    iget v0, v1, Lbgp;->b:I

    .line 35
    .line 36
    or-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    iput v0, v1, Lbgp;->b:I

    .line 39
    .line 40
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lbgp;

    .line 45
    .line 46
    invoke-interface {p1, p0}, Legr;->s(Lbgp;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    check-cast p1, Legr;

    .line 51
    .line 52
    sget-object p0, Lbgp;->a:Lbgp;

    .line 53
    .line 54
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    sget-object v0, Lmrz;->v:Lmrz;

    .line 59
    .line 60
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 61
    .line 62
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0}, Lmns;->o()V

    .line 69
    .line 70
    .line 71
    :cond_2
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 72
    .line 73
    check-cast v1, Lbgp;

    .line 74
    .line 75
    iget v0, v0, Lmrz;->bu:I

    .line 76
    .line 77
    iput v0, v1, Lbgp;->c:I

    .line 78
    .line 79
    iget v0, v1, Lbgp;->b:I

    .line 80
    .line 81
    or-int/lit8 v0, v0, 0x1

    .line 82
    .line 83
    iput v0, v1, Lbgp;->b:I

    .line 84
    .line 85
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    check-cast p0, Lbgp;

    .line 90
    .line 91
    invoke-interface {p1, p0}, Legr;->s(Lbgp;)V

    .line 92
    .line 93
    .line 94
    return-void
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 1

    .line 1
    iget v0, p0, Leja;->a:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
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
