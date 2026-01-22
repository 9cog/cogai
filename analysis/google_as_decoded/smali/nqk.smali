.class public final synthetic Lnqk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lnqm;Ljava/io/IOException;I)V
    .locals 0

    .line 1
    iput p3, p0, Lnqk;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lnqk;->b:Ljava/lang/Object;

    iput-object p2, p0, Lnqk;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lnqm;Lnqj;I)V
    .locals 0

    .line 2
    iput p3, p0, Lnqk;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lnqk;->a:Ljava/lang/Object;

    iput-object p2, p0, Lnqk;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lnqk;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v0, Lnqj;

    .line 10
    .line 11
    invoke-direct {v0, v2}, Lnqj;-><init>([B)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lnqk;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lnqm;

    .line 17
    .line 18
    iget-object v2, v1, Lnqm;->b:Lnqp;

    .line 19
    .line 20
    sget-object v3, Lnkf;->k:Lnkf;

    .line 21
    .line 22
    iget-object v2, v2, Lnqp;->j:Ljava/lang/String;

    .line 23
    .line 24
    const-string v4, "Unable to resolve host "

    .line 25
    .line 26
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v3, v2}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget-object p0, p0, Lnqk;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Ljava/lang/Throwable;

    .line 41
    .line 42
    invoke-virtual {v2, p0}, Lnkf;->e(Ljava/lang/Throwable;)Lnkf;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0}, Lnkh;->b(Lnkf;)Lnkh;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {v0, p0}, Lnqj;->b(Lnkh;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Lnqj;->a()Lnjh;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    iget-object v0, v1, Lnqm;->a:Lnjg;

    .line 58
    .line 59
    invoke-virtual {v0, p0}, Lnjg;->a(Lnjh;)Lnkf;

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_0
    new-instance v0, Lnqj;

    .line 64
    .line 65
    invoke-direct {v0, v2}, Lnqj;-><init>([B)V

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lnqk;->b:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v1, Lnqj;

    .line 71
    .line 72
    iget-object v1, v1, Lnqj;->a:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v1, Lnkf;

    .line 75
    .line 76
    invoke-static {v1}, Lnkh;->b(Lnkf;)Lnkh;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v0, v1}, Lnqj;->b(Lnkh;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Lnqj;->a()Lnjh;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iget-object p0, p0, Lnqk;->a:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast p0, Lnqm;

    .line 90
    .line 91
    iget-object p0, p0, Lnqm;->a:Lnjg;

    .line 92
    .line 93
    invoke-virtual {p0, v0}, Lnjg;->a(Lnjh;)Lnkf;

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_1
    iget-object v0, p0, Lnqk;->b:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v0, Lnqj;

    .line 100
    .line 101
    invoke-virtual {v0}, Lnqj;->a()Lnjh;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    iget-object p0, p0, Lnqk;->a:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast p0, Lnqm;

    .line 108
    .line 109
    iget-object p0, p0, Lnqm;->a:Lnjg;

    .line 110
    .line 111
    invoke-virtual {p0, v0}, Lnjg;->a(Lnjh;)Lnkf;

    .line 112
    .line 113
    .line 114
    return-void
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
