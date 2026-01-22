.class public final Ljlj;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljlj;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Ljlj;->a:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Logp;-><init>(I)V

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
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Ljlj;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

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
    check-cast p1, Lmxu;

    .line 12
    .line 13
    const-string v0, "it"

    .line 14
    .line 15
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "value"

    .line 19
    .line 20
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Ljlj;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lbdy;

    .line 26
    .line 27
    iget-object p0, p0, Lbdy;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Lmns;

    .line 30
    .line 31
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 32
    .line 33
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0}, Lmns;->o()V

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 43
    .line 44
    check-cast p0, Ljno;

    .line 45
    .line 46
    sget-object v0, Ljno;->a:Lmog;

    .line 47
    .line 48
    iget p1, p1, Lmxu;->m:I

    .line 49
    .line 50
    iput p1, p0, Ljno;->f:I

    .line 51
    .line 52
    iget p1, p0, Ljno;->c:I

    .line 53
    .line 54
    or-int/lit8 p1, p1, 0x4

    .line 55
    .line 56
    iput p1, p0, Ljno;->c:I

    .line 57
    .line 58
    sget-object p0, Locn;->a:Locn;

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_1
    check-cast p1, Llgq;

    .line 62
    .line 63
    sget-object v0, Ljlp;->a:Llph;

    .line 64
    .line 65
    invoke-static {p1}, Logo;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object p0, p0, Ljlj;->a:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p0, Ljno;

    .line 71
    .line 72
    invoke-static {p1, p0}, Ljro;->l(Llgh;Ljno;)Llhz;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-static {p0}, Ljro;->k(Llgh;)Llhz;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :cond_2
    check-cast p1, Lmxu;

    .line 82
    .line 83
    const-string v0, "domain"

    .line 84
    .line 85
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget-object p0, p0, Ljlj;->a:Ljava/lang/Object;

    .line 89
    .line 90
    if-ne p1, p0, :cond_3

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    const/4 v1, 0x0

    .line 94
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0

    .line 99
    :cond_4
    check-cast p1, Ljava/lang/Void;

    .line 100
    .line 101
    iget-object p0, p0, Ljlj;->a:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p0, Ljlp;

    .line 104
    .line 105
    invoke-virtual {p0}, Ljlp;->a()Lman;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0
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
