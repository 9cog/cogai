.class final Leng;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field final synthetic a:Lenk;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Z

.field final synthetic d:Lelm;

.field private synthetic e:Ljava/lang/Object;

.field private final synthetic f:I


# direct methods
.method public constructor <init>(Lenk;Ljava/lang/String;ZLelm;Loei;I)V
    .locals 0

    .line 1
    iput p6, p0, Leng;->f:I

    iput-object p1, p0, Leng;->a:Lenk;

    iput-object p2, p0, Leng;->b:Ljava/lang/String;

    iput-boolean p3, p0, Leng;->c:Z

    iput-object p4, p0, Leng;->d:Lelm;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lenk;Ljava/lang/String;ZLelm;Loei;I[B)V
    .locals 0

    .line 2
    iput p6, p0, Leng;->f:I

    iput-object p1, p0, Leng;->a:Lenk;

    iput-object p2, p0, Leng;->b:Ljava/lang/String;

    iput-boolean p3, p0, Leng;->c:Z

    iput-object p4, p0, Leng;->d:Lelm;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Leng;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lelq;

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
    check-cast p0, Leng;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Leng;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lelq;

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
    check-cast p0, Leng;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Leng;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, Leng;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Leng;->e:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lelq;

    .line 11
    .line 12
    iget-object v0, p0, Leng;->b:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v1, p0, Leng;->a:Lenk;

    .line 15
    .line 16
    iget-object v1, v1, Lenk;->c:Loft;

    .line 17
    .line 18
    invoke-interface {v1, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v1, p0, Leng;->d:Lelm;

    .line 29
    .line 30
    iget-boolean v2, p0, Leng;->c:Z

    .line 31
    .line 32
    iget-object p0, p0, Leng;->b:Ljava/lang/String;

    .line 33
    .line 34
    invoke-interface {p1, v0, p0, v2, v1}, Lelq;->e(ILjava/lang/String;ZLeln;)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Locn;->a:Locn;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Leng;->e:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Lelq;

    .line 46
    .line 47
    iget-object v0, p0, Leng;->b:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v1, p0, Leng;->a:Lenk;

    .line 50
    .line 51
    iget-object v1, v1, Lenk;->c:Loft;

    .line 52
    .line 53
    invoke-interface {v1, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Ljava/lang/Number;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iget-object v1, p0, Leng;->d:Lelm;

    .line 64
    .line 65
    iget-boolean v2, p0, Leng;->c:Z

    .line 66
    .line 67
    iget-object p0, p0, Leng;->b:Ljava/lang/String;

    .line 68
    .line 69
    invoke-interface {p1, v0, p0, v2, v1}, Lelq;->i(ILjava/lang/String;ZLeln;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Locn;->a:Locn;

    .line 73
    .line 74
    return-object p0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Leng;->f:I

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    new-instance v2, Leng;

    .line 10
    .line 11
    iget-object v4, v0, Leng;->a:Lenk;

    .line 12
    .line 13
    iget-object v5, v0, Leng;->b:Ljava/lang/String;

    .line 14
    .line 15
    iget-boolean v6, v0, Leng;->c:Z

    .line 16
    .line 17
    iget-object v7, v0, Leng;->d:Lelm;

    .line 18
    .line 19
    const/4 v9, 0x1

    .line 20
    const/4 v10, 0x0

    .line 21
    move-object v3, v2

    .line 22
    move-object/from16 v8, p2

    .line 23
    .line 24
    invoke-direct/range {v3 .. v10}, Leng;-><init>(Lenk;Ljava/lang/String;ZLelm;Loei;I[B)V

    .line 25
    .line 26
    .line 27
    iput-object v1, v2, Leng;->e:Ljava/lang/Object;

    .line 28
    .line 29
    return-object v2

    .line 30
    :cond_0
    new-instance v2, Leng;

    .line 31
    .line 32
    iget-object v12, v0, Leng;->a:Lenk;

    .line 33
    .line 34
    iget-object v13, v0, Leng;->b:Ljava/lang/String;

    .line 35
    .line 36
    iget-boolean v14, v0, Leng;->c:Z

    .line 37
    .line 38
    iget-object v15, v0, Leng;->d:Lelm;

    .line 39
    .line 40
    const/16 v17, 0x0

    .line 41
    .line 42
    move-object v11, v2

    .line 43
    move-object/from16 v16, p2

    .line 44
    .line 45
    invoke-direct/range {v11 .. v17}, Leng;-><init>(Lenk;Ljava/lang/String;ZLelm;Loei;I)V

    .line 46
    .line 47
    .line 48
    iput-object v1, v2, Leng;->e:Ljava/lang/Object;

    .line 49
    .line 50
    return-object v2
.end method
