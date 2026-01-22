.class final Lblo;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lblo;->c:I

    const-string p1, "SELECT * FROM action_invocation_meta WHERE table_name == ?"

    iput-object p1, p0, Lblo;->b:Ljava/lang/Object;

    const-string p1, "action_invocations"

    iput-object p1, p0, Lblo;->a:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lblp;Lblk;I)V
    .locals 0

    .line 2
    iput p3, p0, Lblo;->c:I

    iput-object p1, p0, Lblo;->a:Ljava/lang/Object;

    iput-object p2, p0, Lblo;->b:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lblo;->c:I

    .line 2
    .line 3
    const-string v1, "_connection"

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    check-cast p1, Lbdx;

    .line 8
    .line 9
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lblo;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :try_start_0
    iget-object p0, p0, Lblo;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Ljava/lang/String;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-interface {p1, v0, p0}, Lajk;->i(ILjava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string p0, "table_name"

    .line 29
    .line 30
    invoke-static {p1, p0}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    const-string v0, "last_updated_time_in_millis"

    .line 35
    .line 36
    invoke-static {p1, v0}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-interface {p1}, Lajk;->m()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    invoke-interface {p1, p0}, Lajk;->e(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-interface {p1, v0}, Lajk;->c(I)J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    new-instance v2, Lblk;

    .line 55
    .line 56
    invoke-direct {v2, p0, v0, v1}, Lblk;-><init>(Ljava/lang/String;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/4 v2, 0x0

    .line 61
    :goto_0
    invoke-interface {p1}, Lajk;->j()V

    .line 62
    .line 63
    .line 64
    return-object v2

    .line 65
    :catchall_0
    move-exception p0

    .line 66
    invoke-interface {p1}, Lajk;->j()V

    .line 67
    .line 68
    .line 69
    throw p0

    .line 70
    :cond_1
    check-cast p1, Lbdx;

    .line 71
    .line 72
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lblo;->b:Ljava/lang/Object;

    .line 76
    .line 77
    iget-object p0, p0, Lblo;->a:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, Lblp;

    .line 80
    .line 81
    iget-object p0, p0, Lblp;->a:Lafr;

    .line 82
    .line 83
    invoke-virtual {p0, p1, v0}, Lafr;->d(Lbdx;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    sget-object p0, Locn;->a:Locn;

    .line 87
    .line 88
    return-object p0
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
