.class final Lnuo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnih;


# instance fields
.field final synthetic a:Lnif;

.field final synthetic b:Lnut;


# direct methods
.method public constructor <init>(Lnut;Lnif;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lnuo;->a:Lnif;

    .line 2
    .line 3
    iput-object p1, p0, Lnuo;->b:Lnut;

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
.method public final a(Lngj;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lngj;->a:Lngi;

    .line 2
    .line 3
    sget-object v1, Lngi;->e:Lngi;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, p0, Lnuo;->b:Lnut;

    .line 9
    .line 10
    sget-object v2, Lngi;->c:Lngi;

    .line 11
    .line 12
    if-eq v0, v2, :cond_1

    .line 13
    .line 14
    sget-object v2, Lngi;->d:Lngi;

    .line 15
    .line 16
    if-ne v0, v2, :cond_2

    .line 17
    .line 18
    :cond_1
    iget-object v2, v1, Lnut;->f:Lnia;

    .line 19
    .line 20
    invoke-virtual {v2}, Lnia;->e()V

    .line 21
    .line 22
    .line 23
    :cond_2
    iget-object v2, v1, Lnut;->g:Lngi;

    .line 24
    .line 25
    sget-object v3, Lngi;->c:Lngi;

    .line 26
    .line 27
    if-ne v2, v3, :cond_5

    .line 28
    .line 29
    sget-object v2, Lngi;->a:Lngi;

    .line 30
    .line 31
    if-eq v0, v2, :cond_4

    .line 32
    .line 33
    sget-object v2, Lngi;->d:Lngi;

    .line 34
    .line 35
    if-eq v0, v2, :cond_3

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_3
    invoke-virtual {v1}, Lnii;->d()V

    .line 39
    .line 40
    .line 41
    :cond_4
    :goto_0
    return-void

    .line 42
    :cond_5
    :goto_1
    iget-object p0, p0, Lnuo;->a:Lnif;

    .line 43
    .line 44
    invoke-virtual {v0}, Lngi;->ordinal()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_9

    .line 49
    .line 50
    const/4 v3, 0x1

    .line 51
    if-eq v2, v3, :cond_8

    .line 52
    .line 53
    const/4 v3, 0x2

    .line 54
    if-eq v2, v3, :cond_7

    .line 55
    .line 56
    const/4 p1, 0x3

    .line 57
    if-ne v2, p1, :cond_6

    .line 58
    .line 59
    new-instance p1, Lnus;

    .line 60
    .line 61
    invoke-direct {p1, v1, p0}, Lnus;-><init>(Lnut;Lnif;)V

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string v0, "Unsupported state:"

    .line 72
    .line 73
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p0

    .line 81
    :cond_7
    iget-object p0, p1, Lngj;->b:Lnkf;

    .line 82
    .line 83
    new-instance p1, Lnuq;

    .line 84
    .line 85
    invoke-static {p0}, Lnic;->b(Lnkf;)Lnic;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-direct {p1, p0}, Lnuq;-><init>(Lnic;)V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_8
    new-instance p1, Lnuq;

    .line 94
    .line 95
    invoke-static {p0}, Lnic;->c(Lnif;)Lnic;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-direct {p1, p0}, Lnuq;-><init>(Lnic;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_9
    new-instance p1, Lnuq;

    .line 104
    .line 105
    sget-object p0, Lnic;->a:Lnic;

    .line 106
    .line 107
    invoke-direct {p1, p0}, Lnuq;-><init>(Lnic;)V

    .line 108
    .line 109
    .line 110
    :goto_2
    invoke-virtual {v1, v0, p1}, Lnut;->f(Lngi;Lnig;)V

    .line 111
    .line 112
    .line 113
    return-void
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
