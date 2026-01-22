.class public final Lfjy;
.super Lhdv;
.source "PG"


# instance fields
.field final a:Lhei;


# direct methods
.method public constructor <init>(Lhei;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lhdv;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfjy;->a:Lhei;

    .line 5
    .line 6
    invoke-virtual {p0}, Lhdv;->d()V

    .line 7
    .line 8
    .line 9
    check-cast p1, Lhen;

    .line 10
    .line 11
    iget-object p1, p1, Lhen;->d:Lnzn;

    .line 12
    .line 13
    new-instance v0, Lfjx;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lfjx;-><init>(Lfjy;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lnzn;->x(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lfjy;->a:Lhei;

    .line 2
    .line 3
    new-instance v8, Lfjw;

    .line 4
    .line 5
    sget-object v1, Lfjz;->a:Lheb;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    iget-object v0, p0, Lfjy;->a:Lhei;

    .line 16
    .line 17
    sget-object v1, Lfjz;->b:Lheb;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget-object v0, p0, Lfjy;->a:Lhei;

    .line 28
    .line 29
    sget-object v1, Lfjz;->c:Lheb;

    .line 30
    .line 31
    invoke-static {v0, v1}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lfjy;->a:Lhei;

    .line 39
    .line 40
    sget-object v1, Lfjz;->d:Lheb;

    .line 41
    .line 42
    invoke-static {v0, v1}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    iget-object v0, p0, Lfjy;->a:Lhei;

    .line 51
    .line 52
    sget-object v1, Lfjz;->e:Lheb;

    .line 53
    .line 54
    invoke-static {v0, v1}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lfjy;->a:Lhei;

    .line 62
    .line 63
    sget-object v1, Lfjz;->f:Lheb;

    .line 64
    .line 65
    invoke-static {v0, v1}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    iget-object v0, p0, Lfjy;->a:Lhei;

    .line 74
    .line 75
    sget-object v1, Lfjz;->g:Lheb;

    .line 76
    .line 77
    invoke-static {v0, v1}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    iget-object p0, p0, Lfjy;->a:Lhei;

    .line 86
    .line 87
    sget-object v0, Lfjz;->h:Lheb;

    .line 88
    .line 89
    invoke-static {p0, v0}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    move-object v1, v8

    .line 98
    invoke-direct/range {v1 .. v7}, Lfjw;-><init>(ZZZZZZ)V

    .line 99
    .line 100
    .line 101
    return-object v8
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
.end method
