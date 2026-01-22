.class public final Lidx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lned;


# instance fields
.field private final a:Lidq;

.field private final b:Lobt;

.field private final c:Lobt;


# direct methods
.method public constructor <init>(Lidq;Lobt;Lobt;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lidx;->a:Lidq;

    .line 5
    .line 6
    iput-object p2, p0, Lidx;->b:Lobt;

    .line 7
    .line 8
    iput-object p3, p0, Lidx;->c:Lobt;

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
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lidx;->b:Lobt;

    .line 2
    .line 3
    check-cast v0, Licp;

    .line 4
    .line 5
    invoke-virtual {v0}, Licp;->b()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lidx;->c:Lobt;

    .line 10
    .line 11
    invoke-interface {v1}, Lobt;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lkzi;

    .line 16
    .line 17
    sget-object v2, Ljxl;->a:Ljava/util/regex/Pattern;

    .line 18
    .line 19
    new-instance v2, Ljxk;

    .line 20
    .line 21
    invoke-direct {v2, v0}, Ljxk;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    const-string v3, "mdd_pds_config"

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljxk;->c(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v3, "LoggingState"

    .line 30
    .line 31
    invoke-static {v3, v1}, Lhie;->e(Ljava/lang/String;Lkzi;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v2, v3}, Ljxk;->d(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljxk;->a()Landroid/net/Uri;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-static {}, Ljzk;->a()Ljzj;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3, v2}, Ljzj;->e(Landroid/net/Uri;)V

    .line 47
    .line 48
    .line 49
    sget-object v2, Lhvv;->a:Lhvv;

    .line 50
    .line 51
    invoke-virtual {v3, v2}, Ljzj;->d(Lmpk;)V

    .line 52
    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    invoke-virtual {v3, v2}, Ljzj;->f(Z)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Lidx;->a:Lidq;

    .line 59
    .line 60
    iget-object v2, p0, Lidq;->a:Ljava/lang/Object;

    .line 61
    .line 62
    invoke-static {v0, v2}, Lkac;->a(Landroid/content/Context;Ljava/util/concurrent/Executor;)Lkaa;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const-string v2, "gms_icing_mdd_network_usage_monitor"

    .line 67
    .line 68
    invoke-static {v2, v1}, Lgsc;->u(Ljava/lang/String;Lkzi;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iput-object v1, v0, Lkaa;->c:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v0}, Lkaa;->b()V

    .line 75
    .line 76
    .line 77
    new-instance v1, Lifp;

    .line 78
    .line 79
    invoke-direct {v1}, Lifp;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lkaa;->c(Lkab;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Lkaa;->a()Lkac;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v3, v0}, Ljzj;->b(Lkac;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3}, Ljzj;->a()Ljzk;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget-object p0, p0, Lidq;->b:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast p0, Ljzm;

    .line 99
    .line 100
    invoke-virtual {p0, v0}, Ljzm;->a(Ljzk;)Lkas;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0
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
