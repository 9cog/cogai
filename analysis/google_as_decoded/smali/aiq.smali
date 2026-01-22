.class public final Laiq;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Lagp;

.field final synthetic c:Z

.field final synthetic d:Z

.field final synthetic e:Loft;

.field private final synthetic f:I


# direct methods
.method public constructor <init>(Lagp;ZZLoft;Loei;I)V
    .locals 0

    .line 1
    iput p6, p0, Laiq;->f:I

    iput-object p1, p0, Laiq;->b:Lagp;

    iput-boolean p2, p0, Laiq;->c:Z

    iput-boolean p3, p0, Laiq;->d:Z

    iput-object p4, p0, Laiq;->e:Loft;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Loei;Lagp;ZZLoft;I)V
    .locals 0

    .line 2
    iput p6, p0, Laiq;->f:I

    iput-object p2, p0, Laiq;->b:Lagp;

    iput-boolean p3, p0, Laiq;->c:Z

    iput-boolean p4, p0, Laiq;->d:Z

    iput-object p5, p0, Laiq;->e:Loft;

    const/4 p2, 0x2

    invoke-direct {p0, p2, p1}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Laiq;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lokh;

    .line 6
    .line 7
    check-cast p2, Loei;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Locn;->a:Locn;

    .line 14
    .line 15
    check-cast p0, Laiq;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Laiq;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lokh;

    .line 23
    .line 24
    check-cast p2, Loei;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Locn;->a:Locn;

    .line 31
    .line 32
    check-cast p0, Laiq;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Laiq;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
.end method

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Laiq;->f:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    sget-object v0, Loeq;->a:Loeq;

    .line 7
    .line 8
    iget v2, p0, Laiq;->a:I

    .line 9
    .line 10
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Laiq;->b:Lagp;

    .line 17
    .line 18
    iget-boolean v5, p0, Laiq;->c:Z

    .line 19
    .line 20
    iget-boolean v4, p0, Laiq;->d:Z

    .line 21
    .line 22
    iget-object v8, p0, Laiq;->e:Loft;

    .line 23
    .line 24
    new-instance v2, Lait;

    .line 25
    .line 26
    const/4 v9, 0x1

    .line 27
    const/4 v10, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    move-object v3, v2

    .line 30
    move-object v6, p1

    .line 31
    invoke-direct/range {v3 .. v10}, Lait;-><init>(ZZLagp;Loei;Loft;I[B)V

    .line 32
    .line 33
    .line 34
    iput v1, p0, Laiq;->a:I

    .line 35
    .line 36
    invoke-virtual {p1, v2, p0}, Lagp;->x(Lofx;Loei;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-ne p1, v0, :cond_1

    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_1
    :goto_0
    return-object p1

    .line 44
    :cond_2
    sget-object v0, Loeq;->a:Loeq;

    .line 45
    .line 46
    iget v2, p0, Laiq;->a:I

    .line 47
    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Laiq;->b:Lagp;

    .line 58
    .line 59
    iget-boolean v5, p0, Laiq;->c:Z

    .line 60
    .line 61
    iget-boolean v4, p0, Laiq;->d:Z

    .line 62
    .line 63
    iget-object v8, p0, Laiq;->e:Loft;

    .line 64
    .line 65
    new-instance v2, Lait;

    .line 66
    .line 67
    const/4 v7, 0x0

    .line 68
    const/4 v9, 0x0

    .line 69
    move-object v3, v2

    .line 70
    move-object v6, p1

    .line 71
    invoke-direct/range {v3 .. v9}, Lait;-><init>(ZZLagp;Loei;Loft;I)V

    .line 72
    .line 73
    .line 74
    iput v1, p0, Laiq;->a:I

    .line 75
    .line 76
    invoke-virtual {p1, v2, p0}, Lagp;->x(Lofx;Loei;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_4

    .line 81
    .line 82
    return-object v0

    .line 83
    :cond_4
    :goto_1
    return-object p1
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Laiq;->f:I

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Laiq;

    .line 8
    .line 9
    iget-object v3, v0, Laiq;->b:Lagp;

    .line 10
    .line 11
    iget-boolean v4, v0, Laiq;->c:Z

    .line 12
    .line 13
    iget-boolean v5, v0, Laiq;->d:Z

    .line 14
    .line 15
    iget-object v6, v0, Laiq;->e:Loft;

    .line 16
    .line 17
    const/4 v8, 0x1

    .line 18
    move-object v2, v1

    .line 19
    move-object/from16 v7, p2

    .line 20
    .line 21
    invoke-direct/range {v2 .. v8}, Laiq;-><init>(Lagp;ZZLoft;Loei;I)V

    .line 22
    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_0
    iget-object v11, v0, Laiq;->b:Lagp;

    .line 26
    .line 27
    iget-boolean v12, v0, Laiq;->c:Z

    .line 28
    .line 29
    iget-boolean v13, v0, Laiq;->d:Z

    .line 30
    .line 31
    iget-object v14, v0, Laiq;->e:Loft;

    .line 32
    .line 33
    new-instance v0, Laiq;

    .line 34
    .line 35
    const/4 v15, 0x0

    .line 36
    move-object v9, v0

    .line 37
    move-object/from16 v10, p2

    .line 38
    .line 39
    invoke-direct/range {v9 .. v15}, Laiq;-><init>(Loei;Lagp;ZZLoft;I)V

    .line 40
    .line 41
    .line 42
    return-object v0
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
