.class public final synthetic Lcol;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:I

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, Lcol;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lcol;->a:I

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
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, Lcol;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_5

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    const/4 v3, 0x2

    .line 10
    if-eq v0, v3, :cond_2

    .line 11
    .line 12
    if-eq v0, v2, :cond_0

    .line 13
    .line 14
    check-cast p1, Legr;

    .line 15
    .line 16
    iget p0, p0, Lcol;->a:I

    .line 17
    .line 18
    invoke-static {p0}, Lcor;->J(I)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const/4 v0, 0x4

    .line 23
    invoke-static {v0, p0}, Lcor;->G(II)Lmns;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lbhv;

    .line 32
    .line 33
    invoke-interface {p1, p0}, Legr;->f(Lbhv;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    check-cast p1, Legr;

    .line 38
    .line 39
    sget-object v0, Lcor;->a:Llph;

    .line 40
    .line 41
    sget-object v0, Lbii;->a:Lbii;

    .line 42
    .line 43
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 48
    .line 49
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_1

    .line 54
    .line 55
    invoke-virtual {v0}, Lmns;->o()V

    .line 56
    .line 57
    .line 58
    :cond_1
    iget p0, p0, Lcol;->a:I

    .line 59
    .line 60
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 61
    .line 62
    check-cast v2, Lbii;

    .line 63
    .line 64
    add-int/lit8 p0, p0, -0x1

    .line 65
    .line 66
    iput p0, v2, Lbii;->c:I

    .line 67
    .line 68
    iget p0, v2, Lbii;->b:I

    .line 69
    .line 70
    or-int/2addr p0, v1

    .line 71
    iput p0, v2, Lbii;->b:I

    .line 72
    .line 73
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    check-cast p0, Lbii;

    .line 78
    .line 79
    invoke-interface {p1, p0}, Legr;->r(Lbii;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_2
    check-cast p1, Legr;

    .line 84
    .line 85
    sget-object v0, Lcor;->a:Llph;

    .line 86
    .line 87
    iget p0, p0, Lcol;->a:I

    .line 88
    .line 89
    if-eq p0, v1, :cond_3

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    move v2, v3

    .line 93
    :goto_0
    sget-object p0, Lbhu;->a:Lbhu;

    .line 94
    .line 95
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 100
    .line 101
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_4

    .line 106
    .line 107
    invoke-virtual {p0}, Lmns;->o()V

    .line 108
    .line 109
    .line 110
    :cond_4
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 111
    .line 112
    check-cast v0, Lbhu;

    .line 113
    .line 114
    add-int/lit8 v2, v2, -0x1

    .line 115
    .line 116
    iput v2, v0, Lbhu;->c:I

    .line 117
    .line 118
    iget v2, v0, Lbhu;->b:I

    .line 119
    .line 120
    or-int/2addr v1, v2

    .line 121
    iput v1, v0, Lbhu;->b:I

    .line 122
    .line 123
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    check-cast p0, Lbhu;

    .line 128
    .line 129
    invoke-interface {p1, p0}, Legr;->e(Lbhu;)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_5
    check-cast p1, Legr;

    .line 134
    .line 135
    iget p0, p0, Lcol;->a:I

    .line 136
    .line 137
    invoke-static {p0}, Lcor;->J(I)I

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    const/4 v0, 0x5

    .line 142
    invoke-static {v0, p0}, Lcor;->G(II)Lmns;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    check-cast p0, Lbhv;

    .line 151
    .line 152
    invoke-interface {p1, p0}, Legr;->f(Lbhv;)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :cond_6
    check-cast p1, Legr;

    .line 157
    .line 158
    iget p0, p0, Lcol;->a:I

    .line 159
    .line 160
    invoke-static {p0}, Lcor;->I(I)Lmns;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    check-cast p0, Lbih;

    .line 169
    .line 170
    invoke-interface {p1, p0}, Legr;->q(Lbih;)V

    .line 171
    .line 172
    .line 173
    return-void
    .line 174
.end method

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 2

    .line 1
    iget v0, p0, Lcol;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_2
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_3
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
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
