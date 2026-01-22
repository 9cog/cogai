.class public final Lbur;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbrj;


# instance fields
.field final synthetic a:Lbum;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lbum;I)V
    .locals 0

    .line 1
    iput p2, p0, Lbur;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lbur;->a:Lbum;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.method public final a()Lbri;
    .locals 5

    .line 1
    iget v0, p0, Lbur;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lbur;->a:Lbum;

    .line 7
    .line 8
    iget-object v2, v0, Lbum;->f:Lolm;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-static {v2}, Lokl;->o(Lolm;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iput-object v1, v0, Lbum;->f:Lolm;

    .line 16
    .line 17
    iget-object v2, v0, Lbum;->e:Lobx;

    .line 18
    .line 19
    invoke-interface {v2}, Lobx;->a()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Ljbv;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    iget-object v1, v0, Lbum;->c:Lokh;

    .line 28
    .line 29
    new-instance v3, Lbul;

    .line 30
    .line 31
    const/4 v4, 0x1

    .line 32
    invoke-direct {v3, v0, v4}, Lbul;-><init>(Lbum;I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v2, v1, v3}, Ljbv;->a(Lokh;Loft;)Lolm;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    :cond_1
    iput-object v1, v0, Lbum;->f:Lolm;

    .line 40
    .line 41
    iget-object p0, p0, Lbur;->a:Lbum;

    .line 42
    .line 43
    sget-object v0, Lbrm;->n:Lbrm;

    .line 44
    .line 45
    sget-object v1, Leqk;->a:Ldyt;

    .line 46
    .line 47
    new-instance v2, Leqj;

    .line 48
    .line 49
    invoke-direct {v2, p0}, Leqj;-><init>(Lbod;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0, v1, v2}, Leqr;->d(Lbrm;Ldyt;Lbqk;)Lbrj;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-interface {p0}, Lbrj;->a()Lbri;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :cond_2
    iget-object v0, p0, Lbur;->a:Lbum;

    .line 62
    .line 63
    iget-object v2, v0, Lbum;->g:Lolm;

    .line 64
    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    invoke-static {v2}, Lokl;->o(Lolm;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    iput-object v1, v0, Lbum;->g:Lolm;

    .line 71
    .line 72
    iget-object v2, v0, Lbum;->d:Lobx;

    .line 73
    .line 74
    invoke-interface {v2}, Lobx;->a()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Ljcd;

    .line 79
    .line 80
    if-eqz v2, :cond_4

    .line 81
    .line 82
    iget-object v1, v0, Lbum;->c:Lokh;

    .line 83
    .line 84
    new-instance v3, Lbul;

    .line 85
    .line 86
    const/4 v4, 0x0

    .line 87
    invoke-direct {v3, v0, v4}, Lbul;-><init>(Lbum;I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v2, v1, v3}, Ljcd;->a(Lokh;Loft;)Lolm;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    :cond_4
    iput-object v1, v0, Lbum;->g:Lolm;

    .line 95
    .line 96
    iget-object p0, p0, Lbur;->a:Lbum;

    .line 97
    .line 98
    sget-object v0, Lbrm;->m:Lbrm;

    .line 99
    .line 100
    sget-object v1, Lebh;->a:Ldyt;

    .line 101
    .line 102
    new-instance v2, Lebg;

    .line 103
    .line 104
    invoke-direct {v2, p0}, Lebg;-><init>(Lbod;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v0, v1, v2}, Leqr;->d(Lbrm;Ldyt;Lbqk;)Lbrj;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-interface {p0}, Lbrj;->a()Lbri;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    return-object p0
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

.method public final b()Lbrm;
    .locals 0

    .line 1
    iget p0, p0, Lbur;->b:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lbrm;->n:Lbrm;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object p0, Lbrm;->m:Lbrm;

    .line 9
    .line 10
    return-object p0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
