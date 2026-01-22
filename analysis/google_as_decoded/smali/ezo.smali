.class final Lezo;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Ljava/lang/Object;

.field final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public constructor <init>(Lezt;Lewl;Loei;I)V
    .locals 0

    .line 1
    iput p4, p0, Lezo;->d:I

    iput-object p1, p0, Lezo;->b:Ljava/lang/Object;

    iput-object p2, p0, Lezo;->c:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lfcs;Lezt;Loei;I)V
    .locals 0

    .line 2
    iput p4, p0, Lezo;->d:I

    iput-object p1, p0, Lezo;->b:Ljava/lang/Object;

    iput-object p2, p0, Lezo;->c:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lezo;->d:I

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
    check-cast p0, Lezo;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lezo;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    check-cast p0, Lezo;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lezo;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 5

    .line 1
    iget v0, p0, Lezo;->d:I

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
    iget v2, p0, Lezo;->a:I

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
    iget-object p1, p0, Lezo;->b:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v2, p0, Lezo;->c:Ljava/lang/Object;

    .line 19
    .line 20
    iput v1, p0, Lezo;->a:I

    .line 21
    .line 22
    check-cast v2, Lezt;

    .line 23
    .line 24
    iget-object v1, v2, Lezt;->b:Lfck;

    .line 25
    .line 26
    check-cast p1, Lfcs;

    .line 27
    .line 28
    invoke-interface {v1, p1, p0}, Lfck;->g(Lfcs;Loei;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-ne p0, v0, :cond_1

    .line 33
    .line 34
    return-object v0

    .line 35
    :cond_1
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_2
    sget-object v0, Loeq;->a:Loeq;

    .line 39
    .line 40
    iget v2, p0, Lezo;->a:I

    .line 41
    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lezo;->b:Ljava/lang/Object;

    .line 52
    .line 53
    iget-object v2, p0, Lezo;->c:Ljava/lang/Object;

    .line 54
    .line 55
    new-instance v3, Lezn;

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    invoke-direct {v3, p1, v2, v4}, Lezn;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    iput v1, p0, Lezo;->a:I

    .line 62
    .line 63
    check-cast p1, Lezt;

    .line 64
    .line 65
    iget-object p1, p1, Lezt;->b:Lfck;

    .line 66
    .line 67
    invoke-interface {p1, v3, p0}, Lfck;->b(Loft;Loei;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    if-ne p0, v0, :cond_4

    .line 72
    .line 73
    return-object v0

    .line 74
    :cond_4
    :goto_1
    sget-object p0, Locn;->a:Locn;

    .line 75
    .line 76
    return-object p0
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
    .locals 2

    .line 1
    iget p1, p0, Lezo;->d:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lezo;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object p0, p0, Lezo;->c:Ljava/lang/Object;

    .line 8
    .line 9
    new-instance v0, Lezo;

    .line 10
    .line 11
    check-cast p0, Lezt;

    .line 12
    .line 13
    check-cast p1, Lfcs;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-direct {v0, p1, p0, p2, v1}, Lezo;-><init>(Lfcs;Lezt;Loei;I)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    iget-object p1, p0, Lezo;->b:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object p0, p0, Lezo;->c:Ljava/lang/Object;

    .line 23
    .line 24
    new-instance v0, Lezo;

    .line 25
    .line 26
    check-cast p1, Lezt;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-direct {v0, p1, p0, p2, v1}, Lezo;-><init>(Lezt;Lewl;Loei;I)V

    .line 30
    .line 31
    .line 32
    return-object v0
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
