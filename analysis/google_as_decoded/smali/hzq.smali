.class public final synthetic Lhzq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lmnz;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lhzv;Lhvs;Lhvj;I)V
    .locals 0

    .line 1
    iput p4, p0, Lhzq;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhzq;->c:Ljava/lang/Object;

    iput-object p2, p0, Lhzq;->a:Ljava/lang/Object;

    iput-object p3, p0, Lhzq;->b:Lmnz;

    return-void
.end method

.method public synthetic constructor <init>(Lhzv;Lmnz;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lhzq;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhzq;->a:Ljava/lang/Object;

    iput-object p2, p0, Lhzq;->b:Lmnz;

    iput-object p3, p0, Lhzq;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 5

    .line 1
    iget v0, p0, Lhzq;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    check-cast p1, Lkzi;

    .line 9
    .line 10
    iget-object p1, p0, Lhzq;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lhzv;

    .line 13
    .line 14
    iget-object p1, p1, Lhzv;->c:Lhzw;

    .line 15
    .line 16
    iget-object v0, p0, Lhzq;->b:Lmnz;

    .line 17
    .line 18
    iget-object p0, p0, Lhzq;->a:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lhvs;

    .line 21
    .line 22
    check-cast v0, Lhvj;

    .line 23
    .line 24
    invoke-interface {p1, p0, v0}, Lhzw;->l(Lhvs;Lhvj;)Lman;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_0
    check-cast p1, Licc;

    .line 30
    .line 31
    const-string p1, "%s: Missing file. Logging and deleting file group."

    .line 32
    .line 33
    const-string v0, "FileGroupManager"

    .line 34
    .line 35
    invoke-static {p1, v0}, Liey;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lhzq;->b:Lmnz;

    .line 39
    .line 40
    iget-object v0, p0, Lhzq;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Lhzv;

    .line 43
    .line 44
    iget-object v2, v0, Lhzv;->b:Liet;

    .line 45
    .line 46
    check-cast p1, Lhvj;

    .line 47
    .line 48
    const/16 v3, 0x426

    .line 49
    .line 50
    invoke-static {v3, v2, p1}, Lhzv;->A(ILiet;Lhvj;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, v0, Lhzv;->h:Lhuz;

    .line 54
    .line 55
    invoke-interface {p1}, Lhuz;->h()V

    .line 56
    .line 57
    .line 58
    iget-object p1, v0, Lhzv;->c:Lhzw;

    .line 59
    .line 60
    iget-object p0, p0, Lhzq;->c:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Licm;

    .line 63
    .line 64
    iget-object p0, p0, Licm;->a:Lhvs;

    .line 65
    .line 66
    invoke-interface {p1, p0}, Lhzw;->i(Lhvs;)Lman;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    new-instance p1, Lhze;

    .line 71
    .line 72
    invoke-direct {p1, v1}, Lhze;-><init>(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, p0, p1}, Lhzv;->q(Lman;Llzc;)Lman;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :cond_1
    check-cast p1, Lhvj;

    .line 81
    .line 82
    if-nez p1, :cond_2

    .line 83
    .line 84
    sget-object p0, Lhzu;->a:Lhzu;

    .line 85
    .line 86
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    iget-object v0, p0, Lhzq;->c:Ljava/lang/Object;

    .line 92
    .line 93
    iget-object v1, p0, Lhzq;->b:Lmnz;

    .line 94
    .line 95
    iget-object p0, p0, Lhzq;->a:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast p0, Lhzv;

    .line 98
    .line 99
    iget-object v2, p0, Lhzv;->b:Liet;

    .line 100
    .line 101
    new-instance v3, Lggp;

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    invoke-direct {v3, v2, v4}, Lggp;-><init>(Ljava/lang/Object;[B)V

    .line 105
    .line 106
    .line 107
    check-cast v1, Lhvs;

    .line 108
    .line 109
    invoke-virtual {p0, v1, p1, v0, v3}, Lhzv;->C(Lhvs;Lhvj;Llzc;Lggp;)Lman;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    :goto_0
    return-object p0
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
