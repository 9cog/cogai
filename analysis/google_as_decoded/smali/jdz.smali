.class public final Ljdz;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Ljea;

.field final synthetic c:Ljdy;


# direct methods
.method public constructor <init>(Ljea;Ljdy;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljdz;->b:Ljea;

    .line 2
    .line 3
    iput-object p2, p0, Ljdz;->c:Ljdy;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lofb;-><init>(ILoei;)V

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
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lokh;

    .line 2
    .line 3
    check-cast p2, Loei;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Locn;->a:Locn;

    .line 10
    .line 11
    check-cast p0, Ljdz;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljdz;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Loeq;->a:Loeq;

    .line 2
    .line 3
    iget v1, p0, Ljdz;->a:I

    .line 4
    .line 5
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Ljdz;->b:Ljea;

    .line 12
    .line 13
    iget-object v1, p0, Ljdz;->c:Ljdy;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    iput v2, p0, Ljdz;->a:I

    .line 17
    .line 18
    new-instance v3, Ljbn;

    .line 19
    .line 20
    sget-object v4, Ljbm;->a:Ljbm;

    .line 21
    .line 22
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast p1, Ljeg;

    .line 27
    .line 28
    iget-object v5, p1, Ljeg;->a:Ljfy;

    .line 29
    .line 30
    invoke-interface {v5}, Ljfy;->a()Lj$/time/Instant;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-static {v5}, Lhjl;->s(Lj$/time/Instant;)Lmqg;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 39
    .line 40
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-nez v6, :cond_1

    .line 45
    .line 46
    invoke-virtual {v4}, Lmns;->o()V

    .line 47
    .line 48
    .line 49
    :cond_1
    iget-object p1, p1, Ljeg;->b:Lico;

    .line 50
    .line 51
    iget-object v6, v4, Lmns;->b:Lmnz;

    .line 52
    .line 53
    check-cast v6, Ljbm;

    .line 54
    .line 55
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    iput-object v5, v6, Ljbm;->c:Lmqg;

    .line 59
    .line 60
    iget v5, v6, Ljbm;->b:I

    .line 61
    .line 62
    or-int/2addr v2, v5

    .line 63
    iput v2, v6, Ljbm;->b:I

    .line 64
    .line 65
    invoke-virtual {v4}, Lmns;->j()Lmnz;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const-string v4, "build(...)"

    .line 70
    .line 71
    invoke-static {v2, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    check-cast v2, Ljbm;

    .line 75
    .line 76
    invoke-direct {v3, v2, v1}, Ljbn;-><init>(Ljbm;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v3}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {p1, v1, p0}, Lico;->i(Ljava/util/List;Loei;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    sget-object p1, Loeq;->a:Loeq;

    .line 88
    .line 89
    if-eq p0, p1, :cond_2

    .line 90
    .line 91
    sget-object p0, Locn;->a:Locn;

    .line 92
    .line 93
    :cond_2
    if-ne p0, v0, :cond_3

    .line 94
    .line 95
    return-object v0

    .line 96
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 97
    return-object p0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 1

    .line 1
    new-instance p1, Ljdz;

    .line 2
    .line 3
    iget-object v0, p0, Ljdz;->b:Ljea;

    .line 4
    .line 5
    iget-object p0, p0, Ljdz;->c:Ljdy;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Ljdz;-><init>(Ljea;Ljdy;Loei;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
