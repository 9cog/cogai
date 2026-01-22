.class public final synthetic Livd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lihn;


# instance fields
.field public final synthetic a:Lino;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lino;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Livd;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Livd;->a:Lino;

    .line 7
    .line 8
    iput-object p2, p0, Livd;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, Livd;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Livg;

    .line 6
    .line 7
    sget-wide v0, Livf;->a:J

    .line 8
    .line 9
    iget-object v0, p0, Livd;->a:Lino;

    .line 10
    .line 11
    iget-object p0, p0, Livd;->b:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-virtual {v0}, Lino;->g()Llgq;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lino;->e()Linc;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Limf;->e()Lime;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast p0, Liom;

    .line 26
    .line 27
    invoke-virtual {p0}, Liom;->o()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {v2, v3}, Lime;->c(Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Liom;->q()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-virtual {v2, v3}, Lime;->e(Z)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Liom;->p()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {v2, v3}, Lime;->d(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Liom;->n()Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    invoke-virtual {v2, p0}, Lime;->b(Z)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2}, Lime;->a()Limf;

    .line 56
    .line 57
    .line 58
    invoke-interface {p1, v1, v0}, Livg;->v(Ljava/util/List;Linc;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    check-cast p1, Livg;

    .line 63
    .line 64
    sget-wide v0, Livf;->a:J

    .line 65
    .line 66
    iget-object v0, p0, Livd;->a:Lino;

    .line 67
    .line 68
    iget-object p0, p0, Livd;->b:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-virtual {v0}, Lino;->g()Llgq;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0}, Lino;->e()Linc;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast p0, Ljava/lang/Throwable;

    .line 79
    .line 80
    invoke-interface {p1, v1, v0, p0}, Livg;->w(Ljava/util/List;Linc;Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    return-void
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
