.class public final Lggk;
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
    iput-object p1, p0, Lggk;->a:Lhei;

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
    new-instance v0, Lggj;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lggj;-><init>(Lggk;)V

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
    .locals 6

    .line 1
    iget-object v0, p0, Lggk;->a:Lhei;

    .line 2
    .line 3
    new-instance v1, Lggi;

    .line 4
    .line 5
    sget-object v2, Lggl;->a:Lhee;

    .line 6
    .line 7
    invoke-static {v0, v2}, Lhfc;->e(Lhei;Lhee;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lggk;->a:Lhei;

    .line 15
    .line 16
    sget-object v2, Lggl;->b:Lheb;

    .line 17
    .line 18
    invoke-static {v0, v2}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lggk;->a:Lhei;

    .line 26
    .line 27
    sget-object v2, Lggl;->c:Lheb;

    .line 28
    .line 29
    invoke-static {v0, v2}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v2, p0, Lggk;->a:Lhei;

    .line 38
    .line 39
    sget-object v3, Lggl;->d:Lheb;

    .line 40
    .line 41
    invoke-static {v2, v3}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    iget-object v3, p0, Lggk;->a:Lhei;

    .line 50
    .line 51
    sget-object v4, Lggl;->e:Lheb;

    .line 52
    .line 53
    invoke-static {v3, v4}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    iget-object v4, p0, Lggk;->a:Lhei;

    .line 62
    .line 63
    sget-object v5, Lggl;->f:Lheb;

    .line 64
    .line 65
    invoke-static {v4, v5}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    iget-object v4, p0, Lggk;->a:Lhei;

    .line 73
    .line 74
    sget-object v5, Lggl;->g:Lheb;

    .line 75
    .line 76
    invoke-static {v4, v5}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, Lggk;->a:Lhei;

    .line 84
    .line 85
    sget-object v4, Lggl;->h:Lheb;

    .line 86
    .line 87
    invoke-static {p0, v4}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    invoke-direct {v1, v0, v2, v3, p0}, Lggi;-><init>(ZZZZ)V

    .line 96
    .line 97
    .line 98
    return-object v1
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
.end method
