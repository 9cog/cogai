.class public final synthetic Lkbz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lmnz;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lkcj;Lmnz;Lkcs;I)V
    .locals 0

    .line 1
    iput p4, p0, Lkbz;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkbz;->b:Ljava/lang/Object;

    iput-object p2, p0, Lkbz;->a:Lmnz;

    iput-object p3, p0, Lkbz;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lkcj;Lnek;Lkbj;I)V
    .locals 0

    .line 2
    iput p4, p0, Lkbz;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkbz;->c:Ljava/lang/Object;

    iput-object p2, p0, Lkbz;->a:Lmnz;

    iput-object p3, p0, Lkbz;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lkbz;->d:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lkbz;->a:Lmnz;

    .line 9
    .line 10
    iget-object v1, p0, Lkbz;->b:Ljava/lang/Object;

    .line 11
    .line 12
    new-instance v2, Lkce;

    .line 13
    .line 14
    check-cast v1, Lkcj;

    .line 15
    .line 16
    iget-object v3, v1, Lkcj;->d:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v4, v1, Lkcj;->a:Landroid/content/Context;

    .line 19
    .line 20
    check-cast v0, Lmvi;

    .line 21
    .line 22
    invoke-direct {v2, v4, v3, v0}, Lkce;-><init>(Landroid/content/Context;Ljava/lang/String;Lmvi;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Lkbx;->d()V

    .line 26
    .line 27
    .line 28
    sget-wide v3, Lkcu;->a:J

    .line 29
    .line 30
    iget-object p0, p0, Lkbz;->c:Ljava/lang/Object;

    .line 31
    .line 32
    new-instance v3, Lkcc;

    .line 33
    .line 34
    check-cast p0, Lkcs;

    .line 35
    .line 36
    invoke-direct {v3, v1, v0, v2, p0}, Lkcc;-><init>(Lkcj;Lmvi;Lkce;Lkcs;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Lkbx;->c()Lkbb;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iget-object v0, v1, Lkcj;->g:Lkaz;

    .line 44
    .line 45
    invoke-interface {v0, p0, v3}, Lkaz;->c(Lkbb;Lkay;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    iget-object v0, p0, Lkbz;->a:Lmnz;

    .line 50
    .line 51
    iget-object v1, p0, Lkbz;->b:Ljava/lang/Object;

    .line 52
    .line 53
    new-instance v2, Lkcd;

    .line 54
    .line 55
    check-cast v1, Lkcj;

    .line 56
    .line 57
    iget-object v3, v1, Lkcj;->d:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v4, v1, Lkcj;->a:Landroid/content/Context;

    .line 60
    .line 61
    check-cast v0, Lmvg;

    .line 62
    .line 63
    invoke-direct {v2, v4, v3, v0}, Lkcd;-><init>(Landroid/content/Context;Ljava/lang/String;Lmvg;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2}, Lkbx;->d()V

    .line 67
    .line 68
    .line 69
    sget-wide v3, Lkcu;->a:J

    .line 70
    .line 71
    iget-object p0, p0, Lkbz;->c:Ljava/lang/Object;

    .line 72
    .line 73
    new-instance v3, Lkcb;

    .line 74
    .line 75
    check-cast p0, Lkcs;

    .line 76
    .line 77
    invoke-direct {v3, v1, v0, v2, p0}, Lkcb;-><init>(Lkcj;Lmvg;Lkcd;Lkcs;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2}, Lkbx;->c()Lkbb;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    iget-object v0, v1, Lkcj;->g:Lkaz;

    .line 85
    .line 86
    invoke-interface {v0, p0, v3}, Lkaz;->c(Lkbb;Lkay;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_1
    iget-object v0, p0, Lkbz;->c:Ljava/lang/Object;

    .line 91
    .line 92
    new-instance v2, Lkbw;

    .line 93
    .line 94
    check-cast v0, Lkcj;

    .line 95
    .line 96
    iget-object v3, v0, Lkcj;->d:Ljava/lang/String;

    .line 97
    .line 98
    iget-object v4, v0, Lkcj;->a:Landroid/content/Context;

    .line 99
    .line 100
    iget-object v5, p0, Lkbz;->a:Lmnz;

    .line 101
    .line 102
    check-cast v5, Lnek;

    .line 103
    .line 104
    invoke-direct {v2, v4, v3, v5}, Lkbw;-><init>(Landroid/content/Context;Ljava/lang/String;Lnek;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2}, Lkbx;->d()V

    .line 108
    .line 109
    .line 110
    sget-object v3, Lkbi;->a:Lkbi;

    .line 111
    .line 112
    iget-boolean v4, v3, Lkbi;->b:Z

    .line 113
    .line 114
    iput-boolean v1, v3, Lkbi;->b:Z

    .line 115
    .line 116
    invoke-virtual {v2}, Lkbx;->c()Lkbb;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    sget-object v3, Lkbi;->a:Lkbi;

    .line 121
    .line 122
    iput-boolean v4, v3, Lkbi;->b:Z

    .line 123
    .line 124
    sget-wide v3, Lkcu;->a:J

    .line 125
    .line 126
    iget-object p0, p0, Lkbz;->b:Ljava/lang/Object;

    .line 127
    .line 128
    new-instance v3, Lkca;

    .line 129
    .line 130
    check-cast p0, Lkbj;

    .line 131
    .line 132
    invoke-direct {v3, v0, v2, p0}, Lkca;-><init>(Lkcj;Lkbw;Lkbj;)V

    .line 133
    .line 134
    .line 135
    iget-object p0, v0, Lkcj;->g:Lkaz;

    .line 136
    .line 137
    invoke-interface {p0, v1, v3}, Lkaz;->c(Lkbb;Lkay;)V

    .line 138
    .line 139
    .line 140
    return-void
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
