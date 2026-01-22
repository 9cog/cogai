.class public final Lkco;
.super Landroid/text/style/ClickableSpan;
.source "PG"


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lkco;->a:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lkco;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/text/style/ClickableSpan;-><init>()V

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
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    new-instance p1, Lkcs;

    .line 2
    .line 3
    invoke-direct {p1}, Lkcs;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lkco;->b:Ljava/lang/String;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "https://www.google.com/policies/terms/"

    .line 11
    .line 12
    :cond_0
    iget-object v1, p0, Lkco;->a:Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {v1, v0}, Lkgj;->n(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object v0, Lkcr;->c:Lkgj;

    .line 18
    .line 19
    sget-object v0, Lkcr;->b:Landroid/content/Context;

    .line 20
    .line 21
    invoke-static {}, Lkcr;->d()V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Llzt;->e()Llzt;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, Lmuy;->a:Lmuy;

    .line 29
    .line 30
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 35
    .line 36
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1}, Lmns;->o()V

    .line 43
    .line 44
    .line 45
    :cond_1
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 46
    .line 47
    check-cast v2, Lmuy;

    .line 48
    .line 49
    const/4 v3, 0x2

    .line 50
    invoke-static {v3}, La;->G(I)I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    iput v3, v2, Lmuy;->b:I

    .line 55
    .line 56
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 57
    .line 58
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_2

    .line 63
    .line 64
    invoke-virtual {v1}, Lmns;->o()V

    .line 65
    .line 66
    .line 67
    :cond_2
    iget-object p0, p0, Lkco;->a:Landroid/content/Context;

    .line 68
    .line 69
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 70
    .line 71
    check-cast v2, Lmuy;

    .line 72
    .line 73
    const/4 v3, 0x5

    .line 74
    invoke-static {v3}, Lmic;->K(I)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    iput v3, v2, Lmuy;->c:I

    .line 79
    .line 80
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Lmuy;

    .line 85
    .line 86
    invoke-virtual {p1}, Lkcs;->b()Lmqg;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {p1}, Lkcs;->a()Lmnj;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {v0, v1, v2, p1, p0}, Llzt;->d(Lmuy;Lmqg;Lmnj;Landroid/content/Context;)V

    .line 95
    .line 96
    .line 97
    return-void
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
