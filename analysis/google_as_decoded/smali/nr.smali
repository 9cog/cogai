.class final Lnr;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Lnx;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lnx;I)V
    .locals 0

    .line 1
    iput p2, p0, Lnr;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lnr;->a:Lnx;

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
    .locals 4

    .line 1
    iget v0, p0, Lnr;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "backEvent"

    .line 5
    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    check-cast p1, Lmx;

    .line 9
    .line 10
    invoke-static {p1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lnr;->a:Lnx;

    .line 14
    .line 15
    iget-object v0, p0, Lnx;->a:Locz;

    .line 16
    .line 17
    iget v2, v0, Locz;->a:I

    .line 18
    .line 19
    invoke-interface {v0, v2}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    move-object v3, v2

    .line 34
    check-cast v3, Lnq;

    .line 35
    .line 36
    iget-boolean v3, v3, Lnq;->b:Z

    .line 37
    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    move-object v1, v2

    .line 41
    :cond_1
    check-cast v1, Lnq;

    .line 42
    .line 43
    iget-object v0, p0, Lnx;->b:Lnq;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Lnx;->b()V

    .line 48
    .line 49
    .line 50
    :cond_2
    iput-object v1, p0, Lnx;->b:Lnq;

    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    invoke-virtual {v1, p1}, Lnq;->d(Lmx;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    sget-object p0, Locn;->a:Locn;

    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_4
    check-cast p1, Lmx;

    .line 61
    .line 62
    invoke-static {p1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object p0, p0, Lnr;->a:Lnx;

    .line 66
    .line 67
    iget-object v0, p0, Lnx;->b:Lnq;

    .line 68
    .line 69
    if-nez v0, :cond_7

    .line 70
    .line 71
    iget-object p0, p0, Lnx;->a:Locz;

    .line 72
    .line 73
    iget v0, p0, Locz;->a:I

    .line 74
    .line 75
    invoke-interface {p0, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    :cond_5
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_6

    .line 84
    .line 85
    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    move-object v2, v0

    .line 90
    check-cast v2, Lnq;

    .line 91
    .line 92
    iget-boolean v2, v2, Lnq;->b:Z

    .line 93
    .line 94
    if-eqz v2, :cond_5

    .line 95
    .line 96
    move-object v1, v0

    .line 97
    :cond_6
    move-object v0, v1

    .line 98
    check-cast v0, Lnq;

    .line 99
    .line 100
    :cond_7
    if-eqz v0, :cond_8

    .line 101
    .line 102
    invoke-virtual {v0, p1}, Lnq;->c(Lmx;)V

    .line 103
    .line 104
    .line 105
    :cond_8
    sget-object p0, Locn;->a:Locn;

    .line 106
    .line 107
    return-object p0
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
