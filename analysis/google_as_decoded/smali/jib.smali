.class public final synthetic Ljib;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljhr;

.field public final synthetic c:Ljgz;

.field public final synthetic d:Ljava/lang/Object;

.field private final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljhr;Ljgz;Ljif;I)V
    .locals 0

    .line 1
    iput p5, p0, Ljib;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljib;->a:Ljava/lang/String;

    iput-object p2, p0, Ljib;->b:Ljhr;

    iput-object p3, p0, Ljib;->c:Ljgz;

    iput-object p4, p0, Ljib;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljgz;Lman;Ljhr;Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p5, p0, Ljib;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljib;->c:Ljgz;

    iput-object p2, p0, Ljib;->d:Ljava/lang/Object;

    iput-object p3, p0, Ljib;->b:Ljhr;

    iput-object p4, p0, Ljib;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 7

    .line 1
    iget v0, p0, Ljib;->e:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Void;

    .line 6
    .line 7
    iget-object p1, p0, Ljib;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    move-object v4, p1

    .line 14
    check-cast v4, Ljif;

    .line 15
    .line 16
    iget-object p1, v4, Ljif;->c:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    sget-object p0, Lmai;->a:Lman;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v1, p0, Ljib;->a:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v2, p0, Ljib;->b:Ljhr;

    .line 30
    .line 31
    iget-object p0, p0, Ljib;->c:Ljgz;

    .line 32
    .line 33
    invoke-static {p0}, Ljhv;->b(Ljgz;)Lkas;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lkas;->a()Lman;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1}, Lmaf;->q(Lman;)Lmaf;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v0, Ljhu;

    .line 46
    .line 47
    iget-object v3, v2, Ljhr;->c:Ljava/lang/String;

    .line 48
    .line 49
    const/4 v5, 0x2

    .line 50
    invoke-direct {v0, v3, v5}, Ljhu;-><init>(Ljava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Ljgz;->b()Lmar;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-static {p1, v0, v3}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p1}, Lmaf;->q(Lman;)Lmaf;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v6, Ljib;

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    move-object v0, v6

    .line 69
    move-object v3, p0

    .line 70
    invoke-direct/range {v0 .. v5}, Ljib;-><init>(Ljava/lang/String;Ljhr;Ljgz;Ljif;I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Ljgz;->b()Lmar;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-static {p1, v6, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    :goto_0
    return-object p0

    .line 82
    :cond_1
    check-cast p1, Ljava/lang/String;

    .line 83
    .line 84
    iget-object v0, p0, Ljib;->a:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-nez p1, :cond_2

    .line 91
    .line 92
    sget-object p0, Lmai;->a:Lman;

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    iget-object p1, p0, Ljib;->b:Ljhr;

    .line 96
    .line 97
    sget-object v1, Ljic;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 98
    .line 99
    new-instance v2, Lkzj;

    .line 100
    .line 101
    iget-object p1, p1, Ljhr;->c:Ljava/lang/String;

    .line 102
    .line 103
    invoke-direct {v2, p1, v0}, Lkzj;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {v1, v2}, Ljava/util/concurrent/ConcurrentMap;->containsKey(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_3

    .line 111
    .line 112
    sget-object p0, Lmai;->a:Lman;

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_3
    iget-object p1, p0, Ljib;->d:Ljava/lang/Object;

    .line 116
    .line 117
    iget-object p0, p0, Ljib;->c:Ljgz;

    .line 118
    .line 119
    invoke-virtual {p0}, Ljgz;->d()Lico;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    check-cast p1, Ljif;

    .line 124
    .line 125
    iget-object p1, p1, Ljif;->c:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    new-instance v0, Lnzi;

    .line 131
    .line 132
    const/4 v1, 0x0

    .line 133
    invoke-direct {v0, v1}, Lnzi;-><init>([B)V

    .line 134
    .line 135
    .line 136
    new-instance v1, Lhoc;

    .line 137
    .line 138
    invoke-direct {v1, p1}, Lhoc;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    iput-object v1, v0, Lnzi;->b:Ljava/lang/Object;

    .line 142
    .line 143
    invoke-virtual {v0}, Lnzi;->d()Lhlf;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    iget-object p0, p0, Lico;->a:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast p0, Lhjr;

    .line 150
    .line 151
    invoke-virtual {p0, p1}, Lhjr;->b(Lhlf;)Lhpd;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-static {p0}, Lico;->h(Lhpd;)Lman;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    :goto_1
    return-object p0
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
